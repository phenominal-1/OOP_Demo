import java.util.Scanner;
public class main {
    public static void main(String [] args){
        student std1 = new student();
        // std1.getAdmn();
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your name: ");
        // String name = in.nextLine();
        // std1.name = name;
        std1.getAdmn();
        System.out.print("Enter your admission ID: ");
        int id = in.nextInt();
        std1.stID = id;
        System.out.println("Your admission ID is: " + std1.stID);
        System.out.println("Your name is: " + std1.name);
        in.close();
    }
    
}
