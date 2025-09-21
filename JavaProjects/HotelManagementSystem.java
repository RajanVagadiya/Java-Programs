import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class HotelManagementSystem {

    private static final int RATE_PER_DAY_NIGHT = 800;
    private static String[][] rooms = new String[10][2];
    private static String[][] tokenIDs = new String[10][1];
    private static Scanner scanner = new Scanner(System.in);
    private static boolean paymentMade = false;

    public static void main(String[] args) {
        //** Initialize rooms
        initializeRooms();

        while (true) {
            displayMenu();

            int choice = getUserChoice();

            switch (choice) {
                case 1 -> {
                    // *Show room occupancy before proceeding with payment and check-in
                    viewOccupancy();
                    if (!paymentMade) {
                        //* if payment is not done so dispaly the offers and payemnt summary
                        makePayment();
                    }
                    if (paymentMade) {
                        //* if payment is done so check-in to your choice's room  */
                        checkIn();
                    }
                }
                case 2 -> checkOut(); //* Befor exit the hotel  */
                case 3 -> viewOccupancy(); //*  Use see the hotel rooms on hotel room book*/
                case 4 -> exitProgram();//* to stop the execution of program */
                default -> System.out.println("\nInvalid choice. Please try again.");
            }
        }
    }

    private static void initializeRooms() {
        for (int i = 0; i < rooms.length; i++) {
            rooms[i][0] = String.valueOf(i + 1); //* room is upto 10 */
            rooms[i][1] = "Empty"; //* default room is empty */
        }
    }

    private static void displayMenu() {
        System.out.println("\nWelcome to the Hotel Management System\n");
        System.out.println("1. Check-In (Requires Payment)");
        System.out.println("2. Check-Out");
        System.out.println("3. View Occupancy");
        System.out.println("4. Exit");
        System.out.print("\nEnter your choice: ");
    }

    private static int getUserChoice() {
        int choice = -1;
        while (true) {
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear the newline character
                break;
            } catch (InputMismatchException e) {
                 System.out.println("\nInvalid input. Please enter a number between 1 and 4.");
                scanner.nextLine(); // Clear the invalid input
                displayMenu();
            }
        }
        return choice;
    }

    private static void makePayment() {
        System.out.println("\n--- Payment Summary ---");
        System.out.println("Rate per day with night: ₹" + RATE_PER_DAY_NIGHT);
        System.out.print("Do you want to proceed with the payment ? : (yes/no)");

        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            processPayment();
        } else {
            System.out.println("Payment not made. Returning to main menu.");
        }
    }

    private static void processPayment() {
        System.out.println("Enter the Number of the days with nights :");
        int days_with_nights = scanner.nextInt();
        Double paybleAmount = (double) ((days_with_nights* RATE_PER_DAY_NIGHT));
        System.out.println("\nTotal Payble amount is : ₹" + paybleAmount);
        while (true) {
            try {
                System.out.println("Enter the Amount to Pay:");
                double amount = scanner.nextDouble();
                scanner.nextLine(); // Clear the newline character
                if (paybleAmount == amount) {
                    paymentMade = true;
                    System.out.println("Payment successful! You may now get check-in and generate the token.");
                    break;
                } else {
                    System.out.println("Insufficient amount. Please enter at least ₹" + paybleAmount+ " or more to Generate the token");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
    }

    private static void tokenGenerator(int roomNumber){
          System.out.println("Enter Transction ID : ");
          String Td = scanner.next();
          Random rd = new Random();
          double tokenNumber = Td.charAt(2) + rd.nextInt(100);
          System.out.println("Success!! Your TokenID Generated " + tokenNumber + "\n Please Take care of TokenID Because it's Required for checkout");
          tokenIDsStrorage(tokenNumber, roomNumber);
    }

    private static void tokenIDsStrorage(double tokenNumber, int roomNumber){
        for (int i = 0; i < tokenIDs.length; i++) {
             if(roomNumber == i){
                 tokenIDs[i][0] = String.valueOf(tokenNumber);
             }
        }
    }

    private static void checkIn() {
        System.out.print("\nEnter room number (1-10): ");
        int roomNumber = getRoomNumber();
        if (rooms[roomNumber][1].equals("Empty")) {
            System.out.print("Enter guest name: ");
            String guestName = scanner.nextLine();
            rooms[roomNumber][1] = guestName;
            System.out.println("Check-in successful for guest: " + guestName + ".");
            paymentMade = false; // Reset payment status after check-in
            tokenGenerator(roomNumber);
        } else {
            System.out.println("Sorry, room " + (roomNumber + 1) + " is already occupied.");
        }
    }

    private static void checkOut() {
        System.out.print("\nEnter room number (1-10): ");
        int roomNumber = getRoomNumber();
        System.out.println("Enter the Token Id : ");
        String tokenNumber = scanner.next();
        System.out.println("token Varification in process....");
        Boolean isValidGuest = tokenVerification(tokenNumber, roomNumber);
        if (!rooms[roomNumber][1].equals("Empty") && isValidGuest== true) {
            System.out.println(
                    "Guest " + rooms[roomNumber][1] + " has checked out of room " + rooms[roomNumber][0] + ".");
            rooms[roomNumber][1] = "Empty";
        } else {
            System.out.println("Room " + (roomNumber + 1) + " is already vacant.");
        }
    }

    private static Boolean tokenVerification(String tokenNumber, int roomNumber){
            if(tokenIDs[roomNumber][0].equals(tokenNumber)){
                System.out.println("Success!! tokenID match!! now you may get Exit!!");
                tokenIDs[roomNumber][0] = null;
                return true;
            }
            else{
                System.out.println("Oops!! Your tokenID Doesn't match,Try Again");
                return false;
            }
    }

    private static void viewOccupancy() {
        System.out.println("\nRoom\tStatus");
        for (String[] room : rooms) {
            System.out.println(room[0] + "\t" + room[1]);
        }
    }

    private static int getRoomNumber() {
        int roomNumber = -1;
        while (true) {
            try {
                roomNumber = scanner.nextInt() - 1;
                scanner.nextLine(); // Clear the newline character
                if (roomNumber >= 0 && roomNumber < rooms.length) {
                    break;
                } else {
                    System.out.println("Invalid room number. Please enter a number between 1 and 10.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid room number Bitween (1-10).");
                scanner.nextLine(); // Clear the invalid input
            }
        }
        return roomNumber;
    }

    private static void exitProgram() {
        System.out.println("Thank you for using the Hotel Management System. Goodbye!");
        System.exit(0);
    }
}
