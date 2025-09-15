package satya.orderapp.service;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;

import satya.orderapp.entity.Food;
import satya.orderapp.entity.Order;
import satya.orderapp.entity.Restaurant;

public interface RestaurantService {

		Restaurant createRestaurant(Restaurant restaurant);
		
		Restaurant getById(Integer id);
		
		Page<Restaurant> getAllRestaurants(int pageNum,int pageSize,String sortBy);
		
		Restaurant updateRestaurantById(Integer id,Restaurant restaurant);
		
		void deleteRestaurantById(Integer id);
		
		Restaurant  assignFood(Integer restaurantId,Set<Integer> foodId);
		
		List<Food> findFoodByRestaurantId(Integer id);
		
		List<Order> findOrdersByRestaurantId(Integer id);
}
