package br.ufrn.eaj.tarefas;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.io.IOException;

@RestController
public class PreferenciasController {

    @RequestMapping("/preferencias/tema")
    public void alternaTema(HttpServletRequest req, HttpServletResponse res) throws IOException {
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

        String novoTema = "light".equals(temaSelecionado) ? "dark" : "light";

        Cookie cookie = new Cookie("app_tema", novoTema);
        cookie.setMaxAge(7 * 24 * 60 * 60);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setSecure(false);

        res.addCookie(cookie);
        res.setStatus(HttpServletResponse.SC_SEE_OTHER);
        res.setHeader("Location", "/tarefas");
    }
}
