package br.ufrn.eaj.tarefas;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.io.IOException;
import java.io.PrintWriter;

// controla autenticação e redirecionamentos de sessão
@RestController
public class LoginController {

    private final AuthService authService;

    public LoginController() {
        this.authService = new AuthService();
    }

    @RequestMapping("/login")
    public void login(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String metodo = req.getMethod();

        if ("GET".equalsIgnoreCase(metodo)) {
            processarGetLogin(res);
        } else if ("POST".equalsIgnoreCase(metodo)) {
            processarPostLogin(req, res);
        } else {
            res.setStatus(405);
        }
    }

    private void processarGetLogin(HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        res.setCharacterEncoding("UTF-8");
        PrintWriter writer = res.getWriter();

        writer.println("<!DOCTYPE html>");
        writer.println("<html lang='pt-BR'>");
        writer.println("<head>");
        writer.println("    <meta charset='UTF-8'>");
        writer.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        writer.println("    <title>Login - Sistema de Tarefas</title>");
        writer.println("    <style>");
        writer.println("        * {");
        writer.println("            margin: 0;");
        writer.println("            padding: 0;");
        writer.println("            box-sizing: border-box;");
        writer.println("        }");
        writer.println("");
        writer.println("        body {");
        writer.println("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);");
        writer.println("            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;");
        writer.println("            min-height: 100vh;");
        writer.println("            display: flex;");
        writer.println("            justify-content: center;");
        writer.println("            align-items: center;");
        writer.println("            padding: 20px;");
        writer.println("        }");
        writer.println("");
        writer.println("        .login-container {");
        writer.println("            background: rgba(255, 255, 255, 0.95);");
        writer.println("            border-radius: 16px;");
        writer.println("            padding: 40px;");
        writer.println("            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);");
        writer.println("            width: 100%;");
        writer.println("            max-width: 400px;");
        writer.println("            backdrop-filter: blur(10px);");
        writer.println("        }");
        writer.println("");
        writer.println("        .login-header {");
        writer.println("            text-align: center;");
        writer.println("            margin-bottom: 30px;");
        writer.println("        }");
        writer.println("");
        writer.println("        .login-header h1 {");
        writer.println("            font-size: 2rem;");
        writer.println("            color: #667eea;");
        writer.println("            margin-bottom: 10px;");
        writer.println("        }");
        writer.println("");
        writer.println("        .login-header p {");
        writer.println("            color: #999;");
        writer.println("            font-size: 0.95rem;");
        writer.println("        }");
        writer.println("");
        writer.println("        .form-group {");
        writer.println("            margin-bottom: 20px;");
        writer.println("        }");
        writer.println("");
        writer.println("        label {");
        writer.println("            display: block;");
        writer.println("            margin-bottom: 8px;");
        writer.println("            color: #333;");
        writer.println("            font-weight: 600;");
        writer.println("            font-size: 0.95rem;");
        writer.println("        }");
        writer.println("");
        writer.println("        input[type='email'],");
        writer.println("        input[type='password'] {");
        writer.println("            width: 100%;");
        writer.println("            padding: 12px 16px;");
        writer.println("            border: 1px solid #ddd;");
        writer.println("            border-radius: 8px;");
        writer.println("            font-size: 1rem;");
        writer.println("            transition: all 0.3s ease;");
        writer.println("        }");
        writer.println("");
        writer.println("        input[type='email']:focus,");
        writer.println("        input[type='password']:focus {");
        writer.println("            outline: none;");
        writer.println("            border-color: #667eea;");
        writer.println("            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);");
        writer.println("        }");
        writer.println("");
        writer.println("        button[type='submit'] {");
        writer.println("            width: 100%;");
        writer.println("            padding: 12px;");
        writer.println("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);");
        writer.println("            color: white;");
        writer.println("            border: none;");
        writer.println("            border-radius: 8px;");
        writer.println("            font-size: 1rem;");
        writer.println("            font-weight: 600;");
        writer.println("            cursor: pointer;");
        writer.println("            transition: all 0.3s ease;");
        writer.println("            margin-top: 10px;");
        writer.println("        }");
        writer.println("");
        writer.println("        button[type='submit']:hover {");
        writer.println("            transform: translateY(-2px);");
        writer.println("            box-shadow: 0 6px 20px rgba(102, 126, 234, 0.4);");
        writer.println("        }");
        writer.println("");
        writer.println("        .info-box {");
        writer.println("            background: #f0f4ff;");
        writer.println("            border-left: 4px solid #667eea;");
        writer.println("            padding: 15px;");
        writer.println("            border-radius: 6px;");
        writer.println("            margin-top: 20px;");
        writer.println("            font-size: 0.85rem;");
        writer.println("            color: #666;");
        writer.println("        }");
        writer.println("");
        writer.println("        .info-box strong {");
        writer.println("            color: #667eea;");
        writer.println("            display: block;");
        writer.println("            margin-bottom: 5px;");
        writer.println("        }");
        writer.println("");
        writer.println("        @media (max-width: 500px) {");
        writer.println("            .login-container {");
        writer.println("                padding: 30px 20px;");
        writer.println("            }");
        writer.println("            .login-header h1 {");
        writer.println("                font-size: 1.5rem;");
        writer.println("            }");
        writer.println("        }");
        writer.println("    </style>");
        writer.println("</head>");
        writer.println("<body>");
        writer.println("    <div class='login-container'>");
        writer.println("        <div class='login-header'>");
        writer.println("            <h1>🔐 Login</h1>");
        writer.println("            <p>Sistema de Gestão de Tarefas</p>");
        writer.println("        </div>");
        writer.println("");
        writer.println("        <form method='POST' action='/login'>");
        writer.println("            <div class='form-group'>");
        writer.println("                <label for='email'>Email:</label>");
        writer.println("                <input type='email' id='email' name='email' required>");
        writer.println("            </div>");
        writer.println("");
        writer.println("            <div class='form-group'>");
        writer.println("                <label for='senha'>Senha:</label>");
        writer.println("                <input type='password' id='senha' name='senha' required>");
        writer.println("            </div>");
        writer.println("");
        writer.println("            <button type='submit'>Entrar</button>");
        writer.println("        </form>");
        writer.println("");
        writer.println("        <div class='info-box'>");
        writer.println("            <strong>Credenciais de Teste:</strong>");
        writer.println("            Email: admin@ufrn.br<br>");
        writer.println("            Senha: senha123");
        writer.println("        </div>");
        writer.println("    </div>");
        writer.println("</body>");
        writer.println("</html>");

        writer.flush();
        writer.close();
    }

