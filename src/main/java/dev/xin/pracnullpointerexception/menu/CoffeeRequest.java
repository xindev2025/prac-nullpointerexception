package dev.xin.pracnullpointerexception.menu;

import org.jspecify.annotations.Nullable;

record CoffeeRequest(
        String email, // non-null
        String coffeeType, // non-null
        String size, // non-null
        @Nullable String milk, // nullable
        @Nullable String syrup
) {

    public CoffeeRequest {
        if(email.isEmpty()){
            throw new IllegalArgumentException("Email is required");
        }

        if(coffeeType.isEmpty()){
            throw  new IllegalArgumentException("Coffee type is required");
        }
    }
}
