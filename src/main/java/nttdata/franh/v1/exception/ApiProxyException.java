package nttdata.franh.v1.exception;

public class ApiProxyException extends RuntimeException {
    public ApiProxyException(String message) {
        super(message);
    }
    public ApiProxyException(String message, Throwable cause) {
        super(message, cause);
    }
}
