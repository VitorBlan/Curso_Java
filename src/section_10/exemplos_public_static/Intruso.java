package section_10.exemplos_public_static;

// Uma classe qualquer do sistema que, por ERRO ou de propósito, mexe nos valores
public class Intruso {

    public static void baguncar() {
        // Como os atributos são PUBLIC, qualquer classe altera direto. Nada impede:
        ProdutoPublico.totalCriados = 500;   // inventa produtos que não existem
        BancoPublico.taxaJuros = -50;        // taxa negativa: o banco passa a PAGAR para emprestar
        System.out.println("   [Intruso] Alterei totalCriados para 500 e taxaJuros para -50%. Ninguém me impediu.");
    }
}
