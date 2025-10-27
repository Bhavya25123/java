package ca.sheridancollege.shahbha.lec61_RESTfulWithSecurity.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import ca.sheridancollege.shahbha.lec61_RESTfulWithSecurity.beans.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {}