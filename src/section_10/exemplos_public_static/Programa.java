package section_10.exemplos_public_static;

import java.util.Locale;

// VERSÃO SÓ COM PUBLIC STATIC: compare com a pasta exemplos_private_static
public class Programa {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        double emprestimo = 1000.0;

        System.out.println("===== EXEMPLO 1: CONTADOR DE PRODUTOS (PUBLIC STATIC) =====");
        new ProdutoPublico("TV");
        new ProdutoPublico("Mouse");
        new ProdutoPublico("Teclado");
        // Leitura direta, sem getter
        System.out.println("Antes do intruso: " + ProdutoPublico.totalCriados + " produtos");

        System.out.println();
        System.out.println("===== EXEMPLO 2: TAXA DE JUROS (PUBLIC STATIC) =====");
        System.out.printf("Antes do intruso: taxa %.1f%%, juros sobre $ 1000.00 = $ %.2f%n",
                BancoPublico.taxaJuros, BancoPublico.calcularJuros(emprestimo));

        // Alteração "legítima": também é direta, sem nenhuma conferência
        BancoPublico.taxaJuros = 3;
        System.out.println("Alteração legítima para 3%: aceita (mas aceitaria QUALQUER valor)");

        System.out.println();
        System.out.println("===== O INTRUSO ENTRA EM AÇÃO =====");
        Intruso.baguncar();

        System.out.println();
        System.out.println("===== RESULTADO DEPOIS DO INTRUSO =====");
        System.out.println("Exemplo 1 (foram criados 3 produtos de verdade):");
        System.out.println("   " + ProdutoPublico.totalCriados + " produtos   <- ERRADO, foi alterado de fora");
        System.out.println();
        System.out.println("Exemplo 2 (empréstimo de $ 1000.00):");
        System.out.printf("   taxa %.1f%%, juros $ %.2f   <- ABSURDO, juros negativo%n",
                BancoPublico.taxaJuros, BancoPublico.calcularJuros(emprestimo));
    }
}
