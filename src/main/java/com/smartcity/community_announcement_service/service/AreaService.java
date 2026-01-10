package com.smartcity.community_announcement_service.service;

import com.smartcity.community_announcement_service.entity.Area;
import com.smartcity.community_announcement_service.repository.AreaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AreaService {

    private final AreaRepository areaRepository;

    public AreaService(AreaRepository areaRepository) {
        this.areaRepository = areaRepository;
    }

    public List<Area> getAllAreas() {
        return areaRepository.findAll();
    }
}
