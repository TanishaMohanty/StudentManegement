package com.crud.springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.crud.springboot.dto.StudentDto;
import com.crud.springboot.entity.StudentEntity;

@Service
public interface StudentService {

	StudentEntity addStudent(StudentDto dto);

	List<StudentEntity> getStudents();

}
