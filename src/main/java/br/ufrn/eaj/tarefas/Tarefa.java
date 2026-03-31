package br.ufrn.eaj.tarefas;

public class Tarefa {
    private Long id;
    private String titulo;

    public Tarefa(Long id, String titulo){
        this.id = id;
        this.titulo = titulo;
    }

    public Tarefa(String titulo) {
        this.titulo = titulo;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }
}
