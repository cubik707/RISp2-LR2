package com.bsuir.ris_lr2.entity;

public enum CitizenshipEnum {
    BELARUS("Беларусь"),
    RUSSIA("Россия"),
    UKRAINE("Украина"),
    POLAND("Польша"),
    LITHUANIA("Литва"),
    LATVIA("Латвия"),
    OTHER("Другое");
    
    private final String displayName;
    
    CitizenshipEnum(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}

