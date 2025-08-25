package Atividade;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcao = -1;
        boolean continuar = true;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Sair");

            try {
                System.out.print("Escolha: ");
                opcao = Integer.parseInt(input.nextLine());

                switch (opcao) {
                    case 1 -> System.out.println("Cadastrando...");
                    case 2 -> System.out.println("Listando...");
                    case 0 -> {
                        System.out.println("Encerrando...");
                        continuar = false;
                    }
                    default -> System.out.println("❌ Opção inválida!");
                }

            } catch (Exception erro) { // Exceção genérica
                System.out.println("❌ Ocorreu um erro. Tente novamente.");
            }

        } while (continuar);
    }
}