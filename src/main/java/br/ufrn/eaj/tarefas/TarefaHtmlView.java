package br.ufrn.eaj.tarefas;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

// renderiza html com css da aplicação
public class TarefaHtmlView {

    public static String desenharTela(List<Tarefa> tarefas, String tema, String erro) {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n");
        html.append("<html lang='pt-BR'>\n");
        html.append("<head>\n");
        html.append("    <meta charset='UTF-8'>\n");
        html.append("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>\n");
        html.append("    <title>Sistema de Gestão de Tarefas</title>\n");
        html.append(gerarCss(tema));
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class='container'>\n");
        html.append("        <header>\n");
        html.append("            <h1>📋 Tarefas</h1>\n");
        html.append("            <div class='btn-grupo'>\n");
        html.append("                <a href='/preferencias/tema' class='btn btn-theme'>🌙 Alternar Tema</a>\n");
        html.append("                <a href='/dashboard' class='btn btn-dashboard'>📊 Dashboard</a>\n");
        html.append("                <a href='/logout' class='btn btn-logout'>🚪 Sair</a>\n");
        html.append("            </div>\n");
        html.append("        </header>\n");
        html.append("\n");
        
        if (erro != null && !erro.isEmpty()) {
            html.append("        <div class='card error-card'>\n");
            html.append("            <h2>❌ Erro</h2>\n");
            html.append("            <p class='error-message'>").append(escapeHtml(erro)).append("</p>\n");
            html.append("        </div>\n");
            html.append("\n");
        }

        html.append("        <div class='card'>\n");
        html.append("            <h2>Adicionar Nova Tarefa</h2>\n");
        html.append("            <form method='POST' action='/tarefas'>\n");
        html.append("                <div class='form-group'>\n");
        html.append("                    <input type='text' name='titulo' placeholder='Insira o título da tarefa...' required>\n");
        html.append("                    <button type='submit'>Salvar</button>\n");
        html.append("                </div>\n");
        html.append("            </form>\n");
        html.append("        </div>\n");
        html.append("\n");
        html.append("        <div class='card'>\n");
        html.append("            <h2>Tarefas Registradas</h2>\n");

        if (tarefas == null || tarefas.isEmpty()) {
            html.append("            <div class='empty-state'>\n");
            html.append("                <p>Nenhuma tarefa ainda. Comece adicionando uma! 🚀</p>\n");
            html.append("            </div>\n");
        } else {
            html.append("            <ul class='task-list'>\n");
            for (Tarefa tarefa : tarefas) {
                html.append("                <li class='task-item'>\n");
                html.append("                    <span class='task-id'>#").append(tarefa.getId()).append("</span>\n");
                html.append("                    <p class='task-title'>").append(escapeHtml(tarefa.getTitulo())).append("</p>\n");
                html.append("                </li>\n");
            }
            html.append("            </ul>\n");
        }

        html.append("        </div>\n");
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>\n");

        return html.toString();
    }

