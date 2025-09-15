package satya.orderapp.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentDto {
	@NotNull
	@Schema(description = "This field specifies the list of OrderItemRequest objects")
 private List<OrderItemRequest> orderItems;
 @JsonProperty("isPaymentSuccessful")
 @Schema(description = "This field specifies if the payment is successful or not",example = "true")
 private boolean isPaymentSuccessful;
 @NotNull
 @Schema(description = "This field specifies the restaurant ID",example = "52") 
 private Integer restaurantId;
 
 @NotNull
 @Schema(description = "This field specifies the user ID",example = "2")
 private Integer userId;
}
