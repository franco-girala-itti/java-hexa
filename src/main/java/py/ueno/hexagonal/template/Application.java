package py.ueno.hexagonal.template;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import py.ueno.hexagonal.template.domain.annotations.*;

@SpringBootApplication
@EnableFeignClients
@ComponentScan(basePackages = {"py.ueno"},
		includeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = {UseCase.class, OutboundDBAdapter.class, InboundRestAdapter.class, InboundQueueAdapter.class, OutboundAPIAdapter.class}))
public class Application {
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
