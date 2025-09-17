package Lab11_OPP2;

import java.util.Scanner;

public abstract class Room implements IRoom {

    private String name;
    private String ID;
    private double baseCost;

    public Room() {
    }

    public Room(String name, String ID, double baseCost) {
        this.name = name;
        this.ID = ID;
        this.baseCost = baseCost;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public void setBaseCost(double baseCost) {
        this.baseCost = baseCost;
    }

    @Override
    public void addRoom() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ID: ");
        String id = sc.nextLine();
        System.out.print("Nhap ten: ");
        String n = sc.nextLine();
        System.out.print("Nhap base cost: ");
        double bc = sc.nextDouble();
    }

    @Override
    public void upDateRoom() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Update room name: ");
        String n = sc.nextLine();
        System.out.print("Update base cost: ");
        double bc = sc.nextDouble();
    }

    @Override
    public void displayDetails() {
        System.out.print("ID: " + ID);
        System.out.print("Name: " + name);
        System.out.print("Base cost: " + baseCost);
    }

    @Override
    public abstract double calculateCost();
}
