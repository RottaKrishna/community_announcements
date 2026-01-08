package com.smartcity.community_announcement_service.repository;



import com.smartcity.community_announcement_service.entity.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    List<Announcement> findByCreatedByOrderByCreatedAtDesc(String createdBy);
    //city wide active announcements
    List<Announcement> findByScopeAndIsActiveTrueAndStartTimeLessThanEqualAndEndTimeGreaterThanEqualOrderByStartTimeDesc(
            String scope,
            LocalDateTime now1,
            LocalDateTime now2
    );

    // Area-wise active announcements
    List<Announcement> findByScopeAndArea_IdAndIsActiveTrueAndStartTimeLessThanEqualAndEndTimeGreaterThanEqualOrderByStartTimeDesc(
            String scope,
            Long areaId,
            LocalDateTime now1,
            LocalDateTime now2
    );

}

