package com.mecaps.socialApp.ServiceImpl;

import com.mecaps.socialApp.Entity.User;
import com.mecaps.socialApp.Repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    final private UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
    User user = userRepository.findByUserName(username).orElseThrow(()->new RuntimeException("user not Found"));

String role = user.getRole().startsWith("ROLE_")?user.getRole():"ROLE_"+user.getRole();

        GrantedAuthority userRole = new SimpleGrantedAuthority(role);
        // Convert User Entity to Spring Security Details.
return new org.springframework.security.core.userdetails.User(
        user.getUserName(),
        user.getPassword(),
        Collections.singleton(userRole));
}
}
