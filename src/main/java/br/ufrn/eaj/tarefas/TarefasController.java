package br.ufrn.eaj.tarefas;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

// recebe requisições da web e orquestra service + view
@RestController
public class TarefasController {

    private final TarefaService tarefaService;

    public TarefasController() {
        this.tarefaService = new TarefaService();
    }

    @RequestMapping("/tarefas")
    public void gerenciarRotas(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String metodo = req.getMethod();

        if ("GET".equalsIgnoreCase(metodo)) {
            processarGet(req, res);
        } else if ("POST".equalsIgnoreCase(metodo)) {
            processarPost(req, res);
        } else {
            res.setStatus(405);
        }
    }

    private void processarGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        // bloqueia insomnia
        String userAgent = req.getHeader("User-Agent");
        if (userAgent != null && userAgent.toLowerCase().contains("insomnia")) {
            res.setStatus(HttpServletResponse.SC_FORBIDDEN);
            res.setContentType("text/plain");
            res.getWriter().println("Acesso negado: Insomnia não é permitido nesta rota.");
            return;
        }

        // negocia content-type (html ou json)
        String accept = req.getHeader("Accept");
        if (accept == null || accept.isEmpty() || accept.contains("text/html")) {
            processarGetHtml(req, res);
        } else if (accept.contains("application/json")) {
            processarGetJson(res);
        } else {
            res.setStatus(HttpServletResponse.SC_NOT_ACCEPTABLE); // 406
            res.setContentType("text/plain");
            res.getWriter().println("Content-Type não suportado.");
        }
    }

    private void processarGetHtml(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        res.setCharacterEncoding("UTF-8");
        PrintWriter writer = res.getWriter();


        String temaSelecionado = "light";
        Cookie[] cookies = req.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("app_tema".equals(cookie.getName())) {
                    temaSelecionado = cookie.getValue();
                    break;
                }
            }
        }

        List<Tarefa> tarefas = tarefaService.listar();
        String html = TarefaHtmlView.desenharTela(tarefas, temaSelecionado, null);
        
        writer.print(html);
        writer.flush();
        writer.close();
    }

    private void processarGetJson(HttpServletResponse res) throws IOException {
        res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");
        PrintWriter writer = res.getWriter();

        List<Tarefa> tarefas = tarefaService.listar();
        writer.print("{\"tarefas\":[");

        for (int i = 0; i < tarefas.size(); i++) {
            Tarefa t = tarefas.get(i);
            writer.print("{\"id\":" + t.getId() + ",\"titulo\":\"" + escapeJson(t.getTitulo()) + "\"}");
            if (i < tarefas.size() - 1) {
                writer.print(",");
            }
        }

        writer.print("],\"total\":" + tarefas.size() + "}");
        writer.flush();
        writer.close();
    }

    private void processarPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String titulo = req.getParameter("titulo");

        try {
            tarefaService.criar(titulo);
            res.setStatus(HttpServletResponse.SC_SEE_OTHER);
            res.setHeader("Location", "/tarefas");

        } catch (IllegalArgumentException ex) {
            String mensagemErro = ex.getMessage();
            String temaSelecionado = "light";
            Cookie[] cookies = req.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if ("app_tema".equals(cookie.getName())) {
                        temaSelecionado = cookie.getValue();
                        break;
                    }
                }
            }

            List<Tarefa> tarefas = tarefaService.listar();
            res.setContentType("text/html");
            res.setCharacterEncoding("UTF-8");
            res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            String html = TarefaHtmlView.desenharTela(tarefas, temaSelecionado, mensagemErro);
            res.getWriter().print(html);
            res.getWriter().flush();
            res.getWriter().close();
        }
    }

    private String escapeJson(String texto) {
        if (texto == null) return "";
        return texto.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r")
                    .replace("\t", "\\t");
    }
}