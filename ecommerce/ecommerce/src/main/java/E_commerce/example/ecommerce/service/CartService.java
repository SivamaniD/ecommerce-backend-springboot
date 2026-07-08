package E_commerce.example.ecommerce.service;

import E_commerce.example.ecommerce.dto.AddToCartRequest;
import E_commerce.example.ecommerce.dto.CartResponse;
import E_commerce.example.ecommerce.entity.Cart;
import E_commerce.example.ecommerce.entity.Product;
import E_commerce.example.ecommerce.entity.User;
import E_commerce.example.ecommerce.repository.CartRepository;
import E_commerce.example.ecommerce.repository.ProductRepository;
import E_commerce.example.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Collectors;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    // Add product to cart
    public String addToCart(String email, AddToCartRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Cart cart = new Cart();
        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(request.getQuantity());

        cartRepository.save(cart);

        return "Product added to cart successfully";
    }

    // View cart
    public List<CartResponse> viewCart(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));



        return cartRepository.findByUser(user)
                .stream()
                .map(cart -> new CartResponse(
                        cart.getId(),
                        cart.getProduct().getName(),
                        cart.getProduct().getPrice(),
                        cart.getQuantity()
                ))
                .collect(Collectors.toList());
    }

    // Remove item
    public String removeFromCart(Long cartId) {

        cartRepository.deleteById(cartId);

        return "Item removed from cart";
    }

}