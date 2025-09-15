package satya.orderapp.service;


import satya.orderapp.dto.BillResponse;
import satya.orderapp.dto.OrderRequest;
import satya.orderapp.dto.PaymentDto;
import satya.orderapp.entity.Order;
import satya.orderapp.entity.OrderStatus;

public interface OrderService {
	
	BillResponse generateBill(OrderRequest orderRequest);
	
	String payAndPlaceOrder(PaymentDto payment);
	
	void deleteOrder(Integer id);
	Order getOrder(Integer id);
	Order updateStatusByAdmin(OrderStatus status ,Integer id);
	String cancelOrder(Integer id);
	
	//getAllOrder
}
