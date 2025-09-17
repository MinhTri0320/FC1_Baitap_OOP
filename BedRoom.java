package Lab11_OPP2;

import java.util.Scanner;

public class BedRoom extends Room {

    private int numberOfBeds;

    public BedRoom() {
    }

    public BedRoom(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    public BedRoom(int numberOfBeds, String name, String ID, double baseCost) {
        super(name, ID, baseCost);
        this.numberOfBeds = numberOfBeds;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    @Override
    public void addRoom() {
        super.addRoom();
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap numberOfBeds: ");
        int num = sc.nextInt();
    }

    @Override
    public void upDateRoom() {
        super.upDateRoom();
        Scanner sc = new Scanner(System.in);
        System.out.print("Update numberOfBeds: ");
        int num = sc.nextInt();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.print("NumberOfBeds: " + numberOfBeds);
        System.out.print("Tong cost: " + calculateCost());
    }

    @Override
    public double calculateCost() {
        if (numberOfBeds >= 3) {
            return getBaseCost() * 1.1;
        } else {
            return getBaseCost();
        }
    }
}
