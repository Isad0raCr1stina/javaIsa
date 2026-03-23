package testes;

import util.Menu;

public class TesteAcessoMenu {

    public static void main(String[] args) {

        Menu menu = new Menu();

        int opcao = menu.mostrarMenu();

        System.out.println("Você escolheu: " + opcao);
    }
}