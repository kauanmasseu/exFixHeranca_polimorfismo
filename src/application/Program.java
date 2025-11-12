package application;

import entities.ImportedProduct;
import entities.Product;
import entities.UsedProduct;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Program {
    public static void main(String[] args) throws ParseException {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Product> products = new ArrayList<>();

        System.out.print("Enter the number of product: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++) {
            System.out.println("Product #" + (i+1) + " data:");
            System.out.print("Common, used or imported? (c/u/i)? ");
            char type = sc.next().toLowerCase().charAt(0);
            if (type != 'c' && type != 'u' && type != 'i') {
                System.out.println("Tipo incorreto, tente novamente.");
                System.out.print("Common, used or imported? (c/u/i)? ");
                type = sc.next().toLowerCase().charAt(0);
            }
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Price: ");
            Double price = sc.nextDouble();
            if(type == 'c') {
                products.add(new Product(name, price));

            }
            else if(type == 'u') {
                System.out.print("Manufacture date (DD/MM/YYYY): ");
                LocalDate manufactureDate = LocalDate.parse(sc.next(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                products.add(new UsedProduct(name, price, manufactureDate));
            }
            else {
                System.out.print("Custums fee: ");
                Double custumsFee = sc.nextDouble();
                products.add(new ImportedProduct(name, price, custumsFee));
            }
        }

        System.out.println();
        System.out.println("PRICE TAGS:");
        for (Product p : products) {
            System.out.println(p.priceTag());
        }

        sc.close();
    }
}
