package satya.orderapp.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import satya.orderapp.dto.BillResponse;
import satya.orderapp.dto.OrderItemRequest;
import satya.orderapp.dto.OrderRequest;
import satya.orderapp.dto.PaymentDto;
import satya.orderapp.entity.Food;
import satya.orderapp.entity.Order;
import satya.orderapp.entity.OrderItem;

import satya.orderapp.entity.OrderStatus;
import satya.orderapp.entity.Restaurant;
import satya.orderapp.entity.User;
import satya.orderapp.exception.PaymentFailedException;
import satya.orderapp.repository.OrderRepository;
import satya.orderapp.service.FoodService;
import satya.orderapp.service.OrderService;
import satya.orderapp.service.RestaurantService;
import satya.orderapp.service.UserService;


@Service
@AllArgsConstructor
public class OrderServiceImplementatiton implements OrderService {

	
	private final RestaurantService restaurantService;
	private final FoodService foodService;
	
	private final OrderRepository orderRepository;
	private final UserService userService;
//	private final OrderItemRepository itemRepository;
	
	@Override
	public BillResponse generateBill(OrderRequest orderRequest) {
	 Restaurant restaurant = restaurantService.getById(orderRequest.getRestaurantId());
	 StringBuilder summary = new StringBuilder();
	 float totalPrice=0;
	 
	 for(OrderItemRequest orderItem : orderRequest.getOrderItems()) {
		 Food food = foodService.getFoodById(orderItem.getFoodId());
		 float price = food.getPrice() * orderItem.getQuantity();
		 totalPrice += price;
		 summary.append(food.getName()).append(" X ").append(orderItem.getQuantity()).append(" = ").append(price).append("\n");
	 }
	return new BillResponse(restaurant.getName(),summary.toString(),totalPrice);
	}


	@Override
	public String payAndPlaceOrder(PaymentDto payment) {
//		System.out.println("Payment successful? " + payment.isPaymentSuccessful());
		if(payment.isPaymentSuccessful()) {
			Order order = new Order();
			order.setStatus(OrderStatus.PLACED);
			
			Restaurant restaurant = restaurantService.getById(payment.getRestaurantId());
			order.setRestuarant(restaurant);
			
			User user = userService.getUser(payment.getUserId());
			order.setUser(user);
			
			List<OrderItem> items = new ArrayList<OrderItem>();
			double totalPrice = 0;
			for(OrderItemRequest request : payment.getOrderItems()) {
				Food food = foodService.getFoodById(request.getFoodId());
				OrderItem orderItem = new OrderItem();
				orderItem.setFood(food);
				orderItem.setQuantity(request.getQuantity());
				orderItem.setOrder(order);
				items.add(orderItem);
				
				double price  = food.getPrice()* request.getQuantity();
				totalPrice += price;
//				itemRepository.save(orderItem);
				
			}
			
			order.setTotalPrice(totalPrice);
			order.setOrderItems(items);
			orderRepository.save(order);
			return "order have been placed";
		}
		else {
			throw new PaymentFailedException("Payment was not successful , hence order cannot be placed");
		}
	}


	@Override
	public void deleteOrder(Integer id) {
		Order order = getOrder(id);
		orderRepository.delete(order);
	}


	@Override
	public Order getOrder(Integer id) {
		Optional<Order> order = orderRepository.findById(id);
		if(order.isPresent()) {
			return order.get();
		}
		throw new NoSuchElementException("Order with ID : "+id+" does not exist");
	}


	@Override
	public Order updateStatusByAdmin(OrderStatus status, Integer id) {
		Order order = getOrder(id);
		order.setStatus(status);
		return orderRepository.save(order);
	}


	@Override
	public String cancelOrder(Integer id) {
		Order order = getOrder(id);
		order.setStatus(OrderStatus.CANCELLED);
		orderRepository.save(order);
		return "Order cancelled, your money will be refunded in 2 business days";
	}

}
