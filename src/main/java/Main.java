import util.MathHelper;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        List<Double> prices = new ArrayList<>();
//        prices.add(199.99);
//        prices.add(299.99);
//        prices.add(399.99);
//        prices.add(499.99);
//        prices.add(599.99);
//
//        double budget = 1500.0;
//
//        // Task 1 of basicJava1
//        Task_1 task1 = new Task_1();
//        task1.Task_1();
//
//        // Task 2 of basicJava1
//        Task_2 task2 = new Task_2();
//        task2.Task_2();
//
//        // Task 3 of basicJava1
//        Task_3 task3 = new Task_3();
//        task3.Task_3(prices, budget);
//
//        //Task 4 of basicJava1
//        Task_4 task4 = new Task_4();
//        task4.Task_4(prices, budget);

        //Task 1 of basicJava2
        System.out.println("\nTask 1 of basicJava2:\n");
        BankAccount bankAccount = new BankAccount();
        bankAccount.setOwnerName("Romaldini");
        bankAccount.setBalance(1337);
        System.out.println(bankAccount.getOwnerName());
        System.out.println(bankAccount.getBalance());

        bankAccount.setBalance(-1337);
        System.out.println(bankAccount.getBalance());

        System.out.println("\nTask 2 of basicJava2:\n");
        Person person1 = new Person("Баблгам", "Гумибер", 52);
        Person person2 = new Person("Мария", "Петрова", 14);
        Person person3 = new Person("Андрюха", "Смирнов", 88);

        person1.introduce();
        person2.introduce();
        person3.introduce();

        System.out.println("\nTask 3 of basicJava2:\n");
        System.out.println(MathHelper.sum(1, 2));
        System.out.println(MathHelper.max(3, 1));
        System.out.println(MathHelper.isEven(1337));

        System.out.println("\nTask 4 of basicJava2:\n");
        Visitor visitor1 = new Visitor();
        System.out.println(visitor1.getTotalVisitors());
        Visitor visitor2 = new Visitor();
        System.out.println(visitor2.getTotalVisitors());
        Visitor visitor3 = new Visitor();
        System.out.println(visitor3.getTotalVisitors());
        Visitor visitor4 = new Visitor();
        System.out.println(visitor4.getTotalVisitors());
        Visitor visitor5 = new Visitor();
        System.out.println(visitor5.getTotalVisitors());
        // Потому что переменная totalVisitors static - она остается всегда одна на весь класс Visitor,
        // при создании обьекта от этого класса все равно идет обращение к той ячейке памяти, в которой хранится
        // значение totalVisitors, поэтому вызов геттера через любой обьект вернет одно и то же значение

        System.out.println("\nTask 5 of basicJava2:\n");
        Cart cart = new Cart();
        Product chipsi = new Product("zombe чипсi", 150);
        Product bulba = new Product("бульба", 60);
        Product chupik = new Product("чупик", 5);
        Product cocaColaZero = new Product("кокакола без сахiра", 150);
        cart.addProduct(bulba, 2);
        cart.addProduct(chipsi, 3);
        cart.addProduct(chipsi, 1);
        cart.addProduct(chupik, 10);
        cart.addProduct(cocaColaZero, 200);

        System.out.println(cart.getProductCount());
        System.out.println(cart.getTotalPrice());
    }
}