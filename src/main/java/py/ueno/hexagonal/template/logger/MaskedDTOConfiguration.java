package py.ueno.hexagonal.template.logger;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import py.ueno.hexagonal.template.infrastructure.adapters.inbound.dtos.ExampleRequestDTO;
import py.ueno.hexagonal.template.interfaces.events.dtos.sqs.ExampleSQSDTO;

@Configuration
public class MaskedDTOConfiguration {

    @Bean
    public MaskedDTO<ExampleRequestDTO> maskedExampleRequestDTO() {
        return new MaskedExampleRequestDTO();
    }

    @Bean
    public MaskedDTO<ExampleSQSDTO> maskedSQSDto() {
        return new MaskedExampleSQSDTO();
    }


}
