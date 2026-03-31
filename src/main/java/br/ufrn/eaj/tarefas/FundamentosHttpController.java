package br.ufrn.eaj.tarefas;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.io.PrintWriter;
import java.io.IOException;

@RestController
public class FundamentosHttpController {
    @RequestMapping("/**") // para capturar qualquer rota
    public void manipular(HttpServletRequest req, HttpServletResponse res) throws IOException {

        //cabecalhos (headers) de respostas
        res.setContentType("text/plain");
        res.setCharacterEncoding("UTF-8");

        // reescrevendo o corpo
        PrintWriter writer = res.getWriter();
        writer.println("Testando o Servidor!");
        writer.println("Método usado: " + req.getMethod());
        writer.println("Uri usada: " + req.getRequestURI());

        // fechando a conexão
        writer.flush();
    }
}
