package E_commerce.example.ecommerce.controller;

import E_commerce.example.ecommerce.dto.AddToCartRequest;
import E_commerce.example.ecommerce.dto.CartResponse;
import E_commerce.example.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // Add Product to Cart
    @PostMapping("/add")
    public String addToCart(@RequestBody AddToCartRequest request,
                            Authentication authentication) {

        String email = authentication.getName();

        return cartService.addToCart(email, request);
    }

    // View Cart
    @GetMapping
    public List<CartResponse> viewCart(Authentication authentication) {

        String email = authentication.getName();

        return cartService.viewCart(email);
    }

    // Remove Item from Cart
    @DeleteMapping("/{cartId}")
    public String removeFromCart(@PathVariable Long cartId) {

        return cartService.removeFromCart(cartId);
    }
}