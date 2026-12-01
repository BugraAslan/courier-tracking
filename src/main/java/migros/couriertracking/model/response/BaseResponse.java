package nakitera.orderservice.model.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class BaseResponse {

    private boolean success;
    private String message;
    private Object data;
    private ExceptionResponse error;
    @Builder.Default
    private long timestamp = Timestamp.valueOf(LocalDateTime.now()).getTime();
}
