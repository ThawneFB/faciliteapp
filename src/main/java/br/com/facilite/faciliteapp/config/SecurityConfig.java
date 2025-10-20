package br.com.facilite.faciliteapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Cria um "Bean" (objeto gerenciado pelo Spring) que sabe como criptografar senhas.
     * Usamos o BCrypt, que é o padrão ouro em segurança de senhas.
     * @return Um objeto PasswordEncoder que o Spring Security usará globalmente.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Configura toda a cadeia de filtros de segurança da nossa aplicação web.
     * @param http o objeto HttpSecurity para configurar a segurança.
     * @return a cadeia de filtros de segurança construída.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // a. Autorização de Requisições
                .authorizeHttpRequests(authorize -> authorize
                        // Permite que qualquer um acesse os arquivos nas pastas /css, /js, /images e a própria página de login.
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/login").permitAll()
                        // Para qualquer outra requisição na aplicação, o usuário DEVE estar autenticado.
                        .anyRequest().authenticated()
                )
                // b. Configuração do Formulário de Login
                .formLogin(form -> form
                        // Diz ao Spring qual é a URL da nossa página de login (que ainda vamos criar).
                        .loginPage("/login")
                        // Após o login com sucesso, para onde o usuário será redirecionado.
                        .defaultSuccessUrl("/home", true)
                        // Permite que todos acessem a página de login e o processo de autenticação.
                        .permitAll()
                )
                // c. Configuração do Logout
                .logout(logout -> logout
                        // URL para acionar o logout.
                        .logoutUrl("/logout")
                        // Para onde o usuário vai após fazer logout.
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );
        return http.build();
    }
}