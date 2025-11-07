package com.akasa.repository;

import com.akasa.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUserIdAndIsActiveTrue(Long userId);
    Optional<Cart> findByUserIdAndSessionIdAndIsActiveTrue(Long userId, String sessionId);
    List<Cart> findByUserId(Long userId);
}