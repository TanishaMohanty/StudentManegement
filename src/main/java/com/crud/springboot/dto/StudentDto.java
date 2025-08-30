package com.crud.springboot.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1849223549200500372L;
	
	private String name;
	private Long age;
	private String rollno;
	private String clas;

}
