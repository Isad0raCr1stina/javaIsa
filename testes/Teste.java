package testes;

import model.Bale;
import util.Menu;

public class Teste {

    public static void main(String[] args) {

        Menu menu = new Menu();
        Bale bale = null;

        int opcao;

        do {
            opcao = menu.mostrarMenu();

            switch (opcao) {
                case 1:
                    String nome = menu.lerTexto("Nome do Bale: ");
                    int idade = menu.lerInteiro("Idade: ");
                    String posicao = menu.lerTexto("Tipo de Bale: ");

                    bale = new Bale(nome, idade, posicao);
                    System.out.println("Bale criado com sucesso!");
                    break;

                case 2:
                    if (bale != null) {
                        System.out.println(bale);
                    } else {
                        System.out.println("Nenhum Bale cadastrado.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }
}