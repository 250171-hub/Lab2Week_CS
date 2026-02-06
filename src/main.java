import java.util.Scanner;

public class main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        //problem1
//        double priceCappucino =4.50;
//        double priceMuffins = 3.00;
//        System.out.println("Enter the amount of cappucino:");
//        int quantity1 = input.nextInt();
//        System.out.println("Enter the amount of muffins:");
//        int quantity2 = input.nextInt();
//        double total = (double)(priceCappucino *quantity1+priceMuffins*quantity2) * 1.08 + 5;
//        System.out.printf("Grand total: %.2f$", total);
        //problem2
//        System.out.println("Distance: ");
//        int distance = input.nextInt();
//        double fuel = ((double)distance/100)*8.5;
//        System.out.printf("Fuel needed: %.2f %n", fuel);
//        double cost = fuel * 12500;
//        System.out.printf("Total cost: %.2f UZS", cost);
        //problem3
//        System.out.println("Enter the seconds");
//        int userInput = input.nextInt();
//        int seconds = userInput % 60;
//        int minutes = (userInput / 60) % 60;
//        int hours = (userInput / 3600) % 24;
//        System.out.println(hours +" hours, " + minutes + " minutes, " + seconds +" seconds");
        //problem4
//        int age = input.nextInt();
//        if(age >=0 && age <= 12){
//            System.out.println("The ticket price is 7$");
//        }
//        else if(age >=13 && age <= 17){
//            System.out.println("The ticket price is 10$");
//        }
//        else if(age >=18 && age <= 64){
//            System.out.println("The ticket price is 15$");
//        }
//        else if(age >=65){
//            System.out.println("The ticket price is 10$");
//        }
//        else{
//            System.out.println("This is not age");
//        }
        //problem5
//        System.out.println("Enter the year: ");
//        int year = input.nextInt();
//        if((year % 4 == 0 && year % 100 != 0) || year % 400 == 0){
//            System.out.println("This is leap year");
//        }
//        else{
//            System.out.println("NOT a Leap Year ");
//        }
        //problem6
//        System.out.println("Enter the weight: ");
//        double weight = input.nextDouble();
//        double price = 0;
//        if(weight > 0 && weight <= 2){
//            price = weight * 5.00;
//        }
//        else if(weight > 2 && weight <= 10){
//            price = weight * 10.00;
//        }
//        else if(weight > 10 ){
//            price = 10.00 + (weight - 10) * 2.00;
//        }
//        System.out.printf("Shipping cost is: %.2f", price);
        //problem7
//        int pin = 1234;
//        int counter = 0;
//        while(counter != 3){
//            int guessedPin = input.nextInt();
//            if(guessedPin == pin){
//                System.out.println("Access granted");
//                break;
//            }
//            else {
//                counter++;
//                System.out.println("Try again");
//            }
//            if(counter == 3) System.out.println("Account locked");
//        }
        //problem8
//        System.out.println("Enter the population: ");
//        int population = input.nextInt();
//        int counter = 1;
//        int futurePopulation = population *2;
//        while(population < futurePopulation){
//            System.out.println("Year " + counter +": " + population);
//            population *= 1.05;
//            counter++;
//        }
        //problem9
//        for(int i = 1; i <=50; i++){
//            if(i % 15 == 0){
//                System.out.print("FizzBuzz, ");
//            }
//            else {
//                if (i % 3 == 0) {
//                    System.out.print("Fizz, ");
//                } else if (i % 5 == 0) {
//                    System.out.print("Buzz, ");
//                }
//                else{
//                    System.out.print(i +" ");
//                }
//            }
//        }
        //problem10
//        double deposit = 1000;
//        System.out.print("Enter the year: ");
//        int years = input.nextInt();
//        for(int i = 1; i <= years; i++){
//            deposit *= 1.05;
//            System.out.printf("Year %d: %.2f$ %n", i , deposit);
//        }
    }
}
