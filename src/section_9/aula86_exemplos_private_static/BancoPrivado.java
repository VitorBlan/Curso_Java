package section_9.aula86_exemplos_private_static;

// EXEMPLO 2 - versão PRIVATE STATIC + GET/SET (com validação)
public class BancoPrivado {

    // private: ninguém altera direto, só pelo setter, que confere o valor
    private static double taxaJuros = 2.0; // em %

    public static double getTaxaJuros() {
        return taxaJuros;
    }

    // O SET funciona como um "porteiro": só deixa entrar valores válidos
    public static void setTaxaJuros(double novaTaxa) {
        if (novaTaxa < 0 || novaTaxa > 10) {
            System.out.println("   [BancoPrivado] Taxa " + novaTaxa + "% RECUSADA: precisa estar entre 0% e 10%.");
            return; // sai sem alterar nada
        }
        taxaJuros = novaTaxa;
        System.out.println("   [BancoPrivado] Taxa alterada para " + novaTaxa + "%.");
    }

    public static double calcularJuros(double valor) {
        return valor * taxaJuros / 100;
    }
}
