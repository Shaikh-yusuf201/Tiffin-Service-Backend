package com.tiffin.tiffin_service.menu;

import com.tiffin.tiffin_service.common.ImageUploadService;
import com.tiffin.tiffin_service.menu.dto.MenuItemRequest;
import com.tiffin.tiffin_service.menu.dto.MenuItemResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/menu")
public class MenuItemController {

    private final MenuItemService menuItemService;
    private final ImageUploadService imageUploadService;
    private final String baseUrl;

    public MenuItemController(
            MenuItemService menuItemService,
            ImageUploadService imageUploadService,
            @Value("${app.base-url:http://localhost:8080}") String baseUrl) {
        this.menuItemService = menuItemService;
        this.imageUploadService = imageUploadService;
        this.baseUrl = baseUrl.endsWith("/")
                ? baseUrl.substring(0, baseUrl.length() - 1)
                : baseUrl;
    }

    // Add menu item (ADMIN)
    @PostMapping
    public ResponseEntity<MenuItemResponse> addMenuItem(
            @Valid @RequestBody MenuItemRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(menuItemService.addMenuItem(request));
    }

    // Get active menu items (Public), optionally filtered by category
    @GetMapping
    public ResponseEntity<List<MenuItemResponse>> getActiveMenuItems(
            @RequestParam(required = false) String category) {
        return ResponseEntity.ok(menuItemService.getActiveMenuItems(category));
    }

    // Get all menu items including inactive ones (ADMIN)
    @GetMapping("/admin")
    public ResponseEntity<List<MenuItemResponse>> getAllMenuItemsForAdmin() {
        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }

    // Get menu item by ID
    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponse> getMenuItemById(@PathVariable Long id) {
        return ResponseEntity.ok(menuItemService.getMenuItemById(id));
    }

    // Update menu item (ADMIN)
    @PutMapping("/{id}")
    public ResponseEntity<MenuItemResponse> updateMenuItem(
            @PathVariable Long id,
            @Valid @RequestBody MenuItemRequest request) {
        return ResponseEntity.ok(menuItemService.updateMenuItem(id, request));
    }

    // Soft-delete menu item (ADMIN)
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteMenuItem(@PathVariable Long id) {
        menuItemService.deleteMenuItem(id);
        return ResponseEntity.ok(Map.of("message", "Menu item deactivated successfully"));
    }

    @PostMapping(
            value = "/upload-image",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Map<String, String>> uploadImage(
            @RequestParam("file") MultipartFile file) throws IOException {

        String filename = imageUploadService.uploadImage(file);
        String imageUrl = baseUrl + "/uploads/" + filename;

        return ResponseEntity.ok(Map.of("imageUrl", imageUrl));
    }
}