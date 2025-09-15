package satya.orderapp.dto;

import lombok.Data;

@Data
public class ResponseStrucure<T> {
	
	private int statusCode;
	
	private String message;
	
	private T data;

}
