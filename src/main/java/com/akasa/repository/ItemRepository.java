package com.akasa.repository;

import com.akasa.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByCategoryId(Long categoryId);
    List<Item> findByType(String type);
    List<Item> findByNameContainingIgnoreCase(String name);
    List<Item> findByIsAvailableTrue();
    List<Item> findByCategoryIdAndIsAvailableTrue(Long categoryId);
}