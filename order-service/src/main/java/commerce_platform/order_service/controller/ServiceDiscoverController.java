package commerce_platform.order_service.controller;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServiceDiscoverController {

	private final DiscoveryClient discoveryClient;

	public ServiceDiscoverController(DiscoveryClient discoveryClient) {
		this.discoveryClient = discoveryClient;
	}

	@GetMapping("/discovery/product")
	public List<Map<String, Object>> getProductServiceInstances() {

		List<ServiceInstance> instances = discoveryClient.getInstances("product-service");

		return instances.stream().map(instance -> Map.<String, Object>of("serviceId", instance.getServiceId(), "host",
				instance.getHost(), "port", instance.getPort(), "uri", instance.getUri().toString())).toList();
	}
}
