package eureka.server;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RestClient {


    @Bean
    @LoadBalanced
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }


    PaymentDto payment = restClientBuilder.build()
            .get()
            .uri("lb://PAYMENT-SERVICE/api/v1/payments/{id}", paymentId)
            .retrieve()
            .body(PaymentDto.class);
}
