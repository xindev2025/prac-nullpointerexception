package dev.xin.pracnullpointerexception.orders;

import jakarta.annotation.Nullable;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    public Order createOrder(String email, @Nullable String promoCode){
        // non-nullable check needed for email
        sendEmailConfirmation(email);

        // we marked the package as nullable
        if(promoCode != null){
            applyDiscount(promoCode);
        }

        return new Order(email, promoCode);
    }

    private void applyDiscount(String promoCode){
        System.out.println("promo code: " + promoCode);
    }

    private void sendEmailConfirmation(String email){
        System.out.println("sending email confirmation");
    }
}
