package edu.dosw.bootcamp.lab.Bitacora_Tecnica_.service;

import edu.dosw.bootcamp.lab.Bitacora_Tecnica_.model.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService implements UserDetailsService {

    private final Map<String, User> users = new HashMap<>();
    private final PasswordEncoder passwordEncoder;

    public UserService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        // Usuario admin por defecto
        users.put("admin", new User("admin", passwordEncoder.encode("admin123"), "ADMIN"));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = users.get(username);
        if (user == null) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }
        return user;
    }

    public User register(String username, String password) {
        if (users.containsKey(username)) {
            throw new IllegalArgumentException("El usuario ya existe: " + username);
        }
        User user = new User(username, passwordEncoder.encode(password), "USER");
        users.put(username, user);
        return user;
    }
}
