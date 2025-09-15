package satya.orderapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import satya.orderapp.entity.Food;
import satya.orderapp.entity.Order;
import satya.orderapp.entity.Restaurant;

public interface RestaurantRepo extends JpaRepository<Restaurant, Integer> {
	@Query("select r.foods from Restaurant r where r.id= :restaurantId")
	List<Food> findFoodByRestaurantId(@Param(value = "restaurantId")int id);
	
	@Query("select r.orders from Restaurant r where r.id=:restaurantId")
	List<Order> findOrderByRestaurantId(@Param(value = "restaurantId") Integer id);
}
