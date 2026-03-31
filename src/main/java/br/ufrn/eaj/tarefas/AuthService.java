package br.ufrn.eaj.tarefas;

// valida credenciais de login
public class AuthService {

    private static final String EMAIL_TESTE = "admin@ufrn.br";
    private static final String SENHA_TESTE = "senha123";

    public boolean verificarCredenciais(String email, String senha) {
        if (email == null || senha == null) {
            return false;
        }

        return EMAIL_TESTE.equals(email) && SENHA_TESTE.equals(senha);
    }

    public String getEmailTeste() {
        return EMAIL_TESTE;
    }

    public String getSenhaTeste() {
        return SENHA_TESTE;
    }
}
