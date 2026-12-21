package ProductCatalog;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class ProductCatalog {

    static ArrayList<Product> products = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);


    public static void main(String[] args){

        int choice;
        do {
            showMenu();
            System.out.print("Enter Your Choice : ");
            choice = sc.nextInt();
            handleChoice(choice);
        }while (choice != 3);

    }

    private static void handleChoice(int choice) {

        switch (choice) {

            case 1 -> {
                addProduct();
            }

            case 2 -> {
                showProducts();
            }

            case 3 -> {
                System.out.println("Thank You for using Product Catalog");
            }

            default -> {
                System.out.println("Invalid Choice try again");
            }


        }


    }

    private static void addProduct() {

        if( !products.isEmpty()) {
            System.out.println("Enter Product no : " + (products.getLast().getProductId() + 1));
        }else {
            System.out.println("Enter Product no : " +  1);
        }
        System.out.print("Enter Product Name : " );
        sc.nextLine();
        String name = sc.nextLine();
        System.out.print("Enter Product Price : ");
        double price = sc.nextDouble();

        Product newProduct = new Product();
        try{
            if( !products.isEmpty()) {
                newProduct.setProductId(products.getLast().getProductId()+1);
            }else{
                newProduct.setProductId(1);
            }

            newProduct.setProductName(name);
            newProduct.setProductPrice(price);

            products.add(newProduct);

            System.out.println("Product Saved Successfully");

        }catch (NoSuchElementException exception){
            System.out.println("Product failed to save");
            System.out.println(exception.getMessage());
        }

    }


    public static void showMenu(){
        System.out.println("Menu");
        System.out.println("1: Add Product");
        System.out.println("2: Show Products");
        System.out.println("3: Exit");
    }

    public static void showProducts(){

        System.out.println("Product Menu");
        System.out.print( " Product id \t|\t Product Name \t\t|\t Price \t\n" );
        if(products.isEmpty())
            System.out.println("No Any Product Found Here");
        else {
            products.forEach( product -> {
                System.out.printf( " %d \t\t|\t %s \t\t|\t %.2f \t\n", product.getProductId(), product.getProductName(), product.getProductPrice() );
            } );
        }
    }









}
