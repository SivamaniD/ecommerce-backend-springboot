package E_commerce.example.ecommerce.repository;

import E_commerce.example.ecommerce.entity.Order;
import E_commerce.example.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);

}