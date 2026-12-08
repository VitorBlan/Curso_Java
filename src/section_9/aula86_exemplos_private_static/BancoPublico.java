package section_9.aula86_exemplos_private_static;

// EXEMPLO 2 - versão PUBLIC STATIC (sem validação)
public class BancoPublico {

    // public: qualquer classe pode colocar QUALQUER valor aqui, até um absurdo
    public static double taxaJuros = 2.0; // em %

    public static double calcularJuros(double valor) {
        return valor * taxaJuros / 100;
    }
}
