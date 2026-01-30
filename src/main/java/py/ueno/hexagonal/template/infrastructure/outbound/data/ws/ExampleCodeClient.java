package py.ueno.hexagonal.template.infrastructure.outbound.data.ws;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import py.ueno.hexagonal.template.infrastructure.outbound.data.ws.dtos.ExampleCodeResponseDto;

@FeignClient(name = "exampleClient", url = "${example.client.url}")
public interface ExampleCodeClient {

    @GetMapping("/code/{code}")
    ExampleCodeResponseDto get(@PathVariable String code);
}
