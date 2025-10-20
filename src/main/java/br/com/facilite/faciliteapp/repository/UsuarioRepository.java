package br.com.facilite.faciliteapp.repository;

import br.com.facilite.faciliteapp.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Este método mágico permite buscar um usuário pelo email.
    // O Spring Data JPA cria a consulta SQL sozinho, apenas lendo o nome do método.
    Optional<Usuario> findByEmail(String email);

}