package com.tmdt.m3s15.service;

import com.tmdt.m3s15.dto.ReviewRequest;
import com.tmdt.m3s15.model.Product;
import com.tmdt.m3s15.model.Review;
import com.tmdt.m3s15.model.User;
import com.tmdt.m3s15.repository.OrderRepository;
import com.tmdt.m3s15.repository.ProductRepository;
import com.tmdt.m3s15.repository.ReviewRepository;
import com.tmdt.m3s15.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public Review createReview(String email, ReviewRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        boolean hasBought = orderRepository.findByUser_Email(email).stream()
                .flatMap(order -> order.getItems().stream())
                .anyMatch(item -> item.getProduct().getId().equals(product.getId()));

        if (!hasBought) {
            throw new RuntimeException("You must buy product before review");
        }

        Review review = Review.builder()
                .user(user)
                .product(product)
                .rating(request.getRating())
                .comment(request.getComment())
                .createdDate(LocalDateTime.now())
                .build();

        return reviewRepository.save(review);
    }


    public List<Review> getByProduct(Long productId) {
        return reviewRepository.findByProduct_Id(productId);
    }
}
