package org.leetjourney.common.exception;

import java.util.Objects;
import org.springframework.http.HttpStatus;

/**
 * Base runtime exception for shared domain and HTTP-mapped errors across services.
 */
public abstract class BaseException extends RuntimeException {

    private final HttpStatus status;
    private final String errorCode;

    protected BaseException(HttpStatus status, String message) {
        this(status, null, message);
    }

    protected BaseException(HttpStatus status, String errorCode, String message) {
        super(message);
        this.status = Objects.requireNonNull(status, "status must not be null");
        this.errorCode = errorCode;
    }

    protected BaseException(HttpStatus status, String message, Throwable cause) {
        this(status, null, message, cause);
    }

    protected BaseException(HttpStatus status, String errorCode, String message, Throwable cause) {
        super(message, cause);
        this.status = Objects.requireNonNull(status, "status must not be null");
        this.errorCode = errorCode;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
