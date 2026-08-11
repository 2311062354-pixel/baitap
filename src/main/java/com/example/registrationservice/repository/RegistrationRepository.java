package com.example.registrationservice.repository;

import com.example.registrationservice.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository
        extends JpaRepository<Registration, Long> {

    boolean existsByCourseIdAndStudentEmail(
            Long courseId,
            String studentEmail
    );
}