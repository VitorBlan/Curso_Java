package section_9.aula85_sobrecarga_v2;

public class Product {

    // VERSÃO 2: atributos PRIVATE STATIC
    // private -> só esta classe acessa direto (encapsulamento continua)
    // static  -> pertencem à CLASSE, não a um objeto: existe UM único produto no programa inteiro
    private static String name;
    private static double price;
    private static int quantity;

    // Sem construtor: como não criamos objetos (sem "new"), os dados entram pelos métodos static.

    // SOBRECARGA: dois métodos com o MESMO nome e parâmetros diferentes
    // (faz o papel dos construtores sobrecarregados da versão 1)
    public static void cadastrar(String name, double price) {
        Product.name = name;      // sem "this": static não tem objeto, usa o nome da classe
        Product.price = price;
        Product.quantity = 0;
    }

    public static void cadastrar(String name, double price, int quantity) {
        Product.name = name;
        Product.price = price;
        Product.quantity = quantity;
    }

    // GET e SET também static: outras classes chamam Product.getName(), sem objeto
    public static String getName() {
        return name;
    }

    public static void setName(String name) {
        Product.name = name;
    }

    public static double getPrice() {
        return price;
    }

    public static void setPrice(double price) {
        Product.price = price;
    }

    // quantity só tem GET: ela só muda por addProducts e removeProducts
    public static int getQuantity() {
        return quantity;
    }

    public static double totalValueInStock() {
        return price * quantity;
    }

    public static void addProducts(int quantity) {
        Product.quantity += quantity;
    }

    public static void removeProducts(int quantity) {
        Product.quantity -= quantity;
    }

    // toString() não pode ser static (ele pertence a um objeto),
    // então criamos um método static próprio para montar o texto
    public static String dados() {
        return name
                + ", $ "
                + String.format("%.2f", price)
                + ", "
                + quantity
                + " units, Total: $ "
                + String.format("%.2f", totalValueInStock());
    }
}
