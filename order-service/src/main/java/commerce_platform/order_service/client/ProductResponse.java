package commerce_platform.order_service.client;

import java.math.BigDecimal;

public record ProductResponse(Long productId, String productName, BigDecimal price, Integer qty) {

}
