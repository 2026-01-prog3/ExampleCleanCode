package co.edu.uptc.view;

import java.util.Scanner;

public class MenuCli {
    private Scanner keyboard = new Scanner(System.in);

    private int opt = 0;

    private void show() {
        System.out.println("1. actividad 1");
        System.out.println("2. actividad 2");
        System.out.println("3. actividad 3");
        System.out.println("4. actividad 4");
        System.out.println("5. Salida");
    }

    public int start() {
        do {
            show();
            readInt();

        } while (opt < 1 || opt > 5);
        return opt;
    }

    private void readInt() {

        try {
            System.out.println(" Escriba una opcion:");
            String aux = keyboard.nextLine();
            opt = Integer.parseInt(aux);
        } catch (NumberFormatException e) {
            System.err.println("Solo numeros 😁");
        }

    }

}
