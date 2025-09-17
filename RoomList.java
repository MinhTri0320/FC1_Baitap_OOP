package Lab11_OPP2;

import java.util.ArrayList;

public class RoomList {

    private ArrayList<Room> roomList = new ArrayList<>();

    public void addRoom(Room room) {
        roomList.add(room);
    }

    public boolean updateRoomByID(String ID) {
        for (Room r : roomList) {
            if (r.getID().equals(ID)) {
                r.upDateRoom();
                return true;
            }
        }
        return false;
    }

    public boolean deleteRoomByID(String ID) {
        return roomList.removeIf(r -> r.getID().equals(ID));
    }

    public Room findRoomByID(String ID) {
        for (Room r : roomList) {
            if (r.getID().equals(ID)) {
                return r;
            }
        }
        return null;
    }

    public void displayAllRoom() {
        if (roomList.isEmpty()) {
            System.out.println("Room khong ton tai");
        } else {
            for (Room r : roomList) {
                r.displayDetails();
            }
        }
    }

    public Room findMostExpensiveRoom() {
        if (roomList.isEmpty()) {
            return null;
        }
        Room max = roomList.get(0);
        for (Room r : roomList) {
            if (r.calculateCost() > max.calculateCost()) {
                max = r;
            }
        }
        return max;
    }

    public void countRoom() {
        int mc = 0;
        int bc = 0;
        for (Room r : roomList) {
            if (r instanceof MeetingRoom) {
                mc++;
            }
            if (r instanceof BedRoom) {
                bc++;
            }
            System.out.println("Meeting room: " + mc);
            System.out.println("Bed room: " + bc);
        }
    }
}
