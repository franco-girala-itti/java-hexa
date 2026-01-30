package py.ueno.hexagonal.template.domain.usecases;

import py.ueno.hexagonal.template.domain.entities.Example;

public interface CreateExampleUseCase {
    Example execute(Example example);
}
