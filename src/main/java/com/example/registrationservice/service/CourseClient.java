package com.example.registrationservice.service;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class CourseClient {

    private final RestTemplate restTemplate;

    private static final String COURSE_SERVICE_URL =
            "http://localhost:8080";

    public CourseClient() {
        this.restTemplate = new RestTemplate();
    }

    public void reserveSeat(Long courseId) {

        try {

            String url = COURSE_SERVICE_URL
                    + "/internal/courses/"
                    + courseId
                    + "/reserve-seat";

            restTemplate.patchForObject(
                    url,
                    null,
                    Void.class
            );

        } catch (RestClientException e) {

            throw new RuntimeException(
                    "Khong the ket noi toi course-service: "
                            + e.getMessage()
            );
        }
    }

    public void releaseSeat(Long courseId) {

        try {

            String url = COURSE_SERVICE_URL
                    + "/internal/courses/"
                    + courseId
                    + "/release-seat";

            restTemplate.patchForObject(
                    url,
                    null,
                    Void.class
            );

        } catch (RestClientException e) {

            throw new RuntimeException(
                    "Khong the ket noi toi course-service: "
                            + e.getMessage()
            );
        }
    }
}