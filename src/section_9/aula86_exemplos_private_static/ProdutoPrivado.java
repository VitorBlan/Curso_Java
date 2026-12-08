package section_9.aula86_exemplos_private_static;

// EXEMPLO 1 - versão PRIVATE STATIC + GET (com proteção)
public class ProdutoPrivado {

    // private: só esta classe altera. Os outros só conseguem LER pelo getter.
    private static int totalCriados = 0;

    private String nome;

    public ProdutoPrivado(String nome) {
        this.nome = nome;
        totalCriados++; // o ÚNICO lugar que altera o contador
    }

    // Só GET, sem SET: de fora, o contador é "somente leitura"
    public static int getTotalCriados() {
        return totalCriados;
    }
}
