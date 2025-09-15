 package satya.orderapp.controller;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import satya.orderapp.dto.ResponseStrucure;
import satya.orderapp.entity.Food;
import satya.orderapp.entity.Order;
import satya.orderapp.entity.Restaurant;
import satya.orderapp.service.RestaurantService;

@RestController
@RequestMapping("/restaurant/api")
public class RestaurantController {
	
	@Autowired
//	@Qualifier
	private RestaurantService restaurantService;
	@PostMapping("/save")
	public ResponseEntity<ResponseStrucure<Restaurant>> createRestaurant(@RequestBody Restaurant restaurant){
		ResponseStrucure<Restaurant> rs =  new ResponseStrucure<Restaurant>();
		rs.setMessage("Restaurant Object Created Successfully");
		rs.setStatusCode(HttpStatus.ACCEPTED.value());
		rs.setData(restaurantService.createRestaurant(restaurant));
		return new ResponseEntity<ResponseStrucure<Restaurant>>(rs,HttpStatus.ACCEPTED);
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStrucure<Restaurant>> getRestaurant(@PathVariable Integer id){
		ResponseStrucure<Restaurant> apiResponse = new ResponseStrucure<Restaurant>();
		apiResponse.setData(restaurantService.getById(id));
		apiResponse.setMessage("Restaurant Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<Restaurant>>(apiResponse,HttpStatus.OK);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStrucure<Page<Restaurant>>> getAllRestaurants(
			@RequestParam(defaultValue = "0") int pageNum,
			@RequestParam(defaultValue = "5") int pageSize,
			@RequestParam(defaultValue = "createdAt",required = false) String sortBy
			){
		ResponseStrucure<Page<Restaurant>> apiResponse = new ResponseStrucure<Page<Restaurant>>();
		apiResponse.setData(restaurantService.getAllRestaurants(pageNum, pageSize, sortBy));
		apiResponse.setMessage("Restaurant Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseStrucure<Restaurant>> updateRestaurantById(@PathVariable Integer id, @RequestBody Restaurant restaurant){
		ResponseStrucure<Restaurant> apiResponse = new ResponseStrucure<Restaurant>();
		apiResponse.setData(restaurantService.updateRestaurantById(id, restaurant));
		apiResponse.setMessage("Restaurant Object Updated Successfully");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<Restaurant>>(apiResponse,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteRestaurantById(@PathVariable Integer id) {
		restaurantService.deleteRestaurantById(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);		
	}
	
	@PostMapping("/{restaurantId}/assignFood")
	public ResponseEntity<ResponseStrucure<Restaurant>> assignFood(@PathVariable Integer restaurantId 
			,@RequestBody Set<Integer> foodIds) 
	{
		ResponseStrucure<Restaurant> apiResponse =  new ResponseStrucure<Restaurant>();
		apiResponse.setMessage("Assigned");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		apiResponse.setData(restaurantService.assignFood(restaurantId, foodIds));
		return ResponseEntity.ok(apiResponse);
	}
	
	
	@GetMapping("/{id}/getAll")
	public ResponseEntity<ResponseStrucure<List<Food>>> getFoodByRestaurant(@PathVariable int id){
		ResponseStrucure<List<Food>> apiResponse = new ResponseStrucure<List<Food>>();
		apiResponse.setData(restaurantService.findFoodByRestaurantId(id));
		apiResponse.setMessage("Food Items Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<List<Food>>>(apiResponse,HttpStatus.OK);
	}

	@GetMapping("/{id}/getAllOrders")
	public ResponseEntity<ResponseStrucure<List<Order>>> getOrderByRestaurant(@PathVariable Integer id){
		ResponseStrucure<List<Order>> apiResponse = new ResponseStrucure<List<Order>>();
		apiResponse.setData(restaurantService.findOrdersByRestaurantId(id));
		apiResponse.setMessage("Orders found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<List<Order>>>(apiResponse,HttpStatus.OK);
		
		
	}
}


	