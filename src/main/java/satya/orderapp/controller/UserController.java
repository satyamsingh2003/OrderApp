package satya.orderapp.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import satya.orderapp.dto.ResponseStrucure;
import satya.orderapp.entity.User;
import satya.orderapp.service.UserService;

@Tag(name="User Controller" ,description = "Operations related to user management")
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;


	@Operation(summary= "Creates an User")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201",description = "User Created Successfully"),
			@ApiResponse(responseCode = "500",description = "Internal Server Error"),
			@ApiResponse(responseCode = "400",description = "Method Argument Invalid")
			
	})
	@PostMapping("/save")
	public ResponseEntity<ResponseStrucure<User>> createUser(@Valid @RequestBody User user){
		User response = userService.createUser(user);
		ResponseStrucure<User> apiResponse = new ResponseStrucure<User>();
		apiResponse.setData(response);
		apiResponse.setMessage("User is created ");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		return new ResponseEntity<ResponseStrucure<User>>(apiResponse,HttpStatus.CREATED);
	}
	
	@Operation(summary="Fetchs an User")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200",description = "user fetched"),
		@ApiResponse(responseCode = "404",description = "user with id does not exist"),
		@ApiResponse(responseCode = "400",description = "bad request")
	})
	@GetMapping("/{id}/get")
	public ResponseEntity<ResponseStrucure<User>> getUser(@PathVariable Integer id){
		User response = userService.getUser(id);
		ResponseStrucure<User> apiResponse = new ResponseStrucure<User>();
		apiResponse.setData(response);
		apiResponse.setMessage("User is found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<User>>(apiResponse,HttpStatus.OK);
	}
	
	@Operation(summary="Fetches all User")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200",description = "fetches all users"),
		@ApiResponse(responseCode = "500",description = "Internal Server Error")
	})
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStrucure<List<User>>> getAllUsers(){
		List<User> response = userService.getAllUsers();
		ResponseStrucure<List<User>> apiResponse = new ResponseStrucure<List<User>>();
		apiResponse.setData(response);
		apiResponse.setMessage("Users Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStrucure<List<User>>>(apiResponse,HttpStatus.OK);
	}
	
	@Operation(summary = "Updates an user")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "user updated successfully"),
			@ApiResponse(responseCode = "404", description = "user with ID not found"),
			@ApiResponse(responseCode = "400", description = "method argument invalid"),
	})
	@PutMapping("/{id}/update")
	public ResponseEntity<ResponseStrucure<User>> updateUser(@Valid @RequestBody User user,@PathVariable Integer id){
		User response = userService.updateUser(user, id);
		ResponseStrucure<User> apiResponse = new ResponseStrucure<User>();
		apiResponse.setData(response);
		apiResponse.setMessage("User Updated");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<User>>(apiResponse,HttpStatus.OK);
	}
	
	@Operation(summary = "Deletes an user")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "204", description = "user deleted successfully"),
			@ApiResponse(responseCode = "404", description = "user with ID not found")
	})
	@DeleteMapping("/{id}/delete")
	public ResponseEntity deleteUser(@PathVariable Integer id) {
		userService.deleteUser(id);
		return new ResponseEntity(HttpStatus.NO_CONTENT);
	}
	
	@Operation(summary = "Image uploaded successfully")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Image uploaded successfully"),
			@ApiResponse(responseCode = "404", description = "User with ID not found"),
			@ApiResponse(responseCode = "500", description = "Internal server error")
	})
	@PatchMapping("/{id}/user/uploadImage")
	public ResponseEntity<ResponseStrucure<String>> uploadImage(@RequestParam MultipartFile image,
			@PathVariable Integer id) throws IOException{
		String response = userService.uploadImage(image, id);
		ResponseStrucure<String> apiRespose = new ResponseStrucure<String>();
		apiRespose.setData(response);
		apiRespose.setMessage("Success");
		apiRespose.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<>(apiRespose,HttpStatus.OK);
	}
	
	
	@Operation(summary = "Fetches image")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Image fetched successfully"),
			@ApiResponse(responseCode = "404", description = "User with ID not found")
	})
	@GetMapping(value="/{id}/user/getImage")
	public ResponseEntity<byte[]> getImage(@PathVariable Integer id){
		byte[] image = userService.getImage(id);  
		return ResponseEntity.ok()
				.contentType(MediaType.IMAGE_JPEG)
				.body(image);
	}
	
}
