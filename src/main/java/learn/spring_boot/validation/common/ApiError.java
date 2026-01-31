package learn.spring_boot.validation.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiError {
    private LocalDateTime timestamp;
    private int status;
    private Map<String, String> message;


    public ApiError(Map<String, String> errorMessages)
    {
        this.timestamp = LocalDateTime.now();
        this.status = 400;
        this.message = errorMessages;
    }
}
