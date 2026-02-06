package org.example.session05.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.session05.entity.CourseStatus;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponseV2 {

    private Long id;
    private String title;
    private CourseStatus status;

}