    private void processarPostLogin(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String email = req.getParameter("email");
        String senha = req.getParameter("senha");

        if (authService.verificarCredenciais(email, senha)) {
            HttpSession session = req.getSession(true);
            req.changeSessionId();
            session.setAttribute("email", email);
            res.setStatus(HttpServletResponse.SC_SEE_OTHER);
            res.setHeader("Location", "/dashboard");
        } else {
            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401
            res.setContentType("text/html");
            res.setCharacterEncoding("UTF-8");
            PrintWriter writer = res.getWriter();

            writer.println("<!DOCTYPE html>");
            writer.println("<html lang='pt-BR'>");
            writer.println("<head>");
            writer.println("    <meta charset='UTF-8'>");
            writer.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            writer.println("    <title>Erro de Login</title>");
            writer.println("    <style>");
            writer.println("        * { margin: 0; padding: 0; box-sizing: border-box; }");
            writer.println("        body {");
            writer.println("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);");
            writer.println("            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;");
            writer.println("            min-height: 100vh;");
            writer.println("            display: flex;");
            writer.println("            justify-content: center;");
            writer.println("            align-items: center;");
            writer.println("            padding: 20px;");
            writer.println("        }");
            writer.println("        .error-container {");
            writer.println("            background: rgba(255, 255, 255, 0.95);");
            writer.println("            border-radius: 16px;");
            writer.println("            padding: 40px;");
            writer.println("            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);");
            writer.println("            width: 100%;");
            writer.println("            max-width: 400px;");
            writer.println("            text-align: center;");
            writer.println("        }");
            writer.println("        h1 { color: #e74c3c; margin-bottom: 20px; }");
            writer.println("        p { color: #666; margin-bottom: 20px; }");
            writer.println("        a {");
            writer.println("            display: inline-block;");
            writer.println("            padding: 12px 24px;");
            writer.println("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);");
            writer.println("            color: white;");
            writer.println("            text-decoration: none;");
            writer.println("            border-radius: 8px;");
            writer.println("            transition: all 0.3s ease;");
            writer.println("        }");
            writer.println("        a:hover { transform: translateY(-2px); box-shadow: 0 6px 20px rgba(102, 126, 234, 0.4); }");
            writer.println("    </style>");
            writer.println("</head>");
            writer.println("<body>");
            writer.println("    <div class='error-container'>");
            writer.println("        <h1>❌ Acesso Negado</h1>");
            writer.println("        <p>Email ou senha incorretos. Tente novamente.</p>");
            writer.println("        <a href='/login'>Voltar ao Login</a>");
            writer.println("    </div>");
            writer.println("</body>");
            writer.println("</html>");

            writer.flush();
            writer.close();
        }
    }

