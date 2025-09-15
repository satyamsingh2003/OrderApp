package satya.orderapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import satya.orderapp.dto.BillResponse;
import satya.orderapp.dto.OrderRequest;
import satya.orderapp.dto.PaymentDto;
import satya.orderapp.dto.ResponseStrucure;
import satya.orderapp.entity.Order;
import satya.orderapp.entity.OrderStatus;
import satya.orderapp.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	@Autowired
	private OrderService orderService;
	
	@PostMapping("/generate-bill")
	public ResponseEntity<ResponseStrucure<BillResponse>> generateBill(@Valid @RequestBody OrderRequest orderRequest){
		BillResponse billResponse  = orderService.generateBill(orderRequest);
		ResponseStrucure<BillResponse> apiResponse = new ResponseStrucure<BillResponse>();
		apiResponse.setData(billResponse);
		apiResponse.setMessage("Bill has been generated");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		return new ResponseEntity<ResponseStrucure<BillResponse>>(apiResponse,HttpStatus.CREATED);
	}
	
	@PostMapping("/pay-and-place-order")
	public ResponseEntity<ResponseStrucure<String>> payAndPlace(@Valid @RequestBody PaymentDto payment){
		String data = orderService.payAndPlaceOrder(payment);
		ResponseStrucure<String> apiResponse = new ResponseStrucure<String>();
		apiResponse.setData(data);
		apiResponse.setMessage("Order Placed");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		return new ResponseEntity<ResponseStrucure<String>>(apiResponse,HttpStatus.CREATED);
 	}
	
	@GetMapping("/{id}/get")
	public ResponseEntity<ResponseStrucure<Order>> getOrder(@PathVariable Integer id){
		Order order = orderService.getOrder(id);
		ResponseStrucure<Order> apiResponse = new ResponseStrucure<Order>();
		apiResponse.setData(order);
		apiResponse.setMessage("Found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<Order>>(apiResponse,HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}/delete")
	public ResponseEntity<Object> deleteOrder(@PathVariable Integer id) {
		orderService.deleteOrder(id);
		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}
	
	@PatchMapping("{id}/updateStatus")
	public ResponseEntity<ResponseStrucure<Order>> updateStatus(@PathVariable Integer id , @RequestParam OrderStatus status){
		Order order = orderService.updateStatusByAdmin(status, id);
		ResponseStrucure<Order> apiResponse = new ResponseStrucure<Order>();
		apiResponse.setData(order);
		apiResponse.setMessage("Status Updated");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<Order>>(apiResponse,HttpStatus.OK);
	}
	
	@PatchMapping("{id}/cancelOrder")
	public ResponseEntity<ResponseStrucure<String>> cancelOrder(@PathVariable Integer id){
		String response = orderService.cancelOrder(id);
		ResponseStrucure<String> apiResponse = new ResponseStrucure<String>();
		apiResponse.setData(response);
		apiResponse.setMessage("Order got cancelled");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStrucure<String>>(apiResponse,HttpStatus.OK);
	}
	
//	@GetMapping(/)--pending getAllOrder-  
}
