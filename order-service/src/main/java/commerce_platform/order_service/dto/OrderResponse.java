package commerce_platform.order_service.dto;

import java.math.BigDecimal;

public record OrderResponse(Long orderId, String productName, BigDecimal price, int qty) {

}
