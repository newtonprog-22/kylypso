package com.newton.inventory_request.services;

import com.kylypso.dto.AuthUser;
import com.newton.inventory_request.clients.ProductClient;
import com.newton.inventory_request.clients.RequesterClient;
import com.newton.inventory_request.dto.*;
import com.newton.inventory_request.entities.Request;
import com.newton.inventory_request.mappers.RequestMapper;
import com.newton.inventory_request.repositories.RequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RequestService {

    private final RequestRepository requestRepository;
    private final ProductClient productClient;
    private final RequesterClient requesterClient;
    private final RequestMapper requestMapper;

    @Transactional(readOnly = true)
    public Page<MineRequestResponse> getAllFromCurrentUser(Long requesterId, int page, int size) {
        Page<Request> response = requestRepository.findByRequesterId(requesterId, PageRequest.of(page, size));

        Map<Long, Product> productMap = loadProducts(response);

        return response.map(request -> {
            Product product = productMap.get(request.getProductId());
            return requestMapper.toMineRequestResponse(request, product);
        });
    }

    @Transactional(readOnly = true)
    public Page<RequestResponse> getAll(int page, int size) {
        Page<Request> response = requestRepository.findAll(PageRequest.of(page, size));

        Map<Long, Product> productMap = loadProducts(response);

        List<Long> requesterIds = response.map(Request::getRequesterId).stream().distinct().toList();
        Map<Long, Requester> requesterMap = requesterClient.findByIds(requesterIds)
                .stream().collect(Collectors.toMap(Requester::id, Function.identity()));

        return response.map(request -> {
            Product product = productMap.get(request.getProductId());
            Requester requester = requesterMap.get(request.getRequesterId());
            return requestMapper.toRequestResponse(request, requester, product);
        });
    }

    @Transactional
    public void save(AuthUser user, SaveRequest saveRequest) {
        productClient.findById(saveRequest.getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not found"));

        saveRequest.setRequesterId(user.id());

        requestRepository.save(requestMapper.toRequest(saveRequest));
    }

    @Transactional
    public void updateStatus(Long id, String status) {
        requestRepository.updateStatus(id, status);
    }

    @Transactional
    public void cancelStatus(Long id) {
        requestRepository.cancelStatus(id);
    }

    private Map<Long, Product> loadProducts(Page<Request> requests) {
        List<Long> ids = requests.stream().map(Request::getProductId).distinct().toList();
        return productClient.findByIds(ids).stream()
                .collect(Collectors.toMap(Product::id, Function.identity(), (a, b) -> a));
    }

}
