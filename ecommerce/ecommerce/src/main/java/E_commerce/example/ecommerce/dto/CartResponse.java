package E_commerce.example.ecommerce.dto;

public class CartResponse {

    private Long cartId;
    private String productName;
    private Double productPrice;
    private Integer quantity;

    public CartResponse() {
    }

    public CartResponse(Long cartId,
                        String productName,
                        Double productPrice,
                        Integer quantity) {

        this.cartId = cartId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.quantity = quantity;
    }

    public Long getCartId() {
        return cartId;
    }

    public void setCartId(Long cartId) {
        this.cartId = cartId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}