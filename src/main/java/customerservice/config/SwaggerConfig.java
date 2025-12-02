package customerservice.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.*;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI apiDetails() {
        return new OpenAPI()
                .info(new Info().title("Customer API")
                        .description("Spring Boot REST API Documentation")
                        .version("1.0.0"));
    }
}
