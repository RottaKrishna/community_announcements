package com.smartcity.community_announcement_service.service;



import com.smartcity.community_announcement_service.entity.Area;
import com.smartcity.community_announcement_service.entity.CitizenAreaPreference;
import com.smartcity.community_announcement_service.repository.AreaRepository;
import com.smartcity.community_announcement_service.repository.CitizenAreaPreferenceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CitizenPreferenceService {

    private final CitizenAreaPreferenceRepository preferenceRepository;
    private final AreaRepository areaRepository;

    public CitizenPreferenceService(CitizenAreaPreferenceRepository preferenceRepository,
                                    AreaRepository areaRepository) {
        this.preferenceRepository = preferenceRepository;
        this.areaRepository = areaRepository;
    }

    public CitizenAreaPreference saveOrUpdatePreference(
            String citizenId,
            Long areaId,
            boolean optIn
    ) {
        CitizenAreaPreference preference =
                preferenceRepository.findByCitizenId(citizenId)
                        .orElse(new CitizenAreaPreference());

        preference.setCitizenId(citizenId);
        preference.setIsOptedIn(optIn);
        preference.setUpdatedAt(LocalDateTime.now());

        if (optIn) {
            Area area = areaRepository.findById(areaId)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid area"));
            preference.setArea(area);
        }

        return preferenceRepository.save(preference);
    }
}

