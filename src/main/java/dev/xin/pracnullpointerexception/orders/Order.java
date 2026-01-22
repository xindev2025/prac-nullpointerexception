package dev.xin.pracnullpointerexception.orders;

import jakarta.annotation.Nullable;

public record Order(String email, @Nullable String promoCode) {
}
