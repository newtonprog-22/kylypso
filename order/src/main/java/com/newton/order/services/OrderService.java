package com.newton.order.services;

import com.kylypso.dto.AuthUser;
import com.kylypso.enums.Role;
import com.newton.order.clients.CustomerClient;
import com.newton.order.clients.UserClient;
import com.newton.order.dto.*;
import com.newton.order.entities.Order;
import com.newton.order.mappers.OrderMapper;
import com.newton.order.repositories.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final UserClient userClient;
    private final CustomerClient customerClient;
    private final OrderDetailsService orderDetailsService;

    @Transactional(readOnly = true)
    public Page<OrderResponse> getAll(int page, int size) {
        Page<Order> orders = orderRepository.findAll(PageRequest.of(page, size));

        List<Long> salesIds = new ArrayList<>();
        List<Long> customerIds = new ArrayList<>();
        orders.forEach(order -> {
            salesIds.add(order.getSalesId());
            customerIds.add(order.getCustomerId());
        });

        Map<Long, User> salesMap = userClient.findByIds(salesIds)
                .stream().collect(Collectors.toMap(User::id, Function.identity()));
        Map<Long, Customer> customerMap = customerClient.findByIds(customerIds)
                .stream()
                .collect(Collectors.toMap(Customer::id, Function.identity()));

        return orders.map(order -> {
            User sales = salesMap.get(order.getSalesId());
            Customer customer = customerMap.get(order.getCustomerId());
            if (sales == null || customer == null) return null;
            return orderMapper.toOrderResponse(order, sales, customer);
        });
    }

    @Transactional(readOnly = true)
    public Page<MineOrderResponse> getAllMine(Long salesId, int page, int size) {
        Page<Order> orders = orderRepository.findAllBySalesId(salesId, PageRequest.of(page, size));

        List<Long> customerIds = orders.map(Order::getCustomerId).stream().distinct().toList();

        Map<Long, Customer> customerMap = customerClient.findByIds(customerIds)
                .stream()
                .collect(Collectors.toMap(Customer::id, Function.identity()));

        return orders.map(order -> {
            Customer customer = customerMap.get(order.getCustomerId());
            return orderMapper.toMineOrderResponse(order, customer);
        });
    }

    @Transactional(readOnly = true)
    public Optional<?> findById(AuthUser authUser, Long id) {
        if (authUser.role().equals(Role.ADMIN)) {
            return orderRepository.findById(id)
                    .map(order -> {
                        Customer customer = customerClient.findById(order.getCustomerId()).orElse(null);
                        User sales = userClient.findById(order.getSalesId()).orElse(null);
                        return orderMapper.toOrderResponse(order, sales, customer);
                    });
        }
        return orderRepository.findByIdAndSalesId(id, authUser.id())
                .map(order -> {
                    Customer customer = customerClient.findById(order.getCustomerId()).orElse(null);
                    return orderMapper.toMineOrderResponse(order, customer);
                });
    }

    @Transactional
    public void updateStatus(Long id, String status){
        orderRepository.updateStatus(id, status);
    }

    @Transactional
    public void cancelStatus(Long id, Long userId){
        orderRepository.cancelStatus(id, userId);
    }

    @Transactional
    public void save(AuthUser user, CreateOrderRequest createOrderRequest) {
        customerClient.findById(createOrderRequest.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));

        Long salesId  = user.role().equals(Role.ADMIN) ? createOrderRequest.getSalesId() : user.id();

        Order requestOrder = orderMapper.toOrder(createOrderRequest, salesId);

        Order order = orderRepository.save(requestOrder);
        orderDetailsService.save(order, createOrderRequest.getDetails());
    }

}
