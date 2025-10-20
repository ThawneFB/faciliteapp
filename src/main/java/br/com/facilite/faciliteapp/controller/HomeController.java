package br.com.facilite.faciliteapp.controller;

import br.com.facilite.faciliteapp.model.Usuario;
import br.com.facilite.faciliteapp.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Optional;

@Controller
public class HomeController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/home")
    public String home(Model model, Authentication authentication) {
        // Busca o nome do usuário logado para exibir no header
        if (authentication != null && authentication.isAuthenticated()) {
            Optional<Usuario> usuarioOptional = usuarioRepository.findByEmail(authentication.getName());
            usuarioOptional.ifPresent(usuario -> model.addAttribute("nomeUsuario", usuario.getNome()));
        }

        // Define a página ativa para o destaque na sidebar
        model.addAttribute("activePage", "inicio");

        return "home";
    }
}