package br.com.facilite.faciliteapp;

import br.com.facilite.faciliteapp.model.Usuario;
import br.com.facilite.faciliteapp.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class FaciliteappApplication {

    public static void main(String[] args) {
        SpringApplication.run(FaciliteappApplication.class, args);
    }

    /**
     * Este método é um "Bean" que o Spring executa automaticamente assim que a aplicação sobe.
     * Nós o usamos para verificar e criar nosso usuário administrador inicial.
     * @param usuarioRepository O nosso repositório para salvar o usuário.
     * @param passwordEncoder O nosso criptografador de senhas que configuramos no SecurityConfig.
     * @return Uma instância de CommandLineRunner que contém nossa lógica de inicialização.
     */
    @Bean
    public CommandLineRunner commandLineRunner(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Verifica se o usuário admin já existe no banco para não criar duplicado
            if (usuarioRepository.findByEmail("admin@facilite.com").isEmpty()) {
                System.out.println(">>> CRIANDO USUÁRIO ADMIN INICIAL...");

                Usuario admin = new Usuario();
                admin.setNome("Administrador");
                admin.setEmail("admin@facilite.com");
                // CRIPTOGRAFA A SENHA ANTES DE SALVAR! A senha em texto puro é "admin123".
                admin.setSenha(passwordEncoder.encode("admin123"));
                // Futuramente, podemos setar o cargo aqui: admin.setCargo("ADMIN");

                usuarioRepository.save(admin);
                System.out.println(">>> USUÁRIO ADMIN CRIADO COM SUCESSO!");
            } else {
                System.out.println(">>> Usuário admin já existe. Nenhuma ação necessária.");
            }
        };
    }
}