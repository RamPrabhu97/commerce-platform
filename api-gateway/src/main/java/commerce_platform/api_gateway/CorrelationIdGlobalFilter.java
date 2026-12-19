
package commerce_platform.api_gateway;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class CorrelationIdGlobalFilter implements GlobalFilter, Ordered {

	private static final Logger log = LoggerFactory.getLogger(CorrelationIdGlobalFilter.class);

	private static final String CORRELATION_ID = "X-Correlation-ID";

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

		// 1. Generate a unique ID for this request
		String correlationId = UUID.randomUUID().toString();

		// 2. Add the ID to the downstream request
		ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
				.headers(headers -> headers.set(CORRELATION_ID, correlationId)).build();

		// 3. Add the same ID to the response
		exchange.getResponse().getHeaders().set(CORRELATION_ID, correlationId);

		// 4. Log the incoming request
		log.info("Correlation ID: {} | Method: {} | Path: {}", correlationId, mutatedRequest.getMethod(),
				mutatedRequest.getURI().getPath());

		// 5. Continue the Gateway filter chain
		return chain.filter(exchange.mutate().request(mutatedRequest).build());
	}

	@Override
	public int getOrder() {
		return -1;
	}
}
