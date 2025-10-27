package ca.sheridancollege.shahbha.lec61_RESTfulWithSecurity.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ca.sheridancollege.shahbha.lec61_RESTfulWithSecurity.beans.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

}
