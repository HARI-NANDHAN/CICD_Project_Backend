package com.onlineshop.order;

import com.onlineshop.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
	List<Order> findByUserOrderByCreatedAtDesc(User user);
}
