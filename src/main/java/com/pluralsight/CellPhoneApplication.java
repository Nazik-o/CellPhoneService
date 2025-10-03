package com.pluralsight;
import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //First Phone:
        CellPhone phone1 = new CellPhone();

        System.out.println("What is the serial number of phone 1? : ");
        int serialNumber1 = scanner.nextInt();
        phone1.setSerialNumber(serialNumber1);
        scanner.nextLine();

        System.out.println("What model is the phone? :");
        String model1 = scanner.nextLine();
        phone1.setModel(model1);
        scanner.nextLine();

        System.out.println("Who is the carrier? :");
        String carrier1 = scanner.nextLine();
        phone1.setCarrier(carrier1);

        System.out.println("What is the phone number? :");
        String phoneNumber1 = scanner.nextLine();
        phone1.setPhoneNumber(phoneNumber1);

        System.out.println("Who is the owner of the phone? : ");
        String owner1 = scanner.nextLine();
        phone1.setOwner(owner1);

        //Second Phone
        CellPhone phone2 = new CellPhone();

        System.out.print("\nWhat is the serial number for phone2? : ");
        int serialNumber2 = scanner.nextInt();
        phone2.setSerialNumber(serialNumber2);
        scanner.nextLine(); // consume newline

        System.out.print("What model is the phone? : ");
        String model2 = scanner.nextLine();
        phone2.setModel(model2);

        System.out.print("Who is the carrier? : ");
        String carrier2 = scanner.nextLine();
        phone2.setCarrier(carrier2);

        System.out.print("What is the phone number? : ");
        String phoneNumber2 = scanner.nextLine();
        phone2.setPhoneNumber(phoneNumber2);

        System.out.print("Who is the owner of the phone? : ");
        String owner2 = scanner.nextLine();
        phone2.setOwner(owner2);

        //Display phones
        System.out.println("\nPhone 1 Info ");
        display(phone1);

        System.out.println("\nPhone 2 Info ");
        display(phone2);


        // Calling each other
        System.out.println("\nDialing ");
        phone1.dial(phone2.getPhoneNumber());
        phone2.dial(phone1.getPhoneNumber());

        scanner.close();
    }
        // Static display method
        public static void display (CellPhone phone){
            System.out.println("Serial Number: " + phone.getSerialNumber());
            System.out.println("Model: " + phone.getModel());
            System.out.println("Carrier: " + phone.getCarrier());
            System.out.println("Phone Number: " + phone.getPhoneNumber());
            System.out.println("Owner: " + phone.getOwner());


        }

    }

