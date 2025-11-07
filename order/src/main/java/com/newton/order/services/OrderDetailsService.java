package com.newton.order.services;

import com.newton.order.clients.*;
import com.newton.order.dto.*;
import com.newton.order.entities.Order;
import com.newton.order.entities.OrderDetails;
import com.newton.order.enums.DetailStatus;
import com.newton.order.mappers.OrderDetailsMapper;
import com.newton.order.repositories.OrderDetailsRepository;
import com.newton.order.repositories.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderDetailsService {
    
    private final OrderDetailsRepository orderDetailsRepository;
    private final OrderDetailsMapper orderDetailsMapper;
    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final ProductionRequestClient productionRequestClient;
    private final ProductionStockClient productionStockClient;
    private final UserClient userClient;
    private final CustomerClient customerClient;

    public void save(Order order, List<CreateOrderDetailsRequest> detailsRequests) {
        List<Long> productIds = detailsRequests.stream().map(CreateOrderDetailsRequest::getProductId).distinct().toList();
        List<Product> products = productClient.findByIds(productIds);
        if (products.size() != productIds.size()) {
            throw new RuntimeException("Some products not found");
        }

        List<OrderDetails> orderDetailsList = detailsRequests
                .stream()
                .map(orderDetails -> orderDetailsMapper.toOrderDetails(orderDetails, order))
                .toList();
        orderDetailsRepository.saveAll(orderDetailsList);
    }

    @Transactional(readOnly = true)
    public List<OrderDetailsResponse> getByOrderId(Long orderId) {
        List<OrderDetails> orderDetailsList = orderDetailsRepository.findByOrderId(orderId);

        if (orderDetailsList.isEmpty()) throw new RuntimeException("Order Not Found");

        List<Long> productIds = orderDetailsList.stream().map(OrderDetails::getProductId).distinct().toList();
        List<Product> products = productClient.findByIds(productIds);
        if (products.size() != productIds.size()) {
            throw new RuntimeException("Some products not found");
        }
        Map<Long, Product> productMap = products.stream()
                .collect(Collectors.toMap(Product::id, Function.identity()));

        return orderDetailsList
                .stream()
                .map(orderDetails -> orderDetailsMapper
                        .toOrderDetailsResponse(
                                orderDetails,
                                Optional.ofNullable(productMap.get(orderDetails.getProductId()))
                                        .orElseThrow(() -> new RuntimeException(
                                                "Product not found: " + orderDetails.getProductId()
                                        ))
                        )
                )
                .toList();
    }

    @Transactional(readOnly = true)
    public Page<LogisticsResponse> getAllForLogistics(int page, int size) {
        Page<DetailWOrder> orderDetailsList = orderDetailsRepository.getAllForDeliver(PageRequest.of(page, size));

        Set<Long> productIds = new HashSet<>();
        Set<Long> salesIds = new HashSet<>();
        Set<Long> customerIds = new HashSet<>();
        for (DetailWOrder d : orderDetailsList) {
            productIds.add(d.getOrderDetails().getProductId());
            salesIds.add(d.getSalesId());
            customerIds.add(d.getCustomerId());
        }

        List<Product> products = productClient.findByIds(productIds.stream().toList());
        List<User> users = userClient.findByIds(salesIds.stream().toList());
        List<Customer> customers = customerClient.findByIds(customerIds.stream().toList());

        Map<Long, Product> productMap = products.stream()
                .collect(Collectors.toMap(Product::id, Function.identity()));
        Map<Long, User> salesMap = users.stream()
                .collect(Collectors.toMap(User::id, Function.identity()));
        Map<Long, Customer> customerMap = customers.stream()
                .collect(Collectors.toMap(Customer::id, Function.identity()));

        return orderDetailsList.map(detail -> {
            Long productId = detail.getOrderDetails().getProductId();
            Product product = productMap.get(productId);
            if (product == null) {
                throw new IllegalStateException("Product not found: " + productId);
            }

            User sales = salesMap.get(detail.getSalesId());
            if (sales == null) {
                throw new IllegalStateException("Sales not found: " + detail.getSalesId());
            }

            Customer customer = customerMap.get(detail.getCustomerId());
            if (customer == null) {
                throw new IllegalStateException("Customer not found: " + detail.getCustomerId());
            }

            return orderDetailsMapper.toLogisticsResponse(
                    detail.getOrderDetails(),
                    sales,
                    customer,
                    product,
                    detail.getAddress()
            );
        });
    }

    @Transactional
    public void updateAsOutOfStock(Long id) {
        orderDetailsRepository.findById(id).ifPresent(details -> {
            orderDetailsRepository.updateStatus(id, DetailStatus.OUT_OF_STOCK.toString(), null);

            orderRepository.updateStatus(details.getOrderId(), orderDetailsRepository.hasNonOutOfStock(details.getOrderId())
                    ? "INCOMPLETE" : "UNRESERVED");
        });
    }

    @Transactional
    public void updateStatus(Long id, UpdateDetailsStatusRequest request) {
        DetailStatus status = request.getStatus();

        if (status.equals(DetailStatus.ON_PROCCESS))
            orderRepository.updateAsOnProcess(request.getOrderId());
        else if (status.equals(DetailStatus.REQUESTING_ON_INVENTORY)) {
            orderRepository.updateAsOnProcess(request.getOrderId());
            orderDetailsRepository.findById(id)
                    .ifPresent(details -> {
                        if (!details.getStatus().equals(DetailStatus.REQUESTING_ON_INVENTORY.toString()))
                            productionRequestClient.save(
                                    ProductionRequestSaveRequest.builder()
                                            .productId(details.getProductId())
                                            .orderDetailsId(details.getId())
                                            .qty(details.getQty())
                                            .um(details.getUm())
                                            .build()
                            );
                    });
        } else if (status.equals(DetailStatus.FOR_DELIVERY) &&
                !orderDetailsRepository.existsByIdAndStatusNot(
                        request.getOrderId(),
                        DetailStatus.FOR_DELIVERY.toString()
                )
        )
            orderRepository.updateAsOnProcess(request.getOrderId());

        orderDetailsRepository.updateStatus(id, status.toString(), request.getRemarks());
    }

    @Transactional
    public void updateAsForDeliver(ForDeliverRequest request) {
        orderDetailsRepository.updateStatus(request.getOrderDetailsId(), DetailStatus.FOR_DELIVERY.toString(), null);

        productionStockClient.removeForDeliver(request);
    }
}
