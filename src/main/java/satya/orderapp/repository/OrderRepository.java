package satya.orderapp.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import satya.orderapp.entity.Order;


public interface OrderRepository extends JpaRepository<Order, Integer>{

}