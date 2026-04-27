package com.example.it210_ss15_ex3;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.data.autoconfigure.web.DataWebProperties;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    private static final List<String> ALLOWED_SORT_FIELDS =
            List.of("createdAt", "totalAmount");

    public Page<Order> getOrderHistory(
            Long userId,
            String status,
            int page,
            int size,
            String sortBy,
            String direction
    ) {


        if (page < 0) {
            page = 0;
        }


        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            sortBy = "createdAt";
        }

        DataWebProperties.Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Order> result;

        if (status == null || status.equalsIgnoreCase("ALL")) {
            result = orderRepository.findByUserId(userId, pageable);
        } else {
            result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
        }


        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {
            pageable = PageRequest.of(
                    result.getTotalPages() - 1,
                    size,
                    sort
            );

            result = (status == null || status.equalsIgnoreCase("ALL"))
                    ? orderRepository.findByUserId(userId, pageable)
                    : orderRepository.findByUserIdAndStatus(userId, status, pageable);
        }

        return result;
    }
}
