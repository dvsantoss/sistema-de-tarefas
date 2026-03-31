package br.ufrn.eaj.tarefas;

import java.util.List;

// lógica de negócios - valida e cria tarefas
public class TarefaService {

    private TarefaRepository repository;

    public TarefaService() {
        this.repository = new TarefaRepository();
    }

    public Tarefa criar(String titulo) throws IllegalArgumentException {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título inválido ou vazio!");
        }
        Tarefa novaTarefa = new Tarefa(titulo);
        return repository.salvar(novaTarefa);
    }

    public List<Tarefa> listar() {
        return repository.buscarTodas();
    }

    public int contar() {
        return repository.contar();
    }
}
