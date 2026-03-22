package com.tmdt.m3s15.service;

import com.tmdt.m3s15.dto.CreateOrderRequest;
import com.tmdt.m3s15.dto.OrderItemRequest;
import com.tmdt.m3s15.model.Order;
import com.tmdt.m3s15.model.OrderItem;
import com.tmdt.m3s15.model.Product;
import com.tmdt.m3s15.model.User;
import com.tmdt.m3s15.repository.OrderRepository;
import com.tmdt.m3s15.repository.ProductRepository;
import com.tmdt.m3s15.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public Order createOrder(String email, CreateOrderRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setCreatedDate(LocalDateTime.now());
        order.setStatus("NEW");

        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest itemReq : request.getItems()) {

            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            BigDecimal price = product.getPrice();

            OrderItem item = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemReq.getQuantity())
                    .priceBuy(price)
                    .build();

            total = total.add(price.multiply(BigDecimal.valueOf(itemReq.getQuantity())));
            items.add(item);
        }

        order.setItems(items);
        order.setTotalMoney(total);

        return orderRepository.save(order);
    }

    public List<Order> getMyOrders(String email) {
        return orderRepository.findByUser_Email(email);
    }

    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    public Order updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);
        return orderRepository.save(order);
    }
}
