package ej.spring.rev.security.model;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomUserDetails implements UserDetails {

    private Long id;
    private String email;
    private String password; 
    private Collection<? extends GrantedAuthority> authorities;
    @Override
    public String getUsername() {
        return email;
    }

}
