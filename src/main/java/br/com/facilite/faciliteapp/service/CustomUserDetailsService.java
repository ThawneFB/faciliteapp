package br.com.facilite.faciliteapp.service;

import br.com.facilite.faciliteapp.model.Usuario;
import br.com.facilite.faciliteapp.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Este é o método que o Spring Security chama durante a autenticação.
     * Ele recebe o "username" (que no nosso caso é o email) e deve retornar os detalhes do usuário.
     */
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Usa nosso repositório para buscar o usuário no banco pelo email
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com o email: " + email));

        // Converte nosso objeto 'Usuario' para um objeto 'User' que o Spring Security entende.
        // Passamos o email, a senha (já criptografada do banco) e uma lista de "autoridades" (cargos/roles).
        // Por enquanto, a lista de autoridades está vazia.
        return new User(usuario.getEmail(), usuario.getSenha(), new ArrayList<>());
    }
}