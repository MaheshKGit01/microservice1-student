package com.elms.student.common;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiErrorResponse {
	private int statusCode;
    private String message;
    private boolean success;
    private LocalDateTime timestamp;
}
