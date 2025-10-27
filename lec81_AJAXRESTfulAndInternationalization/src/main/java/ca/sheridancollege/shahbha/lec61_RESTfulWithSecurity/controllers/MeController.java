package ca.sheridancollege.shahbha.lec61_RESTfulWithSecurity.controllers;



import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class MeController {
  @GetMapping("/me")
  public String me(@AuthenticationPrincipal UserDetails user) {
    return user == null ? "no user" : user.getUsername();
  }
}