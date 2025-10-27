package br.com.facilite.faciliteapp.controller;

import br.com.facilite.faciliteapp.model.Usuario;
import br.com.facilite.faciliteapp.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Controller
public class SimuladorController {

    // Classe interna simples para guardar o código e a descrição do benefício
    private record Beneficio(String codigo, String descricao) {}

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/simulador")
    public String simuladorPage(Model model, Authentication authentication) {

        // 1. Busca o nome do usuário logado (para o header)
        if (authentication != null && authentication.isAuthenticated()) {
            Optional<Usuario> usuarioOptional = usuarioRepository.findByEmail(authentication.getName());
            usuarioOptional.ifPresent(usuario -> model.addAttribute("nomeUsuario", usuario.getNome()));
        }

        // 2. Define a página ativa para o destaque na sidebar
        model.addAttribute("activePage", "simulador");

        // 3. Prepara a lista de bancos para o dropdown
        List<String> todosOsBancos = Arrays.asList(
                "AGIBANK", "ALFA", "BANCO DO BRASIL", "BANRISUL", "BMG", "BNP PARIBAS", "BRADESCO",
                "BRB", "C6", "CAIXA", "DAYCOVAL", "DIGIMAIS", "DIGIO", "EASY CRED", "FACTA",
                "FINANTO", "HAPPY", "IMBURSA", "INBURSA", "ITAU", "MERCANTIL", "NBC", "OLE",
                "PAN", "PARANA", "PARATI", "PICPAY", "PINE", "QI", "SAFRA", "SANTANDER",
                "SOCIEDADE", "PAULISTA", "ZEMA"
        );
        model.addAttribute("bancos", todosOsBancos);

        // 4. Prepara a lista de benefícios para o dropdown
        List<Beneficio> todosOsBeneficios = Arrays.asList(
                new Beneficio("32", "32 - Aposentadoria por Invalidez"),
                new Beneficio("92", "92 - Aposentadoria por Invalidez Acidentária"),
                new Beneficio("87", "87 - BPC/LOAS (Deficiente)"),
                new Beneficio("88", "88 - BPC/LOAS (Idoso)"),
                new Beneficio("04", "04 - Aposentadoria por Invalidez (Trab. Rural)"),
                new Beneficio("41", "41 - Aposentadoria por Idade"),
                new Beneficio("42", "42 - Aposentadoria por Tempo de Contribuição"),
                new Beneficio("07", "07 - Aposentadoria por Idade (Trab. Rural)"),
                new Beneficio("46", "46 - Aposentadoria Especial"),
                new Beneficio("21", "21 - Pensão por Morte Previdenciária"),
                new Beneficio("01", "01 - Pensão por Morte (Trab. Rural)")
        );
        model.addAttribute("beneficios", todosOsBeneficios);

        // 5. Retorna o nome do arquivo HTML que vamos criar
        return "simulador";
    }
}