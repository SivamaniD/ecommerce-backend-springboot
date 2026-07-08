package E_commerce.example.ecommerce.service;

import E_commerce.example.ecommerce.dto.OrderResponse;
import E_commerce.example.ecommerce.dto.PlaceOrderRequest;
import E_commerce.example.ecommerce.entity.Order;
import E_commerce.example.ecommerce.entity.Product;
import E_commerce.example.ecommerce.entity.User;
import E_commerce.example.ecommerce.repository.OrderRepository;
import E_commerce.example.ecommerce.repository.ProductRepository;
import E_commerce.example.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    // Place Order
    public OrderResponse placeOrder(PlaceOrderRequest request) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getQuantity() < request.getQuantity()) {
            throw new RuntimeException("Not enough stock available");
        }

        // Reduce stock
        product.setQuantity(product.getQuantity() - request.getQuantity());
        productRepository.save(product);

        Order order = new Order();

        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(request.getQuantity());
        order.setTotalPrice(product.getPrice() * request.getQuantity());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PLACED");

        Order savedOrder = orderRepository.save(order);

        return new OrderResponse(
                savedOrder.getId(),
                savedOrder.getProduct().getName(),
                savedOrder.getQuantity(),
                savedOrder.getTotalPrice(),
                savedOrder.getOrderDate(),
                savedOrder.getStatus()
        );
    }

    // View My Orders
    public List<OrderResponse> viewOrders() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderRepository.findByUser(user)
                .stream()
                .map(order -> new OrderResponse(
                        order.getId(),
                        order.getProduct().getName(),
                        order.getQuantity(),
                        order.getTotalPrice(),
                        order.getOrderDate(),
                        order.getStatus()
                ))
                .collect(Collectors.toList());
    }

    // Cancel Order
    public String cancelOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Product product = order.getProduct();

        // Restore stock
        product.setQuantity(product.getQuantity() + order.getQuantity());
        productRepository.save(product);

        order.setStatus("CANCELLED");
        orderRepository.save(order);

        return "Order Cancelled Successfully";
    }
}