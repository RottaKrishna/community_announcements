package com.smartcity.community_announcement_service.controller;

import com.smartcity.community_announcement_service.dto.AnnouncementResponseDto;
import com.smartcity.community_announcement_service.entity.Announcement;
import com.smartcity.community_announcement_service.service.AnnouncementService;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/announcements")
public class AnnouncementController {

    private final AnnouncementService announcementService;

    public AnnouncementController(AnnouncementService announcementService) {
        this.announcementService = announcementService;
    }


     // Create announcement

    @PostMapping
    public Announcement createAnnouncement(
            @RequestParam String message,
            @RequestParam String scope,
            @RequestParam(required = false) Long areaId,
            @RequestParam LocalDateTime startTime,
            @RequestParam LocalDateTime endTime

    ) {
        return announcementService.createAnnouncement(
                message,
                scope,
                areaId,
                startTime,
                endTime

        );
    }


     // Edit announcement

    @PutMapping("/{id}")
    public Announcement editAnnouncement(
            @PathVariable Long id,
            @RequestParam String message,
            @RequestParam String scope,
            @RequestParam(required = false) Long areaId,
            @RequestParam LocalDateTime startTime,
            @RequestParam LocalDateTime endTime

    ) {
        return announcementService.editAnnouncement(
                id,
                message,
                scope,
                areaId,
                startTime,
                endTime

        );
    }


     // Activate / Deactivate announcement

    @PatchMapping("/{id}/status")
    public Announcement updateStatus(
            @PathVariable Long id,
            @RequestParam boolean activate

    ) {
        return announcementService.updateAnnouncementStatus(
                id,
                activate

        );
    }


     // Get my announcements

    @GetMapping("/my")
    public List<Announcement> getMyAnnouncements(

    ) {
        return announcementService.getMyAnnouncements();
    }

     // Get announcements for citizen

    @GetMapping("/citizen")
    public List<AnnouncementResponseDto> getAnnouncementsForCitizen(

    ) {
        return announcementService.getAnnouncementsForCitizen();
    }


}

