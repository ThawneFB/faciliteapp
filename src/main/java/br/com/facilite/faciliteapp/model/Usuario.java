package br.com.facilite.faciliteapp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Cria getters, setters, toString, etc. automaticamente
@NoArgsConstructor // Cria um construtor vazio (exigido pelo JPA)
@AllArgsConstructor // Cria um construtor com todos os campos
@Entity // Marca esta classe como uma tabela do banco de dados
@Table(name = "usuarios") // Define o nome da tabela como "usuarios"
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String senha;

    // Futuramente, adicionaremos mais campos aqui, como "cargo"
}