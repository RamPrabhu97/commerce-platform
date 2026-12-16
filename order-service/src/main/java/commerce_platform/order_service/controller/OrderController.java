package commerce_platform.order_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import commerce_platform.order_service.dto.OrderRequest;
import commerce_platform.order_service.dto.OrderResponse;
import commerce_platform.order_service.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

	private OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@PostMapping("/create")
	public OrderResponse placeOrder(@RequestBody OrderRequest orderRequest) {

		OrderResponse result = this.orderService.placeOrder(orderRequest);

		return result;
	}
}
