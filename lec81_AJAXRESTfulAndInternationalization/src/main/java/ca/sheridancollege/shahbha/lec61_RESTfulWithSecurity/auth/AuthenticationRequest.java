package ca.sheridancollege.shahbha.lec61_RESTfulWithSecurity.auth;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationRequest {
    private String email;
    private String password;
}