package test;

import domain.ListaDeTarefas;
import presentation.Menu;

import java.util.Scanner;

public class ListaDeTarefasTest {
    static void main() {
        ListaDeTarefas lista = new ListaDeTarefas();
        Scanner scan = new Scanner(System.in);
        Menu menu = new Menu();

        int input = -1;

        do {

            menu.mostrarMenu(lista);

            input = Integer.parseInt(scan.nextLine());

            menu.limparTerminal();

            menu.receberInput(input, lista, scan);

        } while (input != 0);

        scan.close();
    }
}
