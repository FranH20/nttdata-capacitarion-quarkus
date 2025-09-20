package nttdata.franh.v1.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        String error,
        String message,
        String timestamp,
        int status,
        String path
) {
    public static ErrorResponse of(String error, String message, int status, String path) {
        return new ErrorResponse(
                error,
                message,
                LocalDateTime.now().toString(),
                status,
                path
        );
    }
}
