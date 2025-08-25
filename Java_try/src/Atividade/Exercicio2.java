package Atividade;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1 = 0, num2 = 0;
        boolean entradaInvalida = true;

        while (entradaInvalida) {
            try {
                System.out.print("Digite o primeiro número: ");
                num1 = Integer.parseInt(input.nextLine());

                System.out.print("Digite o segundo número: ");
                num2 = Integer.parseInt(input.nextLine());

                entradaInvalida = false; // Sai do loop se a conversão der certo
            } catch (NumberFormatException e) {
                System.out.println("❌ Um dos valores está inválido. Tente novamente.");
            }
        }

        System.out.println("Soma: " + (num1 + num2));
    }
}