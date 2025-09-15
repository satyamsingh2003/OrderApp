package satya.orderapp.exception;

import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import satya.orderapp.dto.ResponseStrucure;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
	
	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<ResponseStrucure<String>> noSuchElement(NoSuchElementException exc){
		ResponseStrucure<String> response = new ResponseStrucure<String>();
		response.setData(exc.getMessage());
		response.setMessage("Exception Found And Handled");
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		
		return new ResponseEntity<ResponseStrucure<String>>(response,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(PaymentFailedException.class)
	public ResponseEntity<ResponseStrucure<String>> paymentFailedException(PaymentFailedException exc){
		ResponseStrucure<String> response = new ResponseStrucure<String>();
		response.setData(exc.getMessage());
		response.setMessage("Exception handled");
		response.setStatusCode(HttpStatus.NOT_ACCEPTABLE.value());
		
		return new ResponseEntity<ResponseStrucure<String>>(response,HttpStatus.NOT_ACCEPTABLE);
	}
}
