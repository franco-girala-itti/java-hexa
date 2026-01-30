package py.ueno.hexagonal.template.application.ports;

import py.ueno.hexagonal.template.domain.entities.Example;
import py.ueno.hexagonal.template.domain.entities.ExampleCode;

public interface ExamplePort {
    ExampleCode get(Example example);
}
