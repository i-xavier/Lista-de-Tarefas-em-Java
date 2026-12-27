package org.example.domain;

import java.util.LinkedHashMap;
import java.util.Map;

public class ListaDeTarefas {
    LinkedHashMap<Long, Tarefa> listaTarefa;

    public ListaDeTarefas() {
        this.listaTarefa = new LinkedHashMap<>();
    }

    public Long gerarId() {
        Long id;

        if (this.listaTarefa == null || this.listaTarefa.isEmpty()) {
            return 1L;
        }

        id = this.listaTarefa.lastEntry().getKey();
        return ++id;
    }

    public Tarefa buscarTarefa(Long id) {
        return this.listaTarefa.getOrDefault(id, null);
    }

    public void adicionarTarefa(String novaTarefa) {
        this.listaTarefa.put(this.gerarId(), new Tarefa(novaTarefa));
    }

    public boolean apagarTarefa(Long id) {
        return this.listaTarefa.remove(id) != null;
    }

    public boolean alterarTarefa(Long id, String novaTarefa) {
        Tarefa tarefa = this.buscarTarefa(id);

        if (tarefa == null) {
            return false;
        }

        tarefa.setTarefa(novaTarefa);
        return true;
    }

    public boolean emProgresso(Long id) {
        Tarefa mudarTarefa = this.buscarTarefa(id);

        if (mudarTarefa == null) {
            return false;
        }

        mudarTarefa.setStatus(EStatusTarefa.EM_PROGRESSO);
        return true;
    }

    public boolean marcarTarefa(Long id) {
        Tarefa marcarTarefa = this.buscarTarefa(id);

        if (marcarTarefa == null) {
            return false;
        }

        marcarTarefa.setStatus(EStatusTarefa.FINALIZADA);
        return true;
    }

    public void mostrarListaCompleta() {
        if (this.listaTarefa == null || this.listaTarefa.isEmpty()) {
            System.out.println("A lista de tarefas está vazia.");
            return;
        }

        for (Map.Entry<Long, Tarefa> item : this.listaTarefa.entrySet()) {
            System.out.println(item.getKey() + " - " + item.getValue().getTarefa());
        }

    }

    public void mostrarListaToDo() {

        boolean vazia = listaTarefa.values().stream()
                .noneMatch(t -> t.getStatus() == EStatusTarefa.NAO_FINALIZADA);

        if (vazia) {
            System.out.println("A lista de tarefas está vazia.");
            return;
        }

        for (Map.Entry<Long, Tarefa> item : this.listaTarefa.entrySet()) {
            if (item.getValue().getStatus() == EStatusTarefa.NAO_FINALIZADA) {
                System.out.println("[] " + item.getKey() + " - " + item.getValue().getTarefa());
            }
        }
    }

    public void mostrarListaDone() {

        boolean vazia = listaTarefa.values().stream()
                .noneMatch(t -> t.getStatus() == EStatusTarefa.FINALIZADA);

        if (vazia) {
            System.out.println("Não existem tarefas marcadas como 'finalizada'.");
            return;
        }

        for (Map.Entry<Long, Tarefa> item : this.listaTarefa.entrySet()) {
            if (item.getValue().getStatus() == EStatusTarefa.FINALIZADA) {
                System.out.println("[x] " + item.getKey() + " - " + item.getValue().getTarefa());
            }
        }
    }

    public void mostrarListaProgress() {

        boolean vazia = listaTarefa.values().stream()
                .noneMatch(t -> t.getStatus() == EStatusTarefa.EM_PROGRESSO);

        if (vazia) {
            System.out.println("Não existem tarefas marcadas como 'em progresso'.");
            return;
        }

        for (Map.Entry<Long, Tarefa> item : this.listaTarefa.entrySet()) {
            if (item.getValue().getStatus() == EStatusTarefa.EM_PROGRESSO) {
                System.out.println("[] " + item.getKey() + " - " + item.getValue().getTarefa());
            }
        }
    }

    public void setListaTarefa(LinkedHashMap<Long, Tarefa> listaTarefa) {
        this.listaTarefa = listaTarefa;
    }

    public LinkedHashMap<Long, Tarefa> getListaTarefa() {
        return listaTarefa;
    }

    public String toString() {
        if (this.listaTarefa.isEmpty()) {
            return "Lista está vazia";
        } else {
            return "Último item: " + this.listaTarefa.lastEntry().getKey() + " " + this.listaTarefa.lastEntry().getValue();
        }
    }

}
