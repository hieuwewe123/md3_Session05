package org.example.session05.dto;

import lombok.*;
import org.example.session05.entity.StudentStatus;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {
    private Long id;
    private String studentCode;
    private String fullName;
    private String email;
    private LocalDate dateOfBirth;
    private StudentStatus status;
    private String major;
    private LocalDate createdAt;
}