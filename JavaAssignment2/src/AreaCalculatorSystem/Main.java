package AreaCalculatorSystem;

import java.util.Scanner;

public class Main {

    static Shape shape;
    static Scanner sc = new Scanner(System.in);

    public static void main() {

        int choice = 0;
        do {
            try {

                showMenu();
                choice = Integer.parseInt(sc.nextLine());
                handleChoice(choice);


            } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        }
        }while (choice !=5);

    }
    

    static void showMenu(){
        System.out.println("Area Calculator");
        System.out.println("1: Cricle");
        System.out.println("2: Rectangle");
        System.out.println("3: Square");
        System.out.println("4: Triangle");
        System.out.println("5: Exit");
        System.out.print("Choose Your Option : ");
    }

    static void handleChoice(int choice){

        switch (choice){
            case 1 -> calculateCircle();

            case 2 -> calculateRectangle();

            case 3 -> calculateSquare();

            case 4 -> calculateTriangle();

            case 5 -> System.out.println("Thank you For Using this App");

            default -> System.out.println("Invalid Choice! Enter valid Choice ");
        }
    }

    static void calculateCircle(){
        double radius = 0 ;
        System.out.print("Enter The Radius : ");
        try {
            radius = Double.parseDouble(sc.nextLine());
        }catch (NumberFormatException e){
            System.out.println(e.getMessage());
        }
        shape = new Circle(radius);
        System.out.println( "The Area of Circle is " + shape.calculateArea());
    }

    static void calculateRectangle(){
        double length = 0;
        double width = 0;
        try {
            System.out.print("Enter The Length : ");
            length = Double.parseDouble(sc.nextLine());
            System.out.print("Enter The width : ");
            width = Double.parseDouble(sc.nextLine());
        }catch (NumberFormatException e){
            System.out.println(e.getMessage());
        }
        shape = new Rectangle(length, width);
        System.out.println("The Area Of The Rectangle is " + shape.calculateArea());
    }


    static void calculateSquare(){
       double side = 0;
       try{
           System.out.print("Enter The Side : ");
           side = Double.parseDouble(sc.nextLine());
       }catch (NumberFormatException e){
           System.out.print(e.getMessage());
       }
       shape = new Square(side);
       System.out.println("The Area of Square is "+ shape.calculateArea());
    }

    static void calculateTriangle(){
        double base = 0;
        double height = 0;
        try{
            System.out.print("Enter the value of base : ");
            base = Double.parseDouble(sc.nextLine());
            System.out.print("Enter the value of height : ");
            height = Double.parseDouble(sc.nextLine());

        }catch (NumberFormatException e){
            System.out.println(e.getMessage());
        }
        shape = new Triangle(base, height);
        System.out.println("The Area of Triangle is "+ shape.calculateArea());
    }


}
