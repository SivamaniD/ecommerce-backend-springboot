package E_commerce.example.ecommerce.dto;

import java.time.LocalDateTime;

public class OrderResponse {

    private Long orderId;
    private String productName;
    private int quantity;
    private double totalPrice;
    private LocalDateTime orderDate;
    private String status;

    public OrderResponse(Long orderId,
                         String productName,
                         int quantity,
                         double totalPrice,
                         LocalDateTime orderDate,
                         String status) {

        this.orderId = orderId;
        this.productName = productName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.orderDate = orderDate;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public String getStatus() {
        return status;
    }
}