package ca.sheridancollege.shahbha.lec61_RESTfulWithSecurity.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import ca.sheridancollege.shahbha.lec61_RESTfulWithSecurity.beans.Student;
import ca.sheridancollege.shahbha.lec61_RESTfulWithSecurity.repositories.StudentRepository;

@Controller
public class StudentController {
	private StudentRepository studentRepository;
	@GetMapping
	public List<Student> getStudentCollection() {
	    return studentRepository.findAll();
	}

	// GET one student
	@GetMapping("/{id}")
	public Student getIndividualStudent(@PathVariable Long id) {
	    return studentRepository.findById(id).get();
	}

	// POST to collection (create)
	@PostMapping(consumes = "application/json")
	public String postStudent(@RequestBody Student student) {
	    return "http://localhost:50000/api/v1/students/" + studentRepository.save(student).getId();
	}

	// Optionally, POST to individual (less common, but can be done)
	@PostMapping("/{id}")
	public String postStudentToIndividual(@PathVariable Long id, @RequestBody Student student) {
	    student.setId(id);
	    return "http://localhost:50000/api/v1/students/" + studentRepository.save(student).getId();
	}

	// PUT whole collection
	@PutMapping(consumes = "application/json")
	public String putStudentCollection(@RequestBody List<Student> studentList) {
	    studentRepository.deleteAll();
	    studentRepository.saveAll(studentList);
	    return "Total Records Replaced: " + studentRepository.count();
	}

	// PATCH whole collection
	@PatchMapping(consumes = "application/json")
	public String patchStudentCollection(@RequestBody List<Student> studentList) {
	    int updateCount = 0;
	    int insertCount = 0;
	    for (Student student : studentList) {
	        if (studentRepository.findById(student.getId()).isPresent()) {
	            updateCount++;
	        } else {
	            student.setId(null);
	            insertCount++;
	        }
	        studentRepository.save(student);
	    }
	    return "Total Records Updated: " + updateCount + " and Total Records Inserted: " + insertCount;
	}

	// PUT individual
	@PutMapping("/{id}")
	public String putIndividual(@RequestBody Student student, @PathVariable Long id) {
	    return studentRepository.findById(id).map(std -> {
	        studentRepository.deleteById(id);
	        student.setId(null);
	        student.setName(student.getName());
	        return "http://localhost:50000/api/v1/students/" + studentRepository.save(student).getId();
	    }).orElseGet(() -> {
	        student.setId(null);
	        return "http://localhost:50000/api/v1/students/" + studentRepository.save(student).getId();
	    });
	}

	// PATCH individual
	@PatchMapping("/{id}")
	public String patchIndividual(@RequestBody Student student, @PathVariable Long id) {
	    return studentRepository.findById(id).map(std -> {
	        std.setName(student.getName());
	        return "http://localhost:50000/api/v1/students/" + studentRepository.save(std).getId();
	    }).orElseGet(() -> {
	        student.setId(null);
	        return "http://localhost:50000/api/v1/students/" + studentRepository.save(student).getId();
	    });
	}

	// DELETE individual
	@DeleteMapping("/{id}")
	public String deleteIndividual(@PathVariable Long id) {
	    studentRepository.deleteById(id);
	    return "Deleted id: " + id;
	}

	// DELETE whole collection
	@DeleteMapping
	public String deleteStudentCollection() {
	    studentRepository.deleteAll();
	    return "Deleted Collection";
	}
	
}
