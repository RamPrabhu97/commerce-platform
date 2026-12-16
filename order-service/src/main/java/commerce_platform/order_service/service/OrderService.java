package commerce_platform.order_service.service;

import org.springframework.stereotype.Service;

import commerce_platform.order_service.client.ProductClient;
import commerce_platform.order_service.client.ProductResponse;
import commerce_platform.order_service.dto.OrderRequest;
import commerce_platform.order_service.dto.OrderResponse;

@Service
public class OrderService {

	private ProductClient client;

	public OrderService(ProductClient client) {
		this.client = client;
	}

	public OrderResponse placeOrder(OrderRequest orderRequest) {
		ProductResponse product = this.client.getProduct(orderRequest.getProductId());

		if (product != null) {

		}
		return mapToOrderResponse(product);
	}

	public OrderResponse mapToOrderResponse(ProductResponse product) {
		return new OrderResponse(product.productId(), product.productName(), product.price(), product.qty());
	}
}
