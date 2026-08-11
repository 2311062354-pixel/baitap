package com.example.registrationservice.service;

import com.example.registrationservice.dto.RegistrationDTO;
import com.example.registrationservice.entity.Registration;
import com.example.registrationservice.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final CourseClient courseClient;

    public RegistrationServiceImpl(
            RegistrationRepository registrationRepository,
            CourseClient courseClient
    ) {
        this.registrationRepository = registrationRepository;
        this.courseClient = courseClient;
    }

    // =====================================================
    // ĐĂNG KÝ MÔN HỌC
    // =====================================================
    @Override
    public RegistrationDTO create(RegistrationDTO dto) {

        // Kiểm tra sinh viên đã đăng ký môn này chưa
        boolean exists =
                registrationRepository
                        .existsByCourseIdAndStudentEmail(
                                dto.getCourseId(),
                                dto.getStudentEmail()
                        );

        if (exists) {
            throw new RuntimeException(
                    "Sinh vien da dang ky mon hoc nay roi"
            );
        }

        // Gọi course-service giữ chỗ
        courseClient.reserveSeat(dto.getCourseId());

        // Tạo đăng ký
        Registration registration = new Registration();

        registration.setCourseId(dto.getCourseId());

        // THÊM STUDENT ID
        registration.setStudentId(dto.getStudentId());

        registration.setStudentName(dto.getStudentName());
        registration.setStudentEmail(dto.getStudentEmail());
        registration.setRegisteredAt(LocalDateTime.now());

        // Trạng thái ban đầu
        registration.setTrangThai("DA_DANG_KY");

        Registration saved =
                registrationRepository.save(registration);

        return toDTO(saved);
    }

    // =====================================================
    // LẤY DANH SÁCH
    // =====================================================
    @Override
    public List<RegistrationDTO> getAll() {

        return registrationRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // =====================================================
    // LẤY THEO ID
    // =====================================================
    @Override
    public RegistrationDTO getById(Long id) {

        Registration registration =
                registrationRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Khong tim thay dang ky co ID: " + id
                                )
                        );

        return toDTO(registration);
    }

    // =====================================================
    // HỦY ĐĂNG KÝ
    // =====================================================
    @Override
    public void delete(Long id) {

        Registration registration =
                registrationRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Khong tim thay dang ky co ID: " + id
                                )
                        );

        // Nếu đã hủy thì không hủy lại
        if ("DA_HUY".equals(registration.getTrangThai())) {

            throw new RuntimeException(
                    "Dang ky nay da duoc huy"
            );
        }

        // Trả lại chỗ cho course-service
        courseClient.releaseSeat(
                registration.getCourseId()
        );

        // KHÔNG XÓA DATABASE
        // Chỉ đổi trạng thái
        registration.setTrangThai("DA_HUY");

        registrationRepository.save(registration);
    }

    // =====================================================
    // ENTITY -> DTO
    // =====================================================
    private RegistrationDTO toDTO(
            Registration registration
    ) {

        RegistrationDTO dto = new RegistrationDTO();

        dto.setId(registration.getId());
        dto.setCourseId(registration.getCourseId());

        // THÊM STUDENT ID
        dto.setStudentId(registration.getStudentId());

        dto.setStudentName(registration.getStudentName());
        dto.setStudentEmail(registration.getStudentEmail());
        dto.setTrangThai(registration.getTrangThai());

        return dto;
    }
}