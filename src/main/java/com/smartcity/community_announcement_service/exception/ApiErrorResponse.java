package com.smartcity.community_announcement_service.exception;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class ApiErrorResponse {

    private String errorCode;
    private String message;
    private LocalDateTime timestamp;
}

