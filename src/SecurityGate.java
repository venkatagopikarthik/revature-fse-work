import java.util.Scanner;

public class SecurityGate {
    public static void main(String[] args) {
       //1.variable declaration and initialization
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Passenger name:");
       String passengerName=sc.next();
        System.out.println("Enter Age:");
       int passengerAge=sc.nextInt();
        System.out.println("baggage weight: ");
       double passengerBaggageWeight=sc.nextDouble();
        System.out.println("boarding pass available? : ");
       boolean hasBoardingPass=sc.nextBoolean();
       char gender=sc.next().charAt(0);

        System.out.println("proccesing Passenger"+passengerName);
        System.out.println("checking baggage weight:"+passengerBaggageWeight+" kg");
        System.out.println("passenger: "+passengerName+" is allowed "+hasBoardingPass);
    }
}
