package section_9.aula86_encapsulamento;

public class Somar {

    // TESTE: sem atributo Programa e sem construtor -> não há associação.
    // Acessa os atributos public static direto pelo nome da classe.
    public double somar() {
        return Programa.numero1 + Programa.numero2;
    }
}
