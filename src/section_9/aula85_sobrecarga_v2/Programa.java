package section_9.aula85_sobrecarga_v2;

import java.util.Locale;
import java.util.Scanner;

public class Programa {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter product data: ");
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        // Sem "new Product(...)": chama o método static direto pela classe
        // Como passamos 2 argumentos, o Java escolhe a versão cadastrar(String, double)
        Product.cadastrar(name, price);

        System.out.println();
        System.out.println("Product data: " + Product.dados());

        System.out.println();
        System.out.print("Enter the number of products to be added in stock: ");
        int quantity = sc.nextInt();

        Product.addProducts(quantity);

        System.out.println();
        System.out.println("Updated data: " + Product.dados());

        System.out.println();
        System.out.print("Enter the number of products to be removed from stock: ");
        quantity = sc.nextInt();
        Product.removeProducts(quantity);

        System.out.println();
        System.out.println("Updated data: " + Product.dados());

        // Teste do private: a linha abaixo NÃO compila, porque name é private
        // System.out.println(Product.name);
        // O certo é usar o getter:
        // System.out.println(Product.getName());

        sc.close();
    }
}
