package E_commerce.example.ecommerce.controller;

import E_commerce.example.ecommerce.dto.OrderResponse;
import E_commerce.example.ecommerce.dto.PlaceOrderRequest;
import E_commerce.example.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // Place Order
    @PostMapping("/place")
    public OrderResponse placeOrder(@RequestBody PlaceOrderRequest request) {
        return orderService.placeOrder(request);
    }

    // View My Orders
    @GetMapping
    public List<OrderResponse> viewOrders() {
        return orderService.viewOrders();
    }

    // Cancel Order
    @DeleteMapping("/{id}")
    public String cancelOrder(@PathVariable Long id) {
        return orderService.cancelOrder(id);
    }
}