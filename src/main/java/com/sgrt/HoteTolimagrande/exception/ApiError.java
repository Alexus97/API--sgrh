package com.sgrt.HoteTolimagrande.exception;

import lombok.Builder;
import lombok.Data;
import java.time.OffsetDateTime;

@Data
@Builder
public class ApiError {
    private OffsetDateTime timestamp;
    private String message;
    private String detail;
    private String status;
}
