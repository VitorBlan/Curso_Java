package section_9.aula86_exemplos_private_static;

import java.util.Locale;

public class Programa {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        // ---------------------------------------------------------------
        System.out.println("===== EXEMPLO 1: CONTADOR DE PRODUTOS =====");
        // ---------------------------------------------------------------

        // Criamos 3 produtos de cada tipo
        new ProdutoPublico("TV");
        new ProdutoPublico("Mouse");
        new ProdutoPublico("Teclado");

        new ProdutoPrivado("TV");
        new ProdutoPrivado("Mouse");
        new ProdutoPrivado("Teclado");

        System.out.println("Antes do intruso:");
        System.out.println("   Público -> " + ProdutoPublico.totalCriados + " produtos");
        System.out.println("   Privado -> " + ProdutoPrivado.getTotalCriados() + " produtos");

        // ---------------------------------------------------------------
        System.out.println();
        System.out.println("===== EXEMPLO 2: TAXA DE JUROS =====");
        // ---------------------------------------------------------------

        double emprestimo = 1000.0;

        System.out.println("Antes do intruso (empréstimo de $ 1000.00):");
        System.out.printf("   Público -> taxa %.1f%%, juros $ %.2f%n",
                BancoPublico.taxaJuros, BancoPublico.calcularJuros(emprestimo));
        System.out.printf("   Privado -> taxa %.1f%%, juros $ %.2f%n",
                BancoPrivado.getTaxaJuros(), BancoPrivado.calcularJuros(emprestimo));

        // Uso correto do setter: valor válido é aceito
        System.out.println();
        System.out.println("Alteração legítima da taxa privada para 3%:");
        BancoPrivado.setTaxaJuros(3);

        // ---------------------------------------------------------------
        System.out.println();
        System.out.println("===== O INTRUSO ENTRA EM AÇÃO =====");
        // ---------------------------------------------------------------
        Intruso.baguncar();

        // ---------------------------------------------------------------
        System.out.println();
        System.out.println("===== RESULTADO DEPOIS DO INTRUSO =====");
        // ---------------------------------------------------------------

        System.out.println("Exemplo 1 (foram criados 3 produtos de verdade):");
        System.out.println("   Público -> " + ProdutoPublico.totalCriados + " produtos   <- ERRADO, foi alterado de fora");
        System.out.println("   Privado -> " + ProdutoPrivado.getTotalCriados() + " produtos     <- CORRETO, ninguém conseguiu mexer");

        System.out.println();
        System.out.println("Exemplo 2 (empréstimo de $ 1000.00):");
        System.out.printf("   Público -> taxa %.1f%%, juros $ %.2f   <- ABSURDO, juros negativo%n",
                BancoPublico.taxaJuros, BancoPublico.calcularJuros(emprestimo));
        System.out.printf("   Privado -> taxa %.1f%%, juros $ %.2f     <- CORRETO, o setter barrou o -50%n",
                BancoPrivado.getTaxaJuros(), BancoPrivado.calcularJuros(emprestimo));
    }
}
