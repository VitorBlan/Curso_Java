package section_9.aula85_sobrecarga;

public class Product {

    private String name;
    private double price;
    private int quantity;

    // Construtor padrão (sem argumentos)
    public Product() {
    }

    // Construtor com os três atributos
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Sobrecarga: construtor sem quantity (fica 0 por padrão)
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // GET: devolve o valor do campo (para ler)
    // SET: muda o valor do campo (para alterar)

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // quantity só tem GET: ela só muda por addProducts e removeProducts
    public int getQuantity() {
        return quantity;
    }

    public double totalValueInStock() {
        return price * quantity;
    }

    public void addProducts(int quantity) {
        this.quantity += quantity;
    }

    public void removeProducts(int quantity) {
        this.quantity -= quantity;
    }

    @Override
    public String toString() {
        return name
                + ", $ "
                + String.format("%.2f", price)
                + ", "
                + quantity
                + " units, Total: $ "
                + String.format("%.2f", totalValueInStock());
    }
}
