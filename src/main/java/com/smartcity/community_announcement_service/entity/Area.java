package com.smartcity.community_announcement_service.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
    @Getter
    @Setter
    @Entity
    @Table(name = "areas")
    public class Area {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String name;



        // getters and setters
    }


