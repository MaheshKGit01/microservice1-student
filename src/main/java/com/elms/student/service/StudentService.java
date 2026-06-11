package com.elms.student.service;

import com.elms.student.dto.StudentRequestDto;
import com.elms.student.dto.StudentResponseDto;
import com.elms.student.entity.Student;
import com.elms.student.exception.StudentNotFoundException;
import com.elms.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final RestClient restClient;

    public StudentService(
    		StudentRepository studentRepository,
    		RestClient restClient) {
        this.studentRepository = studentRepository;
        this.restClient = restClient;
    }

    public StudentResponseDto createStudent(StudentRequestDto dto) {

        Student student = Student.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .age(dto.getAge())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .address(dto.getAddress())
                .createdBy("SYSTEM")
                .updatedBy("SYSTEM")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        //Student saved = studentRepository.save(student);
        
//        try {
//
//            restClient.post()
//            .uri("http://localhost:8083/api/notification/send")
//            .body(student)
//            .retrieve()
//            .body(Void.class);
//		} catch (Exception e) {
//			System.out.println("erodfad");
//			System.out.println(e.getMessage());
//		}
        
        restClient.post()
        .uri("http://localhost:8083/api/notification/send")
        .body(student)
        .retrieve()
        .body(Void.class);

        return mapToResponse(student);
    }

    public StudentResponseDto getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id));

        return mapToResponse(student);
    }

    // ================= READ (ALL) =================
    public List<StudentResponseDto> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ================= UPDATE =================
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id));

        existingStudent.setFirstName(dto.getFirstName());
        existingStudent.setLastName(dto.getLastName());
        existingStudent.setAge(dto.getAge());
        existingStudent.setEmail(dto.getEmail());
        existingStudent.setPhoneNumber(dto.getPhoneNumber());
        existingStudent.setAddress(dto.getAddress());

        existingStudent.setUpdatedAt(LocalDateTime.now());
        existingStudent.setUpdatedBy("SYSTEM");

        Student updated = studentRepository.save(existingStudent);

        return mapToResponse(updated);
    }

    // ================= DELETE =================
    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id));

        studentRepository.delete(student);
    }

    // ================= MAPPER =================
    private StudentResponseDto mapToResponse(Student student) {

        return StudentResponseDto.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .age(student.getAge())
                .email(student.getEmail())
                .phoneNumber(student.getPhoneNumber())
                .address(student.getAddress())
                .createdBy(student.getCreatedBy())
                .createdAt(student.getCreatedAt())
                .build();
    }
}