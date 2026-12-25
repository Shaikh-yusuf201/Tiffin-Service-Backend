package com.tiffin.tiffin_service.dailymenu;

import java.time.LocalTime;

public enum MealSlot {
    LUNCH(LocalTime.of(10, 0)),
    DINNER(LocalTime.of(17, 0));

    private final LocalTime defaultCutoffTime;

    MealSlot(LocalTime defaultCutoffTime) {
        this.defaultCutoffTime = defaultCutoffTime;
    }

    public LocalTime getDefaultCutoffTime() {
        return defaultCutoffTime;
    }
}
