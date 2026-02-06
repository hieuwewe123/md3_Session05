package org.example.session05.mapper;

import org.example.session05.dto.CourseResponse;
import org.example.session05.entity.Course;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseResponse toCourseResponse(Course course);

    // Nếu cần map list hoặc page thì MapStruct tự xử lý khi dùng .map()
}
