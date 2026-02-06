package org.example.session05.mapper;

import javax.annotation.processing.Generated;
import org.example.session05.dto.CourseResponse;
import org.example.session05.entity.Course;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-06T11:32:35+0700",
    comments = "version: 1.6.2, compiler: IncrementalProcessingEnvironment from gradle-language-java-9.3.0.jar, environment: Java 17.0.9 (Oracle Corporation)"
)
@Component
public class CourseMapperImpl implements CourseMapper {

    @Override
    public CourseResponse toCourseResponse(Course course) {
        if ( course == null ) {
            return null;
        }

        CourseResponse.CourseResponseBuilder courseResponse = CourseResponse.builder();

        courseResponse.id( course.getId() );
        courseResponse.title( course.getTitle() );
        courseResponse.description( course.getDescription() );
        courseResponse.price( course.getPrice() );
        courseResponse.createdAt( course.getCreatedAt() );

        return courseResponse.build();
    }
}
