package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {

        CellPhone phone1 = new CellPhone();

        Scanner scanner = new Scanner(System.in);

        System.out.println("What is the serial number (000000 - 9999999)? ");
        phone1.setSerialNumber(scanner.nextLong());

        scanner.nextLine();

        System.out.println("What model is the phone? ");
        phone1.setModel(scanner.nextLine());

        System.out.println("Who is the carrier? ");
        phone1.setCarrier(scanner.nextLine());

        System.out.println("What is the phone number? ");
        phone1.setPhoneNumber(scanner.nextLine());

        System.out.println("Who is the owner of the phone? ");
        phone1.setOwner(scanner.nextLine());

        //phone2

        CellPhone phone2 = new CellPhone();

        System.out.println("What is the serial number (000000 - 9999999)? ");
        phone2.setSerialNumber(scanner.nextLong());

        scanner.nextLine();

        System.out.println("What model is the phone? ");
        phone2.setModel(scanner.nextLine());

        System.out.println("Who is the carrier? ");
        phone2.setCarrier(scanner.nextLine());

        System.out.println("What is the phone number? ");
        phone2.setPhoneNumber(scanner.nextLine());

        System.out.println("Who is the owner of the phone? ");
        phone2.setOwner(scanner.nextLine());

        //phone3

        System.out.println("What is the serial number (000000 - 9999999)? ");
        long serialNumber = (scanner.nextLong());

        scanner.nextLine();

        System.out.println("What model is the phone? ");
        String model = (scanner.nextLine());

        System.out.println("Who is the carrier? ");
        String carrier = (scanner.nextLine());

        System.out.println("What is the phone number? ");
        String phoneNumber = (scanner.nextLine());

        System.out.println("Who is the owner of the phone? ");
        String owner = (scanner.nextLine());

        CellPhone phone3 = new CellPhone(serialNumber,model,carrier,phoneNumber,owner);

        scanner.close();

        display(phone1);
        display(phone2);
        display(phone3);

        phone1.dial(phone2.getPhoneNumber());
        phone1.dial(phone3);

    }
    public static void display(CellPhone phone){
        System.out.println("\n CellPhone Details: ");
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());
        System.out.println("Phone Number: " + phone.getPhoneNumber());
        System.out.println("Owner: " + phone.getOwner());
    }
}
