package com.crud.springboot.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.springboot.dto.StudentDto;
import com.crud.springboot.entity.StudentEntity;
import com.crud.springboot.repo.StudentRepository;
import com.crud.springboot.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	StudentRepository studentRepository;

	@Override
	public StudentEntity addStudent(StudentDto dto) {

		StudentEntity studentEntity = StudentEntity.builder().studentAge(dto.getAge()).studentclass(dto.getClas())
				.studentName(dto.getName()).studentRollno(dto.getRollno()).build();

		return studentRepository.save(studentEntity);

	}

	@Override
	public List<StudentEntity> getStudents() {
		return studentRepository.findAll();
	}

}
