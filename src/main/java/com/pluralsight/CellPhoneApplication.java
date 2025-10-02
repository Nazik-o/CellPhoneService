package com.pluralsight;
import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CellPhone phone = new CellPhone();

        System.out.println("What is the serial number? : ");
        int serialNumber = scanner.nextInt();
        phone.setSerialNumber(serialNumber);

        System.out.println("What model is the phone? :");
        String model = scanner.nextLine();
        phone.setModel(model);
        scanner.nextLine();

        System.out.println("Who is the carrier? :");
        String carrier = scanner.nextLine();
        phone.setCarrier(carrier);

        System.out.println("What is the phone number? :");
        String phoneNumber = scanner.nextLine();
        phone.setPhoneNumber(phoneNumber);

        System.out.println("Who is the owner of the phone? : ");
        String owner = scanner.nextLine();
        phone.setOwner(owner);


    }

}
