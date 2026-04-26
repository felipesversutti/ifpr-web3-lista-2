package ifpr.web3;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ContadorController {
    
    // Atributo que armazena o valor na memória do servidor
    private int contador = 0;

    @GetMapping("/contador")
    @ResponseBody
    public String contar() {
        contador++; // Incrementa a cada acesso
        return "Número de acessos: " + contador;
    }
}