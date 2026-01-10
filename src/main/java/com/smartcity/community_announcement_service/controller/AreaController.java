package com.smartcity.community_announcement_service.controller;

import com.smartcity.community_announcement_service.entity.Area;
import com.smartcity.community_announcement_service.service.AreaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/areas")
public class AreaController {

    private final AreaService areaService;

    public AreaController(AreaService areaService) {
        this.areaService = areaService;
    }

    // Get all areas
    @GetMapping
    public List<Area> getAllAreas() {
        return areaService.getAllAreas();
    }
}
