package satya.orderapp.service.impl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import satya.orderapp.entity.Food;
import satya.orderapp.entity.Restaurant;
import satya.orderapp.repository.FoodRepository;
import satya.orderapp.repository.RestaurantRepo;
import satya.orderapp.service.FoodService;

@Service
public class FoodServiceImpl implements FoodService {


	@Autowired
	private FoodRepository foodRepository;
	
	@Autowired
	private RestaurantRepo restaurantRepo;
	
	@Override
	public Food createFood(Food food) {
		return foodRepository.save(food);
	}

	@Override
	public Food getFoodById(Integer id) {
		Optional<Food> response = foodRepository.findById(id);
		if(response.isPresent()) {
			return response.get();
		}
		else {
			throw new NoSuchElementException("No Food with this : "+id+" found.");
		}
	}

	@Override
	public Page<Food> getAllFood(int pageNum, int pageSize) {
		if(pageNum<0)
		{
			Pageable pageable = PageRequest.of(0, pageSize);
			Page<Food> page = foodRepository.findAll(pageable);
			return page;
		}
		Pageable pageable = PageRequest.of(pageNum, pageSize);
		Page<Food> page = foodRepository.findAll(pageable);
		if(page.getTotalPages()<pageNum)
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,"page not found");
		return page;
	}

	@Override
	public Food updateFood(Food food, Integer id) {
		Food existing = getFoodById(id);	
		existing.setDescription(food.getDescription());
		existing.setName(food.getName());
		existing.setPrice(food.getPrice());
		return foodRepository.save(existing);	
	}

	@Override
	public void deleteFood(Integer id) {
		
		Food food = getFoodById(id);
		List<Restaurant> restaurants = food.getRestaurants();
		if(restaurants==null || restaurants.size()==0) {
			foodRepository.delete(food);
			return ;
		}
		
		 for (Restaurant restaurant : food.getRestaurants()) {
		        restaurant.getFoods().remove(food);  
		    }
		 
		 	restaurantRepo.saveAll(restaurants);
		    foodRepository.delete(food); 
	}

}
	