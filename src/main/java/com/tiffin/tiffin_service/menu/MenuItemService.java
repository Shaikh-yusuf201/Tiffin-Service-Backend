package com.tiffin.tiffin_service.menu;

import com.tiffin.tiffin_service.exception.ResourceNotFoundException;
import com.tiffin.tiffin_service.menu.dto.MenuItemRequest;
import com.tiffin.tiffin_service.menu.dto.MenuItemResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public MenuItemService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    // Add menu item
    @Transactional
    public MenuItemResponse addMenuItem(MenuItemRequest request) {
        MenuItem menuItem = new MenuItem();
        mapRequestToEntity(request, menuItem);

        if (menuItem.getIsAvailable() == null) {
            menuItem.setIsAvailable(true);
        }
        if (menuItem.getIsActive() == null) {
            menuItem.setIsActive(true);
        }

        return mapToResponse(menuItemRepository.save(menuItem));
    }

    // Public: get active menu items (optionally filtered by category)
    @Transactional(readOnly = true)
    public List<MenuItemResponse> getActiveMenuItems(String category) {
        List<MenuItem> items = (category != null && !category.isBlank())
                ? menuItemRepository.findByIsActiveTrueAndCategoryIgnoreCase(category.trim())
                : menuItemRepository.findByIsActiveTrue();

        return items.stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Admin: get all menu items including inactive ones
    @Transactional(readOnly = true)
    public List<MenuItemResponse> getAllMenuItems() {
        return menuItemRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get single active menu item by ID
    @Transactional(readOnly = true)
    public MenuItemResponse getMenuItemById(Long id) {
        MenuItem item = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with ID: " + id));
        return mapToResponse(item);
    }

    // Update menu item
    @Transactional
    public MenuItemResponse updateMenuItem(Long id, MenuItemRequest request) {
        MenuItem existingItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with ID: " + id));

        mapRequestToEntity(request, existingItem);

        return mapToResponse(menuItemRepository.save(existingItem));
    }

    // Soft-delete menu item so historical orders remain intact
    @Transactional
    public void deleteMenuItem(Long id) {
        MenuItem existingItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with ID: " + id));

        existingItem.setIsActive(false);
        existingItem.setIsAvailable(false);
        menuItemRepository.save(existingItem);
    }

    private void mapRequestToEntity(MenuItemRequest request, MenuItem entity) {
        entity.setName(request.name().trim());
        entity.setDescription(request.description() == null ? null : request.description().trim());
        entity.setPrice(request.price());
        entity.setCategory(request.category().trim().toUpperCase());
        entity.setImageUrl(request.imageUrl() == null || request.imageUrl().isBlank()
                ? null
                : request.imageUrl().trim());

        if (request.isAvailable() != null) {
            entity.setIsAvailable(request.isAvailable());
        }
        if (request.isActive() != null) {
            entity.setIsActive(request.isActive());
        }
    }

    private MenuItemResponse mapToResponse(MenuItem item) {
        return new MenuItemResponse(
                item.getId(),
                item.getName(),
                item.getDescription(),
                item.getPrice(),
                item.getCategory(),
                item.getImageUrl(),
                item.getIsAvailable(),
                item.getIsActive(),
                item.getCreatedAt(),
                item.getUpdatedAt()
        );
    }
}