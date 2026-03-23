package util;

import java.util.Scanner;

public class Menu {

    private Scanner scanner;

    public Menu() {
        scanner = new Scanner(System.in);
    }

    public int mostrarMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1 - Criar Bale");
        System.out.println("2 - Exibir Bale");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");

        return scanner.nextInt();
    }

    public String lerTexto(String msg) {
        System.out.print(msg);
        scanner.nextLine(); // limpar buffer
        return scanner.nextLine();
    }

    public int lerInteiro(String msg) {
        System.out.print(msg);
        return scanner.nextInt();
    }
}