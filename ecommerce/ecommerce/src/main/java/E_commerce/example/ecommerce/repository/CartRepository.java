package E_commerce.example.ecommerce.repository;

import E_commerce.example.ecommerce.entity.Cart;
import E_commerce.example.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {

    // Get all cart items of a user
    List<Cart> findByUser(User user);

}