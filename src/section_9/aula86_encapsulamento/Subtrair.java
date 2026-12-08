package section_9.aula86_encapsulamento;

public class Subtrair {

    // TESTE: sem atributo Programa e sem construtor -> não há associação.
    // Acessa os atributos public static direto pelo nome da classe.
    public double subtrair() {
        return Programa.numero1 - Programa.numero2;
    }
}
