package section_9.aula86_encapsulamento;

import java.util.Locale;
import java.util.Scanner;

public class Programa {

    // TESTE: atributos public static -> pertencem à CLASSE, não a um objeto.
    // Qualquer classe acessa direto com Programa.numero1, sem objeto e sem getter.
    public static double numero1;
    public static double numero2;

    public static void main(String[] args) {

        Locale.setDefault(Locale.US); // usa ponto nas casas decimais: digite 2.5, não 2,5
        Scanner sc = new Scanner(System.in);

        char continuar;

        do {
            System.out.println();
            System.out.println("===== CALCULADORA (TESTE STATIC) =====");

            // Grava os números direto nos atributos static da classe
            System.out.print("Primeiro número: ");
            Programa.numero1 = sc.nextDouble();

            System.out.println("1 = somar  |  2 = subtrair  |  3 = multiplicar  |  4 = dividir");
            System.out.print("Que operação deseja fazer? ");
            int sinais = sc.nextInt();

            System.out.print("Segundo número: ");
            Programa.numero2 = sc.nextDouble();

            // Sem "new Programa(...)" e sem passar objeto: as operações leem Programa.numero1/numero2
            Somar soma = new Somar();
            Subtrair sub = new Subtrair();
            Multiplicar mult = new Multiplicar();
            dividir div = new dividir();

            switch (sinais) {
                case 1:
                    System.out.printf("%.2f + %.2f = %.2f%n", numero1, numero2, soma.somar());
                    break;
                case 2:
                    System.out.printf("%.2f - %.2f = %.2f%n", numero1, numero2, sub.subtrair());
                    break;
                case 3:
                    System.out.printf("%.2f x %.2f = %.2f%n", numero1, numero2, mult.multiplicar());
                    break;
                case 4:
                    if (numero2 == 0) {
                        System.out.println("Não é possível dividir por zero!");
                    } else {
                        System.out.printf("%.2f / %.2f = %.2f%n", numero1, numero2, div.dividir());
                    }
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }

            System.out.print("Deseja fazer outra conta? (s/n): ");
            continuar = sc.next().charAt(0);

        } while (continuar == 's' || continuar == 'S');

        System.out.println("Calculadora encerrada. Até mais!");
        sc.close();
    }
}
