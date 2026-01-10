package com.smartcity.community_announcement_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AnnouncementResponseDto {

    private Long id;
    private String message;
    private String scope;          // CITY / AREA
    private String areaName;       // null for CITY
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime createdAt; // announcement created time
    private String state;          // ACTIVE / UPCOMING / EXPIRED
}

