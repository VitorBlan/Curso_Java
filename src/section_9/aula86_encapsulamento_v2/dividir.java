package section_9.aula86_encapsulamento_v2;

public class dividir {

    // Sem atributo Programa e sem construtor: não há associação.
    // Programa.numero1 aqui NÃO compila (é private); por isso usa os getters static.
    public double dividir() {
        return Programa.getNumero1() / Programa.getNumero2();
    }
}
