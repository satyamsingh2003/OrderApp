package satya.orderapp.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import satya.orderapp.entity.Food;
import satya.orderapp.entity.Order;
import satya.orderapp.entity.Restaurant;
import satya.orderapp.repository.FoodRepository;
import satya.orderapp.repository.RestaurantRepo;
import satya.orderapp.service.RestaurantService;
@Service
public class RestaurantServiceImpl implements RestaurantService {
	
	@Autowired
	private RestaurantRepo restaurantRepo;
	
	@Autowired
	private FoodRepository foodRepository;
	
	@Override
	public Restaurant createRestaurant(Restaurant restaurant) {
		return restaurantRepo.save(restaurant);
	}
	@Override
	public Restaurant getById(Integer id) {
		Optional<Restaurant> response = restaurantRepo.findById(id);
		if(response.isPresent()) {
			return response.get();
		}
		else {
			throw new NoSuchElementException("No Restaurant with this : "+id+" found.");
		}
		//		return response.get().
	}
//	@Override
//	public List<Restaurant> getAllRestaurants() {
//		List<Restaurant> response = restaurantRepo.findAll();
//		if(response.isEmpty()) {
//			throw new NoSuchElementException();
//		}
//		else {
//			return response;
//		}
//			
//		}
	@Override
	public Page<Restaurant> getAllRestaurants(int pageNum, int pageSize, String sortBy) {
		if(pageNum<0)
		{
			Sort sort = Sort.by(sortBy).descending();
			Pageable pageable = PageRequest.of(0, pageSize, sort);
			Page<Restaurant> page = restaurantRepo.findAll(pageable);
			return page;
		}
		Sort sort = Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(pageNum, pageSize, sort);
		Page<Restaurant> page = restaurantRepo.findAll(pageable);
		if(page.getTotalPages()<pageNum)
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,"page not found");
		return page;
	}
	
	@Override
	public Restaurant updateRestaurantById(Integer id, Restaurant restaurant) {
		Restaurant existing = getById(id);
		existing.setAddress(restaurant.getAddress());
		existing.setContactNumber(restaurant.getContactNumber());
		existing.setEmail(restaurant.getEmail());
		existing.setName(restaurant.getName());
		return restaurantRepo.save(existing);
		
	}
	@Override
	public void deleteRestaurantById(Integer id) {
		Restaurant r= getById(id);
		restaurantRepo.delete(r);
	}
	@Override
	public Restaurant assignFood(Integer restaurantId, Set<Integer> foodId) {
		List<Food> foodItems = new ArrayList<Food>();
		Restaurant r = getById(restaurantId);
		for(Integer id :foodId) {
			Food food = foodRepository.findById(id).orElseThrow(()->new NoSuchElementException("Food with this id : "+id+" is not present"));
			foodItems.add(food);
		}
		r.setFoods(foodItems);
		return restaurantRepo.save(r);
	
	}
	@Override
	public List<Food> findFoodByRestaurantId(Integer id) {
		List<Food> food = restaurantRepo.findFoodByRestaurantId(id);
		if(food == null || food.size()==0) {
			throw new NoSuchElementException("Restaurant with ID : "+id+" not found or the food is not assigned to the restaurant");
		}
		else {
			return food;
		}
	}
	@Override
	public List<Order> findOrdersByRestaurantId(Integer id) {
		List<Order> orders = restaurantRepo.findOrderByRestaurantId(id);
		if(orders==null || orders.size()==0) {
			throw new NoSuchElementException("Restaurant with ID : "+id+" not found or there are no orders");
		}
		else {
			return orders;
		}
	}
	
	
	}


