package application;

import model.Cofrinho;
import model.entities.Dolar;
import model.entities.Euro;
import model.entities.Moeda;
import model.entities.Real;

import java.util.Scanner;

public class Principal {

    /**
     * Classe principal que contém o menu interativo do sistema de Cofrinho.
     * Permite ao usuário adicionar, remover, listar moedas e calcular o total.
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cofrinho cofre = new Cofrinho(); // Cria o cofrinho

        int opcao = 0;
        // Processa a opção escolhida
        while (opcao != 5) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Adicionar moeda");
            System.out.println("2 - Remover moeda");
            System.out.println("3 - Listar moedas");
            System.out.println("4 - Converter total para real");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    adicionarMoeda(sc, cofre);
                    break;

                case 2:
                    removerMoeda(sc, cofre);
                    break;

                case 3:
                    cofre.listagemMoedas();
                    break;

                case 4:
                    System.out.println("Total convertido: " + cofre.totalConvertido());
                    break;

                case 5:
                    System.out.println("Encerrando programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }

    /**
     * Método para adicionar uma moeda ao cofrinho.
     * Solicita ao usuário o tipo de moeda e o valor
     */

    public static void adicionarMoeda(Scanner sc, Cofrinho cofre) {
        System.out.println("Escolha a moeda:");
        System.out.println("1 - Dólar");
        System.out.println("2 - Euro");
        System.out.println("3 - Real");
        int tipo = sc.nextInt();

        System.out.print("Digite o valor: ");
        double valor = sc.nextDouble();

        Moeda m = null;

        switch (tipo) {
            case 1:
                m = new Dolar(valor);
                break;
            case 2:
                m = new Euro(valor);
                break;
            case 3:
                m = new Real(valor);
                break;
            default:
                System.out.println("Moeda inválida!");
                return;
        }

        cofre.adicionar(m);
        System.out.println("Moeda adicionada!");
    }
    /**
     * Método auxiliar para remover uma moeda do cofrinho.
     * Solicita ao usuário o tipo de moeda e o valor a ser removido.
     * Utiliza o método equals() para encontrar a moeda na lista
     */

    public static void removerMoeda(Scanner sc, Cofrinho cofre) {
        System.out.println("Escolha a moeda para remover:");
        System.out.println("1 - Dólar");
        System.out.println("2 - Euro");
        System.out.println("3 - Real");
        int tipo = sc.nextInt();

        System.out.print("Digite o valor: ");
        double valor = sc.nextDouble();

        Moeda m = null;

        switch (tipo) {
            case 1:
                m = new Dolar(valor);
                break;
            case 2:
                m = new Euro(valor);
                break;
            case 3:
                m = new Real(valor);
                break;
            default:
                System.out.println("Moeda inválida!");
                return;
        }

        cofre.remover(m);
        System.out.println("Removida!");
    }
}
