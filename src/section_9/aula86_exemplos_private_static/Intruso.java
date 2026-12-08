package section_9.aula86_exemplos_private_static;

// Uma classe qualquer do sistema que, por ERRO ou de propósito, tenta mexer nos valores
public class Intruso {

    public static void baguncar() {

        // ===== Ataque às versões PUBLIC: funciona, nada impede =====
        ProdutoPublico.totalCriados = 500;   // inventa produtos que não existem
        BancoPublico.taxaJuros = -50;        // taxa negativa: o banco passa a PAGAR para emprestar

        // ===== Ataque às versões PRIVATE: =====
        // As duas linhas abaixo NÃO COMPILAM (tire o // para ver o erro no IntelliJ):
        // ProdutoPrivado.totalCriados = 500;   // erro: totalCriados has private access
        // BancoPrivado.taxaJuros = -50;        // erro: taxaJuros has private access

        // O único caminho é o setter, e ele recusa o valor inválido:
        BancoPrivado.setTaxaJuros(-50);

        // ProdutoPrivado não tem setter: não existe NENHUM jeito de alterar o contador de fora
    }
}
