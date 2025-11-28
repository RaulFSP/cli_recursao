/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package io.github;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Cli_recursao {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        menu(sc);
       
    }

    static void menu(Scanner sc) {
        System.out.println("Subir Escadas");
        System.out.println("Digite a quantidade de degrais de uma escada para saber as possibilidades de como subir!");
        String entrada = sc.nextLine().trim();
        try {
            int degrais = Integer.parseInt(entrada);
            long resposta = subirEscada(degrais);
            System.out.println("Total Possibilidade: %d".formatted(resposta));
        } catch (NumberFormatException e) {
            System.out.println("Não é um digitou um número inteiro");
            menu(sc);
        }
    }

    static long subirEscada(int n) {
        if (n <= 2) {

            return n;
        }
        return subirEscada(n - 1) + subirEscada(n - 2);
    }
}
