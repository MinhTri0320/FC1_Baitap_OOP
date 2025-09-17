
package Lab11_OPP2;
import java.util.Scanner;
public class Processor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        RoomList roomList= new RoomList();
        int chon;
        do{
            System.out.println("Menu");
            System.out.println("1. Add a new Meeting Room");
            System.out.println("2. Add a new Bedroom");
            System.out.println("3. Update a room by ID");
            System.out.println("4. Delete a room by ID");
            System.out.println("5. Find a room by ID");
            System.out.println("6. Display all rooms");
            System.out.println("7. Find the most expensive room");
            System.out.println("8. Count the total number of Meeting Rooms and Bedrooms");
            System.out.println("0. Exit");
            System.out.println("Chon: ");
            chon=sc.nextInt();
            sc.nextLine();
            switch (chon){
                case 1: MeetingRoom mr=new MeetingRoom();
                mr.addRoom();
                roomList.addRoom(mr);
                break;
                case 2: BedRoom br=new BedRoom();
                br.addRoom();
                roomList.addRoom(br);
                break;
                case 3: System.out.println("Nhap Room ID de update: ");
                String upID=sc.nextLine();
                if(!roomList.updateRoomByID(upID)){
                    System.out.println("Khong tim thay room");
                }
                break;
                case 4: System.out.println("Nhap Room ID de delete: ");
                String deID=sc.nextLine();
                if(!roomList.updateRoomByID(deID)){
                    System.out.println("Khong tim thay room");
                }
                break;
                case 5: System.out.println("Nhap Room ID de tim room: ");
                String fiID=sc.nextLine();
                Room found=roomList.findRoomByID(fiID);
                if(found !=null){
                    found.displayDetails();
                }else{
                    System.out.println("Khong tim thay room");
                }
                break;
                case 6:
                roomList.displayAllRoom();
                break;
                case 7: Room ex= roomList.findMostExpensiveRoom();
                if(ex!=null){
                    ex.displayDetails();
                }else{
                    System.out.println("Khong tim thay room");
                }
                break;
                case 8: roomList.countRoom();
                break;
                case 0: System.out.println("Exit"); break;
                default: System.out.println("Khong the chon");
            }
        }while(chon !=0);
    }
}
