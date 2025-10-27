package ca.sheridancollege.shahbha.lec61_RESTfulWithSecurity.auth;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationResponse {
    private String token;
}