    private static String gerarCss(String tema) {
        StringBuilder css = new StringBuilder();
        css.append("    <style>\n");
        css.append("        * {\n");
        css.append("            margin: 0;\n");
        css.append("            padding: 0;\n");
        css.append("            box-sizing: border-box;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        body {\n");

        if ("dark".equals(tema)) {
            css.append("            background: linear-gradient(135deg, #1e1e2e 0%, #2d2d44 100%);\n");
            css.append("            color: #e0e0e0;\n");
        } else {
            css.append("            background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);\n");
            css.append("            color: #333;\n");
        }

        css.append("            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;\n");
        css.append("            min-height: 100vh;\n");
        css.append("            padding: 20px;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .container {\n");
        css.append("            max-width: 600px;\n");
        css.append("            margin: 0 auto;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        header {\n");
        css.append("            display: flex;\n");
        css.append("            justify-content: space-between;\n");
        css.append("            align-items: center;\n");
        css.append("            margin-bottom: 40px;\n");
        css.append("            flex-wrap: wrap;\n");
        css.append("            gap: 15px;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        h1 {\n");
        css.append("            font-size: 2.2rem;\n");
        css.append("            font-weight: 700;\n");
        css.append("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);\n");
        css.append("            -webkit-background-clip: text;\n");
        css.append("            background-clip: text;\n");
        css.append("            -webkit-text-fill-color: transparent;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        h2 {\n");
        css.append("            margin-bottom: 20px;\n");
        css.append("            font-size: 1.3rem;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .btn-grupo {\n");
        css.append("            display: flex;\n");
        css.append("            gap: 10px;\n");
        css.append("            flex-wrap: wrap;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .btn {\n");
        css.append("            padding: 8px 16px;\n");
        css.append("            border: none;\n");
        css.append("            border-radius: 6px;\n");
        css.append("            cursor: pointer;\n");
        css.append("            font-size: 0.9rem;\n");
        css.append("            font-weight: 600;\n");
        css.append("            transition: all 0.3s ease;\n");
        css.append("            text-decoration: none;\n");
        css.append("            display: inline-block;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .btn-theme {\n");
        css.append("            background: #667eea;\n");
        css.append("            color: white;\n");
        css.append("        }\n");
        css.append("        .btn-theme:hover {\n");
        css.append("            transform: translateY(-2px);\n");
        css.append("            box-shadow: 0 6px 20px rgba(102, 126, 234, 0.4);\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .btn-logout {\n");
        css.append("            background: #e74c3c;\n");
        css.append("            color: white;\n");
        css.append("        }\n");
        css.append("        .btn-logout:hover {\n");
        css.append("            transform: translateY(-2px);\n");
        css.append("            box-shadow: 0 6px 20px rgba(231, 76, 60, 0.4);\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .btn-dashboard {\n");
        css.append("            background: #27ae60;\n");
        css.append("            color: white;\n");
        css.append("        }\n");
        css.append("        .btn-dashboard:hover {\n");
        css.append("            transform: translateY(-2px);\n");
        css.append("            box-shadow: 0 6px 20px rgba(39, 174, 96, 0.4);\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .card {\n");

        if ("dark".equals(tema)) {
            css.append("            background: #2d2d44;\n");
            css.append("            border: 1px solid #444;\n");
        } else {
            css.append("            background: rgba(255, 255, 255, 0.95);\n");
            css.append("            border: 1px solid rgba(0, 0, 0, 0.1);\n");
        }

        css.append("            border-radius: 12px;\n");
        css.append("            padding: 30px;\n");
        css.append("            margin-bottom: 30px;\n");
        css.append("            box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);\n");
        css.append("            backdrop-filter: blur(10px);\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .error-card {\n");
        css.append("            background: rgba(231, 76, 60, 0.1);\n");
        css.append("            border-left: 4px solid #e74c3c;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .error-message {\n");
        css.append("            color: #e74c3c;\n");
        css.append("            font-weight: 500;\n");
        css.append("            margin: 0;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .form-group {\n");
        css.append("            display: flex;\n");
        css.append("            gap: 10px;\n");
        css.append("            margin-bottom: 20px;\n");
        css.append("            flex-wrap: wrap;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        input[type='text'] {\n");

        if ("dark".equals(tema)) {
            css.append("            background: #1e1e2e;\n");
            css.append("            color: #e0e0e0;\n");
            css.append("            border: 1px solid #444;\n");
        } else {
            css.append("            background: #f9f9f9;\n");
            css.append("            color: #333;\n");
            css.append("            border: 1px solid #ddd;\n");
        }

        css.append("            flex: 1;\n");
        css.append("            padding: 12px 16px;\n");
        css.append("            border-radius: 8px;\n");
        css.append("            font-size: 1rem;\n");
        css.append("            transition: border-color 0.3s ease;\n");
        css.append("            min-width: 200px;\n");
        css.append("        }\n");
        css.append("        input[type='text']:focus {\n");
        css.append("            outline: none;\n");
        css.append("            border-color: #667eea;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        button[type='submit'] {\n");
        css.append("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);\n");
        css.append("            color: white;\n");
        css.append("            border: none;\n");
        css.append("            padding: 12px 24px;\n");
        css.append("            border-radius: 8px;\n");
        css.append("            cursor: pointer;\n");
        css.append("            font-weight: 600;\n");
        css.append("            transition: all 0.3s ease;\n");
        css.append("            font-size: 1rem;\n");
        css.append("        }\n");
        css.append("        button[type='submit']:hover {\n");
        css.append("            transform: translateY(-2px);\n");
        css.append("            box-shadow: 0 6px 20px rgba(102, 126, 234, 0.4);\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .task-list {\n");
        css.append("            list-style: none;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .task-item {\n");

        if ("dark".equals(tema)) {
            css.append("            background: #1e1e2e;\n");
            css.append("            border-left: 4px solid #667eea;\n");
        } else {
            css.append("            background: #f9f9f9;\n");
            css.append("            border-left: 4px solid #667eea;\n");
        }

        css.append("            padding: 15px;\n");
        css.append("            margin-bottom: 12px;\n");
        css.append("            border-radius: 6px;\n");
        css.append("            display: flex;\n");
        css.append("            justify-content: space-between;\n");
        css.append("            align-items: center;\n");
        css.append("            transition: all 0.3s ease;\n");
        css.append("        }\n");
        css.append("        .task-item:hover {\n");
        css.append("            transform: translateX(5px);\n");
        css.append("            box-shadow: 0 4px 12px rgba(186, 85, 211, 0.2);\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .task-id {\n");
        css.append("            font-size: 0.8rem;\n");
        css.append("            opacity: 0.6;\n");
        css.append("            min-width: 30px;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .task-title {\n");
        css.append("            flex: 1;\n");
        css.append("            padding: 0 15px;\n");
        css.append("            margin: 0;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .empty-state {\n");
        css.append("            text-align: center;\n");
        css.append("            padding: 40px 20px;\n");
        css.append("            opacity: 0.6;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        .empty-state p {\n");
        css.append("            font-size: 1.1rem;\n");
        css.append("            margin: 0;\n");
        css.append("        }\n");
        css.append("\n");
        css.append("        @media (max-width: 600px) {\n");
        css.append("            h1 {\n");
        css.append("                font-size: 1.8rem;\n");
        css.append("            }\n");
        css.append("            .form-group {\n");
        css.append("                flex-direction: column;\n");
        css.append("            }\n");
        css.append("            input[type='text'] {\n");
        css.append("                min-width: 100%;\n");
        css.append("            }\n");
        css.append("            header {\n");
        css.append("                flex-direction: column;\n");
        css.append("            }\n");
        css.append("        }\n");
        css.append("    </style>\n");

        return css.toString();
    }

    private static String escapeHtml(String texto) {
        if (texto == null) return "";
        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
