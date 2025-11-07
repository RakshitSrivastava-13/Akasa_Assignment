package com.akasa.service;

import com.akasa.dto.ItemDTO;
import com.akasa.entity.Category;
import com.akasa.entity.Item;
import com.akasa.repository.CategoryRepository;
import com.akasa.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemService {
    
    @Autowired
    private ItemRepository itemRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    public List<ItemDTO> getAllItems() {
        return itemRepository.findByIsAvailableTrue().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ItemDTO> getItemsByCategory(Long categoryId) {
        return itemRepository.findByCategoryIdAndIsAvailableTrue(categoryId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ItemDTO> getItemsByType(String type) {
        return itemRepository.findByType(type).stream()
                .filter(Item::getIsAvailable)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ItemDTO> searchItems(String query) {
        return itemRepository.findByNameContainingIgnoreCase(query).stream()
                .filter(Item::getIsAvailable)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public ItemDTO getItemById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        return convertToDTO(item);
    }
    
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
    
    private ItemDTO convertToDTO(Item item) {
        ItemDTO dto = new ItemDTO();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setPrice(item.getPrice());
        dto.setStock(item.getStock());
        dto.setCategoryName(item.getCategory().getName());
        dto.setType(item.getType());
        dto.setIsAvailable(item.getIsAvailable());
        dto.setImageUrl(item.getImageUrl());
        return dto;
    }
}