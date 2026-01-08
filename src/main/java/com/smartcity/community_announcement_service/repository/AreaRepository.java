package com.smartcity.community_announcement_service.repository;



import com.smartcity.community_announcement_service.entity.Area;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AreaRepository extends JpaRepository<Area, Long> {
}
