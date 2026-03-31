package br.ufrn.eaj.tarefas;

import java.util.ArrayList;
import java.util.List;

// acesso aos dados - salva e recupera tarefas
public class TarefaRepository {

    private static final List<Tarefa> bancoEmMemoria = new ArrayList<>();
    private static long contadorId = 1;

    public Tarefa salvar(Tarefa tarefa) {
        Tarefa tarefaComId = new Tarefa(contadorId++, tarefa.getTitulo());
        bancoEmMemoria.add(tarefaComId);
        return tarefaComId;
    }

    public List<Tarefa> buscarTodas() {
        return new ArrayList<>(bancoEmMemoria);
    }

    public int contar() {
        return bancoEmMemoria.size();
    }
}
