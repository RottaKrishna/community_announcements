package com.smartcity.community_announcement_service.controller;



import com.smartcity.community_announcement_service.entity.CitizenAreaPreference;
import com.smartcity.community_announcement_service.service.CitizenPreferenceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/citizens/preferences")
public class CitizenPreferenceController {

    private final CitizenPreferenceService preferenceService;

    public CitizenPreferenceController(CitizenPreferenceService preferenceService) {
        this.preferenceService = preferenceService;
    }


     // Save or update area preference

    @PostMapping("/area")
    public CitizenAreaPreference saveOrUpdateAreaPreference(
            @RequestParam String citizenId,
            @RequestParam Long areaId,
            @RequestParam boolean optIn
    ) {
        return preferenceService.saveOrUpdatePreference(
                citizenId,
                areaId,
                optIn
        );
    }
}

