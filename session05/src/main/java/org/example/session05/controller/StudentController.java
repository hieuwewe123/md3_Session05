package org.example.session05.controller;

import lombok.RequiredArgsConstructor;
import org.example.session05.dto.ApiResponse;
import org.example.session05.dto.PageResponse;
import org.example.session05.dto.StudentResponse;
import org.example.session05.dto.StudentResponseLite;
import org.example.session05.entity.StudentStatus;
import org.example.session05.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<PageResponse<StudentResponse>>> getStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String direction,
            @RequestParam(required = false) StudentStatus status,
            @RequestParam(required = false) String keyword) {

        var result = studentService.getStudents(page, size, sortBy, direction, status, keyword);
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @GetMapping("/students/lite")
    public ResponseEntity<ApiResponse<PageResponse<StudentResponseLite>>> getStudentsLite(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String direction,
            @RequestParam(required = false) StudentStatus status,
            @RequestParam(required = false) String keyword) {

        var result = studentService.getStudentsLite(page, size, sortBy, direction, status, keyword);
        return ResponseEntity.ok(ApiResponse.success(result));
    }
}