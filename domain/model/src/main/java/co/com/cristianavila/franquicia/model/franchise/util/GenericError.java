package co.com.cristianavila.franquicia.model.franchise.util;

import lombok.Getter;

@Getter
public class GenericError extends RuntimeException {

    private final ErrorType errorType;

    public GenericError(ErrorType errorType) {
        super(errorType.title());
        this.errorType = errorType;
    }
}
