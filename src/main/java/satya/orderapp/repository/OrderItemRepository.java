package satya.orderapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import satya.orderapp.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer>{

}