package edu.dosw.bootcamp.lab.Bitacora_Tecnica_.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/hello")
    public ResponseEntity<Map<String, String>> hello(Authentication authentication) {
        return ResponseEntity.ok(Map.of(
                "message", "Hola " + authentication.getName() + ", acceso autorizado!"
        ));
    }

    @GetMapping("/admin/dashboard")
    public ResponseEntity<Map<String, String>> adminDashboard(Authentication authentication) {
        return ResponseEntity.ok(Map.of(
                "message", "Panel de administrador",
                "user", authentication.getName()
        ));
    }
}
