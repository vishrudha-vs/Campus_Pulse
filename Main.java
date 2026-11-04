import java.util.Scanner;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static RegistrationDAO dao = new RegistrationDAO();


    // INPUT HELPER

    public static String input(String message) {

        System.out.print(message);

        return sc.nextLine().trim();
    }


    // REGISTRATION PROCESS

    public static void register() {

        dao.displayEvents();

        int eventId;

        try {

            eventId = Integer.parseInt(
                    input("\nEnter Event ID: "));

        } catch (NumberFormatException e) {

            System.out.println("Invalid Event ID.");
            return;
        }

        if (!dao.eventExists(eventId)) {

            System.out.println("Invalid Event ID.");
            return;
        }


        System.out.println("\nSELECT PARTICIPANT CATEGORY");

        System.out.println("1. REC Student");
        System.out.println("2. REC Faculty/Staff");
        System.out.println("3. Other College Student");
        System.out.println("4. Other Sector/Professional");
        System.out.println("5. General Audience");

        int choice;

        try {

            choice = Integer.parseInt(
                    input("\nEnter Category: "));

        } catch (NumberFormatException e) {

            System.out.println("Invalid Category.");
            return;
        }


        String name = input("Enter Full Name: ");

        String email = input("Enter Email: ");

        String phone = input("Enter Mobile Number: ");


        if (name.isEmpty() || email.isEmpty()
                || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
                || !phone.matches("[0-9]{10,15}")) {

            System.out.println("Invalid name, email or phone number.");
            return;
        }


        Participant participant;


        switch (choice) {

            case 1:

                String recDept = input("Enter Department: ");

                String recYear = input("Enter Year of Study: ");

                participant = new RECStudent(
                        name, email, phone,
                        recDept, recYear);

                break;


            case 2:

                String staffDept = input("Enter Department: ");

                String staffDesignation =
                        input("Enter Designation: ");

                participant = new RECStaff(
                        name, email, phone,
                        staffDept, staffDesignation);

                break;


            case 3:

                String college = input("Enter College Name: ");

                String dept = input("Enter Department: ");

                String year = input("Enter Year of Study: ");

                participant = new OtherCollegeStudent(
                        name, email, phone,
                        college, dept, year);

                break;


            case 4:

                String company = input("Enter Company/Organization: ");

                String designation =
                        input("Enter Designation: ");

                participant = new Professional(
                        name, email, phone,
                        company, designation);

                break;


            case 5:

                participant = new Audience(
                        name, email, phone);

                break;


            default:

                System.out.println("Invalid Category.");
                return;
        }


        dao.registerParticipant(eventId, participant);

    }


    // MAIN MENU

    public static void main(String[] args) {

        // Test database connection

        try (Connection con = DBConnection.getConnection()) {

            System.out.println("\nDatabase Connected Successfully!");

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            System.out.println(e.getMessage());

            return;
        }


        while (true) {

            System.out.println("\n==================================");
            System.out.println("          CAMPUSPULSE");
            System.out.println("  Event Registration Management");
            System.out.println("==================================");

            System.out.println("1. Register for a Programme");
            System.out.println("2. View All Registrations");
            System.out.println("3. Search by Participant Category");
            System.out.println("4. Update Registration");
            System.out.println("5. Delete Registration");
            System.out.println("6. View Available Programmes");
            System.out.println("7. Exit");

            String choice = input("\nEnter Your Choice: ");

            switch (choice) {

                case "1":

                    register();
                    break;


                case "2":

                    dao.viewRegistrations();
                    break;


                case "3":

                    System.out.println("\nSELECT CATEGORY");

                    System.out.println("1. REC Student");
                    System.out.println("2. REC Faculty/Staff");
                    System.out.println("3. Other College Student");
                    System.out.println("4. Other Sector/Professional");
                    System.out.println("5. General Audience");

                    String categoryChoice =
                            input("Enter Choice: ");

                    String category;

                    switch (categoryChoice) {

                        case "1":
                            category = "REC Student";
                            break;

                        case "2":
                            category = "REC Faculty/Staff";
                            break;

                        case "3":
                            category = "Other College Student";
                            break;

                        case "4":
                            category = "Other Sector/Professional";
                            break;

                        case "5":
                            category = "General Audience";
                            break;

                        default:
                            System.out.println("Invalid Category.");
                            continue;
                    }

                    dao.searchByCategory(category);
                    break;


                case "4":

                    try {

                        int id = Integer.parseInt(
                                input("Enter Registration ID: "));

                        String email = input("Enter New Email: ");

                        String phone = input("Enter New Phone: ");

                        if (!email.matches(
                                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
                                || !phone.matches("[0-9]{10,15}")) {

                            System.out.println("Invalid email or phone.");
                            break;
                        }

                        dao.updateRegistration(id, email, phone);

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid Registration ID.");
                    }

                    break;


                case "5":

                    try {

                        int id = Integer.parseInt(
                                input("Enter Registration ID: "));

                        dao.deleteRegistration(id);

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid Registration ID.");
                    }

                    break;


                case "6":

                    dao.displayEvents();
                    break;


                case "7":

                    System.out.println("Thank You for Using CampusPulse!");

                    sc.close();

                    return;


                default:

                    System.out.println("Invalid Choice. Try Again.");
            }
        }
    }
}