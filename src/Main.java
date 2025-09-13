import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        Computer c1 = new Computer();

        System.out.print("Enter ID: ");
        c1.setNumber(sc.nextInt());
        sc.nextLine(); // bỏ dòng thừa

        System.out.print("Enter Manufacturer: ");
        c1.setManufacturer(sc.nextLine());

        System.out.print("Enter Year: ");
        c1.setYear(sc.nextInt());

        System.out.print("Enter Price: ");
        c1.setPrice(sc.nextDouble());

        System.out.println("\n--- Computer Info ---");
        c1.displayInfo();

        // 2. Nhập nhiều máy tính
        System.out.print("Enter number of computers: ");
        int n = sc.nextInt();
        sc.nextLine();

        Computer[] computers = new Computer[n];

        for (int i = 0; i < n; i++) {
            computers[i] = new Computer();
            System.out.println("\nEnter info for computer " + (i + 1) + ":");

            System.out.print("ID: ");
            computers[i].setNumber(sc.nextInt());
            sc.nextLine();

            System.out.print("Manufacturer: ");
            computers[i].setManufacturer(sc.nextLine());

            System.out.print("Year: ");
            computers[i].setYear(sc.nextInt());

            System.out.print("Price: ");
            computers[i].setPrice(sc.nextDouble());
            sc.nextLine();
        }

        System.out.println("\n--- All Computers ---");
        for (Computer c : computers) {
            c.displayInfo();
        }

        sc.close();
    }
}
