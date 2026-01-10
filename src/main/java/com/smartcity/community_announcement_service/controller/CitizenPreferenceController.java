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
            @RequestParam Long areaId,
            @RequestParam boolean optIn
    ) {
        System.out.println(">>> Controller HIT: areaId=" + areaId + ", optIn=" + optIn);
        return preferenceService.saveOrUpdatePreference(
                areaId,
                optIn
        );
    }
}

