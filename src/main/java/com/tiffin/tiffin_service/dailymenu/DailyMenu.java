package com.tiffin.tiffin_service.dailymenu;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(
        name = "daily_menus",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_daily_menu_date_slot",
                        columnNames = {"menu_date", "meal_slot"}
                )
        }
)
public class DailyMenu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "menu_date", nullable = false)
    private LocalDate menuDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "meal_slot", nullable = false, length = 20)
    private MealSlot mealSlot;

    @Column(name = "sabji_name", nullable = false, length = 150)
    private String sabjiName;

    @Column(name = "dal_name", nullable = false, length = 150)
    private String dalName = "Dal Fry";

    @Column(name = "base_description", nullable = false, length = 300)
    private String baseDescription = "Rice, 3 Roti, Dal, Sabji";

    @Column(name = "omelette_swap_available", nullable = false)
    private Boolean omeletteSwapAvailable = true;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "omelette_extra_charge", nullable = false, precision = 10, scale = 2)
    private BigDecimal omeletteExtraCharge = BigDecimal.ZERO;

    @Column(name = "cutoff_time", nullable = false)
    private LocalTime cutoffTime;

    @Column(name = "max_quantity")
    private Integer maxQuantity;

    @Column(name = "ordered_quantity", nullable = false)
    private Integer orderedQuantity = 0;

    @Column(name = "is_open", nullable = false)
    private Boolean isOpen = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;

        if (cutoffTime == null && mealSlot != null) {
            cutoffTime = mealSlot.getDefaultCutoffTime();
        }
        if (dalName == null || dalName.isBlank()) {
            dalName = "Dal Fry";
        }
        if (baseDescription == null || baseDescription.isBlank()) {
            baseDescription = "Rice, 3 Roti, Dal, Sabji";
        }
        if (omeletteSwapAvailable == null) {
            omeletteSwapAvailable = true;
        }
        if (omeletteExtraCharge == null) {
            omeletteExtraCharge = BigDecimal.ZERO;
        }
        if (orderedQuantity == null) {
            orderedQuantity = 0;
        }
        if (isOpen == null) {
            isOpen = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public boolean isBeforeCutoff(LocalDateTime nowIst) {
        LocalDateTime cutoffDateTime = LocalDateTime.of(menuDate, cutoffTime);
        return nowIst.isBefore(cutoffDateTime);
    }

    public boolean hasCapacity(int requestedQty) {
        if (maxQuantity == null) {
            return true;
        }
        return (orderedQuantity + requestedQty) <= maxQuantity;
    }

    public boolean isAcceptingOrders(LocalDateTime nowIst) {
        return Boolean.TRUE.equals(isOpen)
                && isBeforeCutoff(nowIst)
                && hasCapacity(1);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getMenuDate() {
        return menuDate;
    }

    public void setMenuDate(LocalDate menuDate) {
        this.menuDate = menuDate;
    }

    public MealSlot getMealSlot() {
        return mealSlot;
    }

    public void setMealSlot(MealSlot mealSlot) {
        this.mealSlot = mealSlot;
    }

    public String getSabjiName() {
        return sabjiName;
    }

    public void setSabjiName(String sabjiName) {
        this.sabjiName = sabjiName;
    }

    public String getDalName() {
        return dalName;
    }

    public void setDalName(String dalName) {
        this.dalName = dalName;
    }

    public String getBaseDescription() {
        return baseDescription;
    }

    public void setBaseDescription(String baseDescription) {
        this.baseDescription = baseDescription;
    }

    public Boolean getOmeletteSwapAvailable() {
        return omeletteSwapAvailable;
    }

    public void setOmeletteSwapAvailable(Boolean omeletteSwapAvailable) {
        this.omeletteSwapAvailable = omeletteSwapAvailable;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getOmeletteExtraCharge() {
        return omeletteExtraCharge;
    }

    public void setOmeletteExtraCharge(BigDecimal omeletteExtraCharge) {
        this.omeletteExtraCharge = omeletteExtraCharge;
    }

    public LocalTime getCutoffTime() {
        return cutoffTime;
    }

    public void setCutoffTime(LocalTime cutoffTime) {
        this.cutoffTime = cutoffTime;
    }

    public Integer getMaxQuantity() {
        return maxQuantity;
    }

    public void setMaxQuantity(Integer maxQuantity) {
        this.maxQuantity = maxQuantity;
    }

    public Integer getOrderedQuantity() {
        return orderedQuantity;
    }

    public void setOrderedQuantity(Integer orderedQuantity) {
        this.orderedQuantity = orderedQuantity;
    }

    public Boolean getIsOpen() {
        return isOpen;
    }

    public void setIsOpen(Boolean isOpen) {
        this.isOpen = isOpen;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
