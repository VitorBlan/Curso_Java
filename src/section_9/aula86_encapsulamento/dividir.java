package section_9.aula86_encapsulamento;

public class dividir {

    // TESTE: sem atributo Programa e sem construtor -> não há associação.
    // Acessa os atributos public static direto pelo nome da classe.
    public double dividir() {
        return Programa.numero1 / Programa.numero2;
    }
}
