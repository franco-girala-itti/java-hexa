package py.ueno.hexagonal.template.domain.entities;

import org.apache.commons.lang3.StringUtils;
import py.ueno.hexagonal.template.domain.exceptions.DomainException;

public record Example(String code) {

    public Example(String code) {
        this.code = code;
        validateCode();
    }

    private void validateCode() {
        DomainException domainException = new DomainException("Invalid Example tried to be created");
        if (StringUtils.isBlank(code)) {
            domainException.add("code", "code can not be blank");
        }
        if (StringUtils.length(code) > 10) {
            domainException.add("code", "code can not have more than 10 characters");
        }
        if (!StringUtils.isBlank(code) && !code.matches("^[a-z0-9]+$")) {
            domainException.add("code","code should match ^[a-z0-9]+$");
        }

        domainException.throwIfHasErrors();
    }

    public Example doExampleStuff(ExampleCode externalId) {
        return new Example(code + externalId.code());
    }
}
