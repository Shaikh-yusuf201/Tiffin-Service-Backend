package com.tiffin.tiffin_service.menu;


import com.tiffin.tiffin_service.menu.MenuItem;
import com.tiffin.tiffin_service.menu.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public MenuItemService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    // Add menu item
    public MenuItem addMenuItem(MenuItem menuItem) {
        return menuItemRepository.save(menuItem);
    }

    // Get all menu items
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    // Update menu item
    public MenuItem updateMenuItem(Long id, MenuItem updatedMenuItem) {

        MenuItem existingItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        existingItem.setName(updatedMenuItem.getName());
        existingItem.setDescription(updatedMenuItem.getDescription());
        existingItem.setPrice(updatedMenuItem.getPrice());
        existingItem.setCategory(updatedMenuItem.getCategory());
        existingItem.setImageUrl(updatedMenuItem.getImageUrl());
        existingItem.setIsAvailable(updatedMenuItem.getIsAvailable());

        return menuItemRepository.save(existingItem);
    }

    // Delete menu item
    public void deleteMenuItem(Long id) {

        MenuItem existingItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        menuItemRepository.delete(existingItem);
    }
}