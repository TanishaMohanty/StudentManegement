package com.crud.springboot.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crud.springboot.dto.BaseResponseDto;
import com.crud.springboot.dto.StudentDto;
import com.crud.springboot.entity.StudentEntity;
import com.crud.springboot.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@PostMapping("/create")
	public ResponseEntity<BaseResponseDto> createStudent(@RequestBody StudentDto dto) {
		StudentEntity student = studentService.addStudent(dto);
		return ResponseEntity.status(HttpStatus.OK)
				.body(new BaseResponseDto(HttpStatus.OK.value(), "Sucessfull save", student, null));
	}

	@GetMapping("/getall")
	public ResponseEntity<BaseResponseDto> getStudent() {
		List<StudentEntity> student = studentService.getStudents();
		return ResponseEntity.status(HttpStatus.OK)
				.body(new BaseResponseDto(HttpStatus.OK.value(), "Sucessfully data fetch", student, null));
	}

}
