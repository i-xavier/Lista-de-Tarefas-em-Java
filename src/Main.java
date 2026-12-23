/*import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;*/
import domain.ListaDeTarefas;
import domain.Tarefa;
import presentation.Menu;

import java.util.Objects;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) /*throws JsonProcessingException*/ {
        /*ListaDeTarefas lista = new ListaDeTarefas();
        Scanner scan = new Scanner(System.in);
        Menu menu = new Menu();

        ObjectMapper conversor = new ObjectMapper();


        int input = -1;

        do {

            menu.mostrarMenu(lista);

            input = Integer.parseInt(scan.nextLine());

            menu.limparTerminal();

            menu.receberInput(input, lista, scan);

        } while (input != 0);

        String json = conversor.writeValueAsString(lista.getListaTarefa());

        System.out.println(json);

        scan.close();*/

        ListaDeTarefas lista = new ListaDeTarefas();
        Menu menu = new Menu();
        Scanner scan = new Scanner(System.in);


            try {
                if(args[0].equals("add")){
                    lista.adicionarTarefa(args[1]);
                    //System.out.println(lista);
                } else if(args[0].equals("update")){
                    lista.alterarTarefa(Long.parseLong(args[1]), args[2]);
                } else if(args[0].equals("delete")){
                    lista.apagarTarefa(Long.parseLong(args[1]));
                } else if(args[0].equals("list")){

                    if(args[1].isBlank()){
                        lista.mostrarListaCompleta();
                    } else if(args[1].equals("done")){
                        lista.mostrarListaDone();
                    } else if(args[1].equals("todo")){
                        lista.mostrarListaToDo();
                    } else if(args[1].equals("in-progress")){
                        lista.mostrarListaProgress();
                    }

                }
            } catch (Exception e) {
                /*System.err.println("Argument" + args[0] + " must be an integer.");
                System.exit(1);*/
            }

            //lista.mostrarListaCompleta();
        }
}
