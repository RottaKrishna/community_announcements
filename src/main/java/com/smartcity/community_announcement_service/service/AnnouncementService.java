package com.smartcity.community_announcement_service.service;



import com.smartcity.community_announcement_service.dto.AnnouncementResponseDto;
import com.smartcity.community_announcement_service.entity.Announcement;
import com.smartcity.community_announcement_service.entity.Area;
import com.smartcity.community_announcement_service.entity.CitizenAreaPreference;
import com.smartcity.community_announcement_service.repository.AnnouncementRepository;
import com.smartcity.community_announcement_service.repository.AreaRepository;
import com.smartcity.community_announcement_service.repository.CitizenAreaPreferenceRepository;
import com.smartcity.community_announcement_service.security.UserContext;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AnnouncementService {

    private final AnnouncementRepository announcementRepository;
    private final AreaRepository areaRepository;
    private final CitizenAreaPreferenceRepository preferenceRepository;


    public AnnouncementService(AnnouncementRepository announcementRepository,
                               AreaRepository areaRepository,CitizenAreaPreferenceRepository preferenceRepository) {
        this.announcementRepository = announcementRepository;
        this.areaRepository = areaRepository;
        this.preferenceRepository = preferenceRepository;
    }
    public Announcement createAnnouncement(
            String message,
            String scope,
            Long areaId,
            LocalDateTime startTime,
            LocalDateTime endTime

    ) {
        if (endTime.isBefore(startTime)) {
            throw new IllegalArgumentException("End time must be after start time");
        }

        Announcement announcement = new Announcement();
        announcement.setMessage(message);
        announcement.setScope(scope);
        announcement.setStartTime(startTime);
        announcement.setEndTime(endTime);
        announcement.setCreatedBy(UserContext.get().getUserId());

        announcement.setIsActive(true);

        if ("AREA".equalsIgnoreCase(scope)) {
            Area area = areaRepository.findById(areaId)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid area"));
            announcement.setArea(area);
        }

        return announcementRepository.save(announcement);
    }
    public String getAnnouncementState(Announcement announcement) {
        LocalDateTime now = LocalDateTime.now();

        if (!announcement.getIsActive()) {
            return "INACTIVE";
        }

        if (now.isBefore(announcement.getStartTime())) {
            return "UPCOMING";
        }

        if (now.isAfter(announcement.getEndTime())) {
            return "EXPIRED";
        }

        return "ACTIVE";
    }
    public Announcement editAnnouncement(
            Long announcementId,
            String message,
            String scope,
            Long areaId,
            LocalDateTime startTime,
            LocalDateTime endTime
            //String departmentUserId
    ) {
        Announcement announcement = announcementRepository.findById(announcementId)
                .orElseThrow(() -> new IllegalArgumentException("Announcement not found"));

        // ownership check
        String currentUserId = UserContext.get().getUserId();
        if (!announcement.getCreatedBy().equals(currentUserId)) {
            throw new IllegalArgumentException("You are not allowed to edit this announcement");
        }

        // expiry check
        if (LocalDateTime.now().isAfter(announcement.getEndTime())) {
            throw new IllegalStateException("Expired announcements cannot be edited");
        }

        if (endTime.isBefore(startTime)) {
            throw new IllegalArgumentException("End time must be after start time");
        }

        announcement.setMessage(message);
        announcement.setScope(scope);
        announcement.setStartTime(startTime);
        announcement.setEndTime(endTime);
        announcement.setUpdatedAt(LocalDateTime.now());

        if ("AREA".equalsIgnoreCase(scope)) {
            Area area = areaRepository.findById(areaId)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid area"));
            announcement.setArea(area);
        } else {
            announcement.setArea(null);
        }

        return announcementRepository.save(announcement);
    }
    public Announcement updateAnnouncementStatus(
            Long announcementId,
            boolean activate
           // String departmentUserId
    ) {
        Announcement announcement = announcementRepository.findById(announcementId)
                .orElseThrow(() -> new IllegalArgumentException("Announcement not found"));
        String currentUserId = UserContext.get().getUserId();
        if (!announcement.getCreatedBy().equals(currentUserId)) {
            throw new IllegalArgumentException("You are not allowed to update this announcement");
        }

        if (activate && LocalDateTime.now().isAfter(announcement.getEndTime())) {
            throw new IllegalStateException("Expired announcements cannot be reactivated");
        }

        announcement.setIsActive(activate);
        announcement.setUpdatedAt(LocalDateTime.now());

        return announcementRepository.save(announcement);
    }
    public List<Announcement> getMyAnnouncements() {
        String currentUserId = UserContext.get().getUserId();
        return announcementRepository.findByCreatedByOrderByCreatedAtDesc(currentUserId);
    }
//    public List<Announcement> getAnnouncementsForCitizen(Long citizenId) {
//
//        LocalDateTime now = LocalDateTime.now();
//
//        // 1. Always fetch city-wide announcements
//        List<Announcement> cityAnnouncements =
//                announcementRepository
//                        .findByScopeAndIsActiveTrueAndStartTimeLessThanEqualAndEndTimeGreaterThanEqualOrderByStartTimeDesc(
//                                "CITY",
//                                now,
//                                now
//                        );
//
//        // 2. Check citizen preference
//        return preferenceRepository.findByCitizenId(citizenId)
//                .filter(CitizenAreaPreference::getIsOptedIn)
//                .map(pref -> {
//
//                    List<Announcement> areaAnnouncements =
//                            announcementRepository
//                                    .findByScopeAndArea_IdAndIsActiveTrueAndStartTimeLessThanEqualAndEndTimeGreaterThanEqualOrderByStartTimeDesc(
//                                            "AREA",
//                                            pref.getArea().getId(),
//                                            now,
//                                            now
//                                    );
//
//                    // City-wide first, then area-wise
//                    cityAnnouncements.addAll(areaAnnouncements);
//                    return cityAnnouncements;
//                })
//                .orElse(cityAnnouncements);
//    }
public List<AnnouncementResponseDto> getAnnouncementsForCitizen() {
    UserContext userContext = UserContext.get();
    if (userContext == null || userContext.getUserId() == null) {
        throw new IllegalStateException("User authentication required. Please provide a valid authentication token.");
    }
    
    String citizenId = userContext.getUserId();


    LocalDateTime now = LocalDateTime.now();

    List<Announcement> result = new ArrayList<>();

    // 1. Always fetch city-wide announcements
    List<Announcement> cityAnnouncements =
            announcementRepository
                    .findByScopeAndIsActiveTrueAndStartTimeLessThanEqualAndEndTimeGreaterThanEqualOrderByStartTimeDesc(
                            "CITY",
                            now,
                            now
                    );

    result.addAll(cityAnnouncements);

    // 2. Add area-wise announcements only if opted in
    preferenceRepository.findByCitizenId(citizenId)
            .filter(CitizenAreaPreference::getIsOptedIn)
            .ifPresent(pref -> {

                List<Announcement> areaAnnouncements =
                        announcementRepository
                                .findByScopeAndArea_IdAndIsActiveTrueAndStartTimeLessThanEqualAndEndTimeGreaterThanEqualOrderByStartTimeDesc(
                                        "AREA",
                                        pref.getArea().getId(),
                                        now,
                                        now
                                );

                result.addAll(areaAnnouncements);
            });


    return result.stream()
            .map(this::mapToDto)
            .toList();
}

    private AnnouncementResponseDto mapToDto(Announcement announcement) {

        AnnouncementResponseDto dto = new AnnouncementResponseDto();
        dto.setId(announcement.getId());
        dto.setMessage(announcement.getMessage());
        dto.setScope(announcement.getScope());
        dto.setStartTime(announcement.getStartTime());
        dto.setEndTime(announcement.getEndTime());
        dto.setCreatedAt(announcement.getCreatedAt());

        if (announcement.getArea() != null) {
            dto.setAreaName(announcement.getArea().getName());
        }

        dto.setState(getAnnouncementState(announcement));

        return dto;
    }





}
