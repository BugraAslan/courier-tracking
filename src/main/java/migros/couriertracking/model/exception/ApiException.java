package nakitera.orderservice.model.exception;

import lombok.Getter;
import nakitera.orderservice.model.enums.ExceptionInfo;

@Getter
public class ApiException extends RuntimeException {

    private final ExceptionInfo exceptionInfo;

    public ApiException(ExceptionInfo exceptionInfo) {
        super(exceptionInfo.getMessage());
        this.exceptionInfo = exceptionInfo;
    }
}
