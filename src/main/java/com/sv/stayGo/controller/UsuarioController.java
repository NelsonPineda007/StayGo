package com.sv.stayGo.controller;

import com.sv.stayGo.model.Usuario;
import com.sv.stayGo.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/auth")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String mostrarLogin(Model model,
                              @RequestParam(value = "error", required = false) String error,
                              @RequestParam(value = "logout", required = false) String logout,
                              @RequestParam(value = "success", required = false) String success) {
        
        model.addAttribute("usuario", new Usuario());
        
        if (error != null) {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
        }
        if (logout != null) {
            model.addAttribute("success", "Sesión cerrada correctamente");
        }
        if (success != null) {
            model.addAttribute("success", "Usuario registrado exitosamente");
        }
        
        return "login";
    }

	    @PostMapping("/register")
	    public String procesarRegistro(@ModelAttribute Usuario usuario, 
	                                  @RequestParam String confirmPassword,
	                                  RedirectAttributes redirectAttributes) {
	        
	        try {
	            // Validaciones
	            if (usuarioRepository.existsByEmail(usuario.getEmail())) {
	                return "redirect:/auth/login?error=email_exists";
	            }
	            
	            if (!usuario.getPassword().equals(confirmPassword)) {
	                return "redirect:/auth/login?error=password_mismatch";
	            }
	            
	            if (usuario.getPassword().length() < 6) {
	                return "redirect:/auth/login?error=password_length";
	            }
	            
	            // Encriptar contraseña
	            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
	            
	            // Guardar usuario
	            usuarioRepository.save(usuario);
	            
	            return "redirect:/auth/login?success=true";
	            
	        } catch (Exception e) {
	            return "redirect:/auth/login?error=general_error";
	        }
	    }
    
}