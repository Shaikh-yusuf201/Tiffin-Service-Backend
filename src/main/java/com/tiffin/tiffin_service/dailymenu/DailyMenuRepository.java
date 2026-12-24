package com.tiffin.tiffin_service.dailymenu;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DailyMenuRepository extends JpaRepository<DailyMenu, Long> {

    Optional<DailyMenu> findByMenuDateAndMealSlot(LocalDate menuDate, MealSlot mealSlot);

    boolean existsByMenuDateAndMealSlot(LocalDate menuDate, MealSlot mealSlot);

    List<DailyMenu> findByMenuDateBetweenOrderByMenuDateAscMealSlotAsc(
            LocalDate startDate,
            LocalDate endDate
    );

    List<DailyMenu> findByMenuDateOrderByMealSlotAsc(LocalDate menuDate);
}
