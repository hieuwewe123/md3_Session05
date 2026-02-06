package org.example.session05.dto;


import org.example.session05.dto.StudentResponse;
import org.example.session05.entity.Student;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    StudentResponse toStudentResponse(Student student);
}
