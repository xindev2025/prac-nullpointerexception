package dev.xin.pracnullpointerexception.menu;


import org.jspecify.annotations.Nullable;

public class Coffee {
    private final String type; // non-nullable
    private final String size; // non-nullable
    @Nullable
    private final String customization; // can be null

    public Coffee(String type, String size, @Nullable String customization){
        this.size = size;
        this.type = type;
        this.customization = customization;
    }

    // getters show null safety
    public String getType(){return type; }

    @Nullable
    public String getCustomization() { return customization; }
}
