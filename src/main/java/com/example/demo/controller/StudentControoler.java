package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@RestController
public class StudentControoler {

	@Autowired
	StudentRepository repo;

	// =========================================
	// GET ALL STUDENTS
	// localhost:8080/students
	// =========================================
	@GetMapping("/students")
	public List<Student> getallStudents() {

		List<Student> students = repo.findAll();

		return students;
	}

	// =========================================
	// GET STUDENT BY ID
	// localhost:8080/students/1
	// =========================================
	@GetMapping("/students/{id}")
	public Optional<Student> getStudentById(@PathVariable int id) {

		return repo.findById(id);
	}

	// =========================================
	// INSERT STUDENT
	// localhost:8080/students
	// =========================================
	@PostMapping("/students")
	public Student saveStudent(@RequestBody Student student) {

		return repo.save(student);
	}

	// =========================================
	// UPDATE STUDENT
	// localhost:8080/students/1
	// =========================================
	@PutMapping("/students/{id}")
	public Student updateStudent(@PathVariable int id, @RequestBody Student student) {

		Student oldStudent = repo.findById(id).orElse(null);

		if (oldStudent != null) {

			oldStudent.setName(student.getName());
			oldStudent.setPercenatge(student.getPercenatge());
			oldStudent.setBranch(student.getBranch());

			return repo.save(oldStudent);
		}

		return null;
	}

	// =========================================
	// DELETE STUDENT
	// localhost:8080/students/1
	// =========================================
	@DeleteMapping("/students/{id}")
	public String deleteStudent(@PathVariable int id) {

		repo.deleteById(id);

		return "Student Deleted Successfully";
	}
}