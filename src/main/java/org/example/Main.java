package org.example;

import org.example.domain.ListaDeTarefas;
import org.example.repository.TarefaRepository;

import java.io.IOException;


public class Main {
    public static void main(String[] args) {
        TarefaRepository db = new TarefaRepository();

        if(args.length >= 1){
            try {
                ListaDeTarefas lista = db.carregar();
                switch (args[0]) {
                    case "add" -> {

                        if(args.length != 2 || args[1].isEmpty()) {
                            System.out.println("Argumento inválido.");
                            return;
                        }

                        lista.adicionarTarefa(args[1]);
                        db.salvar(lista);
                        System.out.println("Tarefa adicionada com sucesso.");
                    }
                    case "update" -> {

                        if(args.length != 3) {
                            System.out.println("Argumento inválido.");
                            return;
                        }

                        long id;

                        try {
                            id = Long.parseLong(args[1].trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Formato inválido");
                            return;
                        }

                        boolean updateCompleted = lista.alterarTarefa(id, args[2]);

                        if (updateCompleted) {
                            db.salvar(lista);
                            System.out.println("Tarefa atualizada com sucesso");
                        } else {
                            System.out.println("ID inválido");
                        }
                    }
                    case "delete" -> {

                        if(args.length != 2) {
                            System.out.println("Argumento inválido.");
                            return;
                        }

                        long id;

                        try {
                            id = Long.parseLong(args[1].trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Formato inválido");
                            return;
                        }

                        boolean deleteCompleted = lista.apagarTarefa(id);

                        if (deleteCompleted) {
                            db.salvar(lista);
                            System.out.println("Tarefa excluída com sucesso");
                        } else {
                            System.out.println("ID inválido");
                        }
                    }
                    case "mark-in-progress" -> {

                        if(args.length != 2) {
                            System.out.println("Argumento inválido.");
                            return;
                        }

                        long id;

                        try {
                            id = Long.parseLong(args[1].trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Formato inválido");
                            return;
                        }

                        boolean progCompleted = lista.emProgresso(id);

                        if (progCompleted) {
                            db.salvar(lista);
                            System.out.println("Tarefa marcada como 'em progresso' com sucesso!");
                        } else {
                            System.out.println("ID inválido");
                        }
                    }
                    case "mark-done" -> {

                        if(args.length != 2) {
                            System.out.println("Argumento inválido.");
                            return;
                        }

                        long id;

                        try {
                            id = Long.parseLong(args[1].trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Formato inválido");
                            return;
                        }

                        boolean doneCompleted = lista.marcarTarefa(id);

                        if (doneCompleted) {
                            db.salvar(lista);
                            System.out.println("Tarefa marcada como 'finalizada' com sucesso!");
                        } else {
                            System.out.println("ID inválido");
                        }
                    }
                    case "list" -> {

                        if(args.length > 2) {
                            System.out.println("Argumento inválido.");
                            return;
                        }

                        if (args.length == 1) {
                            lista.mostrarListaCompleta();
                            return;
                        }

                        switch (args[1]) {
                            case "done" -> lista.mostrarListaDone();
                            case "todo" -> lista.mostrarListaToDo();
                            case "in-progress" -> lista.mostrarListaProgress();
                            default -> System.out.println("Valor inválido");
                        }
                    }
                    default -> System.out.println("Valor inválido");
                }
            } catch (IOException e) {
                System.out.println("Não foi possível salvar ou carregar os dados.");
            }
        } else {
            System.out.println("Argumento posicional inexistente, tente novamente");
        }
    }
}


