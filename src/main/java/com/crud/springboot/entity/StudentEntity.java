package com.crud.springboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "student")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "student_name", length = 100, nullable = false)
	private String studentName;

	@Column(name = "student_age", nullable = false)
	private Long studentAge;

	@Column(name = "student_rollno", nullable = false, unique = true)
	private String studentRollno;

	@Column(name = "student_class", nullable = false)
	private String studentclass;

}
