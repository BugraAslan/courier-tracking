package nakitera.orderservice.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ExceptionInfo {

    UNKNOWN(999, HttpStatus.INTERNAL_SERVER_ERROR, "Unknown error!"),
    AUTH(888, HttpStatus.UNAUTHORIZED, "Please check username and password!"),
    UNAUTHORIZE(889, HttpStatus.UNAUTHORIZED, "Unauthorized!"),
    VALIDATION_ERROR(1000, HttpStatus.BAD_REQUEST, "Validation error!"),
    ORDER_NOT_FOUND(1001, HttpStatus.NOT_FOUND, "Order not found!"),
    ORDER_CREATION(1002, HttpStatus.NOT_ACCEPTABLE, "Failed order creation!"),
    INVALID_ORDER_STATUS(1003, HttpStatus.BAD_REQUEST, "Invalid order status!"),
    UNSUPPORTED_PROCESS_TYPE(1004, HttpStatus.BAD_REQUEST, "Unsupported order process type!"),
    ORDER_MATCHING(1005, HttpStatus.NOT_ACCEPTABLE, "Failed order matching!"),
    ORDER_CANCELLATION(1006, HttpStatus.NOT_ACCEPTABLE, "Failed order cancellation!"),
    ASSET_CREATION(1007, HttpStatus.NOT_ACCEPTABLE, "Failed asset creation!"),
    ASSET_RESERVATION(1008, HttpStatus.NOT_ACCEPTABLE, "Failed asset reservation!"),
    ASSET_RELEASING(1009, HttpStatus.NOT_ACCEPTABLE, "Failed asset releasing!"),
    CUSTOMER_INFO(1010, HttpStatus.UNAUTHORIZED, "Failed customer info fetching!"),
    CUSTOMER_ID_NOT_FOUND(1011, HttpStatus.BAD_REQUEST, "Customer id not found!"),
    ASSET_FETCHING(1012, HttpStatus.BAD_REQUEST, "Failed customer asset fetching!");

    private final int code;
    private final HttpStatus httpStatus;
    private final String message;
}
