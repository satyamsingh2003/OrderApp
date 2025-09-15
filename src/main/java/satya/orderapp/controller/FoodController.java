package satya.orderapp.controller;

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
import satya.orderapp.service.FoodService;

@RestController
@RequestMapping("/food/api")
public class FoodController {
	@Autowired
	private FoodService foodService;
	@PostMapping("/save")
	public ResponseEntity<ResponseStrucure<Food>> createFood(@RequestBody Food food){
		ResponseStrucure<Food> apiResponse = new ResponseStrucure<Food>();
		apiResponse.setData(foodService.createFood(food));
		apiResponse.setMessage("Food Object Created Successfully");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		return new ResponseEntity<ResponseStrucure<Food>>(apiResponse,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/delete/{foodId}")
	public ResponseEntity<?> deleteFood(@PathVariable Integer foodId) {
		foodService.deleteFood(foodId);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStrucure<Food>> getRestaurant(@PathVariable Integer id){
		ResponseStrucure<Food> apiResponse = new ResponseStrucure<Food>();
		apiResponse.setData(foodService.getFoodById(id));
		apiResponse.setMessage("Food Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<Food>>(apiResponse,HttpStatus.OK);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStrucure<Page<Food>>> getAllRestaurants(
			@RequestParam(defaultValue = "0") int pageNum,
			@RequestParam(defaultValue = "5" ,required = false) int pageSize
			){
		ResponseStrucure<Page<Food>> apiResponse = new ResponseStrucure<Page<Food>>();
		apiResponse.setData(foodService.getAllFood(pageNum, pageSize));
		apiResponse.setMessage("Food Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseStrucure<Food>> updateRestaurantById(@PathVariable Integer id, @RequestBody Food food){
		ResponseStrucure<Food> apiResponse = new ResponseStrucure<Food>();
		apiResponse.setData(foodService.updateFood(food, id));
		apiResponse.setMessage("Food Object Updated Successfully");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<Food>>(apiResponse,HttpStatus.OK);
	}
	
}
