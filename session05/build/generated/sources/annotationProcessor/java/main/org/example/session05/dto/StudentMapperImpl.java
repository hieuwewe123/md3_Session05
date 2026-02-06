package org.example.session05.dto;

import javax.annotation.processing.Generated;
import org.example.session05.entity.Student;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-06T11:32:36+0700",
    comments = "version: 1.6.2, compiler: IncrementalProcessingEnvironment from gradle-language-java-9.3.0.jar, environment: Java 17.0.9 (Oracle Corporation)"
)
@Component
public class StudentMapperImpl implements StudentMapper {

    @Override
    public StudentResponse toStudentResponse(Student student) {
        if ( student == null ) {
            return null;
        }

        StudentResponse.StudentResponseBuilder studentResponse = StudentResponse.builder();

        studentResponse.id( student.getId() );
        studentResponse.studentCode( student.getStudentCode() );
        studentResponse.fullName( student.getFullName() );
        studentResponse.email( student.getEmail() );
        studentResponse.dateOfBirth( student.getDateOfBirth() );
        studentResponse.status( student.getStatus() );
        studentResponse.major( student.getMajor() );
        studentResponse.createdAt( student.getCreatedAt() );

        return studentResponse.build();
    }
}