    @RequestMapping("/logout")
    public void logout(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        // Redireciona para o login
        res.setStatus(HttpServletResponse.SC_SEE_OTHER);
        res.setHeader("Location", "/login");
    }

    @RequestMapping("/dashboard")
    public void dashboard(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession(false);

        // Se não tiver sessão, o filtro de autenticação já redireciona
        // Mas vamos adicionar uma verificação extra por segurança
        if (session == null || session.getAttribute("email") == null) {
            res.setStatus(HttpServletResponse.SC_SEE_OTHER);
            res.setHeader("Location", "/login");
            return;
        }

        String email = (String) session.getAttribute("email");

        res.setContentType("text/html");
        res.setCharacterEncoding("UTF-8");
        PrintWriter writer = res.getWriter();

        writer.println("<!DOCTYPE html>");
        writer.println("<html lang='pt-BR'>");
        writer.println("<head>");
        writer.println("    <meta charset='UTF-8'>");
        writer.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        writer.println("    <title>Dashboard</title>");
        writer.println("    <style>");
        writer.println("        * { margin: 0; padding: 0; box-sizing: border-box; }");
        writer.println("        body {");
        writer.println("            background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);");
        writer.println("            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;");
        writer.println("            min-height: 100vh;");
        writer.println("            display: flex;");
        writer.println("            justify-content: center;");
        writer.println("            align-items: center;");
        writer.println("            padding: 20px;");
        writer.println("        }");
        writer.println("        .dashboard-container {");
        writer.println("            background: rgba(255, 255, 255, 0.95);");
        writer.println("            border-radius: 16px;");
        writer.println("            padding: 40px;");
        writer.println("            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.1);");
        writer.println("            max-width: 500px;");
        writer.println("            text-align: center;");
        writer.println("        }");
        writer.println("        h1 { color: #667eea; margin-bottom: 10px; }");
        writer.println("        p { color: #666; margin-bottom: 30px; font-size: 1.1rem; }");
        writer.println("        .welcome-box {");
        writer.println("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);");
        writer.println("            color: white;");
        writer.println("            padding: 30px;");
        writer.println("            border-radius: 12px;");
        writer.println("            margin-bottom: 30px;");
        writer.println("        }");
        writer.println("        .welcome-box h2 { margin-bottom: 10px; }");
        writer.println("        .btn-grupo {");
        writer.println("            display: flex;");
        writer.println("            gap: 10px;");
        writer.println("            justify-content: center;");
        writer.println("            flex-wrap: wrap;");
        writer.println("        }");
        writer.println("        .btn {");
        writer.println("            display: inline-block;");
        writer.println("            padding: 12px 24px;");
        writer.println("            background: #667eea;");
        writer.println("            color: white;");
        writer.println("            text-decoration: none;");
        writer.println("            border-radius: 8px;");
        writer.println("            transition: all 0.3s ease;");
        writer.println("            border: none;");
        writer.println("            cursor: pointer;");
        writer.println("        }");
        writer.println("        .btn:hover { transform: translateY(-2px); box-shadow: 0 6px 20px rgba(102, 126, 234, 0.4); }");
        writer.println("        .btn-logout { background: #e74c3c; }");
        writer.println("        .btn-logout:hover { box-shadow: 0 6px 20px rgba(231, 76, 60, 0.4); }");
        writer.println("    </style>");
        writer.println("</head>");
        writer.println("<body>");
        writer.println("    <div class='dashboard-container'>");
        writer.println("        <h1>📊 Dashboard</h1>");
        writer.println("        <div class='welcome-box'>");
        writer.println("            <h2>Bem-vindo!</h2>");
        writer.println("            <p>Você está logado como:<br><strong>" + escapeHtml(email) + "</strong></p>");
        writer.println("        </div>");
        writer.println("        <p>Acesse suas tarefas e gerencie seu dia com produtividade.</p>");
        writer.println("        <div class='btn-grupo'>");
        writer.println("            <a href='/tarefas' class='btn'>📋 Ver Tarefas</a>");
        writer.println("            <a href='/logout' class='btn btn-logout'>🚪 Sair</a>");
        writer.println("        </div>");
        writer.println("    </div>");
        writer.println("</body>");
        writer.println("</html>");

        writer.flush();
        writer.close();
    }

    private String escapeHtml(String texto) {
        if (texto == null) return "";
        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
