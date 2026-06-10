package example.springboot.httprequestseasysetup.config;

import example.springboot.httprequestseasysetup.service.TodoService;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(TodoService.class)
public class HttpClientConfig {
}
