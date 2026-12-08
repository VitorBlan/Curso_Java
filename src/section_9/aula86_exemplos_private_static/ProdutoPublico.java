package section_9.aula86_exemplos_private_static;

// EXEMPLO 1 - versão PUBLIC STATIC (sem proteção)
public class ProdutoPublico {

    // public: qualquer classe pode LER e também ALTERAR este contador
    public static int totalCriados = 0;

    private String nome;

    public ProdutoPublico(String nome) {
        this.nome = nome;
        totalCriados++; // cada produto criado soma 1
    }
}
