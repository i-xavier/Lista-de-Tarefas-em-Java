package presentation;

import domain.ListaDeTarefas;

import java.util.Scanner;

public class Menu {

    public void mostrarMenu(ListaDeTarefas lista){

        System.out.println("Lista de tarefas:");
        lista.mostrarLista();
        System.out.println();
        System.out.println("O que deseja fazer?");
        System.out.println("0 - Sair");
        System.out.println("1 - Adicionar tarefa na lista");
        System.out.println("2 - Apagar tarefa da lista");
        System.out.println("3 - Marcar/Desmarcar Tarefa");
        System.out.println("4 - Alterar a tarefa");
    }

    public void receberInput (int input, ListaDeTarefas lista, Scanner scan){

        switch(input){
            case 1: {
                this.adicionarTarefa(lista, scan);
            }; break;
            case 2: {

                this.apagarTarefa(lista, scan);
            } break;
            case 3:{
                this.marcarTarefa(lista, scan);
            } break;
            case 4:{
               this.alterarTarefa(lista, scan);
            } break;
            case 0: {
                return;
            }
            default:
                System.out.println("Valor inválido! Tente outra vez.");
        }
    }

    public void limparTerminal(){
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public void adicionarTarefa(ListaDeTarefas lista, Scanner scan){
        System.out.println("Digite qual é a tarefa: ");
        String tarefa = scan.nextLine();
        lista.adicionarTarefa(tarefa);
    }

    public void marcarTarefa(ListaDeTarefas lista, Scanner scan){
        System.out.println("Digite o id da tarefa: ");
        Long tarefa = Long.parseLong(scan.nextLine());

        if(lista.buscarTarefa(tarefa) == null){
            System.out.println("ID inválido/não encontrado.");
            return;
        }

        lista.marcarTarefa(tarefa);
    }

    public void apagarTarefa(ListaDeTarefas lista, Scanner scan){
        System.out.println("Digite o id da tarefa: ");
        Long tarefa = Long.parseLong(scan.nextLine());

        if(lista.buscarTarefa(tarefa) == null){
            System.out.println("ID inválido/não encontrado.");
            return;
        }

        System.out.println("Tem certeza disso? (1 = sim 0 = não)");
        int confirmar = Integer.parseInt(scan.nextLine());

        if(confirmar == 1){
            lista.apagarTarefa(tarefa);
        }
    }

    public void alterarTarefa(ListaDeTarefas lista, Scanner scan){
        System.out.println("Digite o id da tarefa: ");
        Long tarefa = Long.parseLong(scan.nextLine());

        if(lista.buscarTarefa(tarefa) == null){
            System.out.println("ID inválido/não encontrado.");
            return;
        }

        System.out.println("Digite a alteração a ser feita: ");
        String tarefaAlterada = scan.nextLine();
        lista.alterarTarefa(tarefa, tarefaAlterada);
    }
}
