package org.example.session05.dto;

import lombok.*;
import org.example.session05.entity.StudentStatus;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseLite {
    private Long id;
    private String studentCode;
    private String fullName;
    private StudentStatus status;
}