
        package com.tiffin.tiffin_service.menu;

        import jakarta.persistence.*;
        import java.math.BigDecimal;
        import java.time.LocalDateTime;

        @Entity
        @Table(name = "menu_items")
        public class MenuItem {

            @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
            private Long id;

            @Column(name = "name", nullable = false, length = 150)
            private String name;

            @Column(name = "description", columnDefinition = "TEXT")
            private String description;

            @Column(name = "price", nullable = false, precision = 10, scale = 2)
            private BigDecimal price;

            @Column(name = "category", length = 80)
            private String category;

            @Column(name = "image_url", length = 500)
            private String imageUrl;

            @Column(name = "is_available")
            private Boolean isAvailable;

            @Column(name = "is_active")
            private Boolean isActive;

            @Column(name = "created_at", updatable = false)
            private LocalDateTime createdAt;

            @Column(name = "updated_at")
            private LocalDateTime updatedAt;

            @PrePersist
            protected void onCreate() {
                LocalDateTime now = LocalDateTime.now();

                createdAt = now;
                updatedAt = now;

                if (isActive == null) {
                    isActive = true;
                }

                if (isAvailable == null) {
                    isAvailable = true;
                }
            }

            @PreUpdate
            protected void onUpdate() {
                updatedAt = LocalDateTime.now();
            }

            // Getters and Setters

            public Long getId() { return id; }
            public void setId(Long id) { this.id = id; }

            public String getName() { return name; }
            public void setName(String name) { this.name = name; }

            public String getDescription() { return description; }
            public void setDescription(String description) { this.description = description; }

            public BigDecimal getPrice() { return price; }
            public void setPrice(BigDecimal price) { this.price = price; }

            public String getCategory() { return category; }
            public void setCategory(String category) { this.category = category; }

            public String getImageUrl() { return imageUrl; }
            public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

            public Boolean getIsAvailable() { return isAvailable; }
            public void setIsAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; }

            public Boolean getIsActive() { return isActive; }
            public void setIsActive(Boolean isActive) { this.isActive = isActive; }

            public LocalDateTime getCreatedAt() { return createdAt; }
            public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

            public LocalDateTime getUpdatedAt() { return updatedAt; }
            public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
        }
