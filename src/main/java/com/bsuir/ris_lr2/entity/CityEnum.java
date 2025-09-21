package com.bsuir.ris_lr2.entity;

public enum CityEnum {
    MINSK("Минск"),
    GOMEL("Гомель"),
    MOGILEV("Могилев"),
    VITEBSK("Витебск"),
    GRODNO("Гродно");
    
    private final String displayName;
    
    CityEnum(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}

