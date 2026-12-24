package org.example;

import org.example.domain.ListaDeTarefas;
import org.example.repository.TarefaRepository;
import java.io.IOException;


public class Main {
    public static void main(String[] args) throws IOException {
        TarefaRepository db = new TarefaRepository();
        ListaDeTarefas lista = db.carregar();

        try {
            switch (args[0]) {
                case "add" -> lista.adicionarTarefa(args[1]);
                case "update" -> lista.alterarTarefa(Long.parseLong(args[1]), args[2]);
                case "delete" -> lista.apagarTarefa(Long.parseLong(args[1]));
                case "mark-in-progress" -> lista.emProgresso(Long.parseLong(args[1]));
                case "mark-done" -> lista.marcarTarefa(Long.parseLong(args[1]));
                case "list" -> {
                    switch (args[1]) {
                        case "done" -> lista.mostrarListaDone();
                        case "todo" -> lista.mostrarListaToDo();
                        case "in-progress" -> lista.mostrarListaProgress();
                        default -> lista.mostrarListaCompleta();
                    }
                }
            }
            db.salvar(lista);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
