package com.smartcity.community_announcement_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication()
public class CommunityAnnouncementServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(CommunityAnnouncementServiceApplication.class, args);
		System.out.println("CommunityAnnouncementServiceApplication started");
	}

}
