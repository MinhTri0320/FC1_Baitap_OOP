package Lab11_OPP2;

import java.util.Scanner;

public class MeetingRoom extends Room {

    private int capacity;

    public MeetingRoom() {
    }

    public MeetingRoom(int capacity) {
        this.capacity = capacity;
    }

    public MeetingRoom(int capacity, String name, String ID, double baseCost) {
        super(name, ID, baseCost);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public void addRoom() {
        super.addRoom();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap capacity: ");
        int ct = sc.nextInt();
    }

    @Override
    public void upDateRoom() {
        super.upDateRoom();
        Scanner sc = new Scanner(System.in);
        System.out.print("Update capacity: ");
        int ct = sc.nextInt();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.print("Capacity: " + capacity);
        System.out.print("Tong cost: " + calculateCost());
    }

    @Override
    public double calculateCost() {
        if (capacity > 50) {
            return getBaseCost() * 1.2;
        } else {
            return getBaseCost();
        }
    }
}
