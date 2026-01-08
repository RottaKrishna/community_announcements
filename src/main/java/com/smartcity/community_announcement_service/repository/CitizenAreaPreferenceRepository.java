package com.smartcity.community_announcement_service.repository;



import com.smartcity.community_announcement_service.entity.CitizenAreaPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CitizenAreaPreferenceRepository extends JpaRepository<CitizenAreaPreference, Long> {

    Optional<CitizenAreaPreference> findByCitizenId(String citizenId);
}

