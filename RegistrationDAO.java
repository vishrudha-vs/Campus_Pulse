import java.sql.*;

public class RegistrationDAO {

    // INSERT REGISTRATION

    public void registerParticipant(int eventId,
                                    Participant participant) {

        String sql = "INSERT INTO registrations "
                + "(event_id, full_name, email, phone, category, "
                + "institution, department, year_of_study, designation) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, eventId);
            ps.setString(2, participant.getName());
            ps.setString(3, participant.getEmail());
            ps.setString(4, participant.getPhone());
            ps.setString(5, participant.getCategory());
            ps.setString(6, participant.getInstitution());
            ps.setString(7, participant.getDepartment());
            ps.setString(8, participant.getYear());
            ps.setString(9, participant.getDesignation());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {

                        System.out.println("\nRegistration Successful!");
                        System.out.println("Registration ID: "
                                + rs.getInt(1));

                    }
                }
            }

        } catch (SQLException e) {

            System.out.println("Registration Failed: " + e.getMessage());

        }
    }


    // CHECK EVENT

    public boolean eventExists(int eventId) {

        String sql = "SELECT event_id FROM events WHERE event_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eventId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
            return false;
        }
    }


    // DISPLAY ALL EVENTS

    public void displayEvents() {

        String sql = "SELECT * FROM events";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nAVAILABLE PROGRAMMES");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("event_id") + ". "
                        + rs.getString("event_name")
                        + " | Date: " + rs.getDate("event_date")
                        + " | Venue: " + rs.getString("venue")
                );
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }


    // VIEW ALL REGISTRATIONS

    public void viewRegistrations() {

        String sql = "SELECT * FROM registrations";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nALL REGISTRATIONS");

            while (rs.next()) {

                System.out.println("--------------------------------");

                System.out.println("ID: "
                        + rs.getInt("registration_id"));

                System.out.println("Event ID: "
                        + rs.getInt("event_id"));

                System.out.println("Name: "
                        + rs.getString("full_name"));

                System.out.println("Email: "
                        + rs.getString("email"));

                System.out.println("Phone: "
                        + rs.getString("phone"));

                System.out.println("Category: "
                        + rs.getString("category"));

                System.out.println("Institution: "
                        + rs.getString("institution"));

                System.out.println("Department: "
                        + rs.getString("department"));

                System.out.println("Year: "
                        + rs.getString("year_of_study"));

                System.out.println("Designation: "
                        + rs.getString("designation"));
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }


    // SEARCH BY CATEGORY

    public void searchByCategory(String category) {

        String sql = "SELECT * FROM registrations WHERE category = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\nSEARCH RESULTS");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println(
                            "ID: " + rs.getInt("registration_id")
                            + " | Name: " + rs.getString("full_name")
                            + " | Email: " + rs.getString("email")
                            + " | Category: " + rs.getString("category")
                    );
                }

                if (!found) {
                    System.out.println("No registrations found.");
                }
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }


    // UPDATE REGISTRATION

    public void updateRegistration(int id,
                                   String email,
                                   String phone) {

        String sql = "UPDATE registrations "
                + "SET email = ?, phone = ? "
                + "WHERE registration_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, phone);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Registration Updated Successfully!");
            } else {
                System.out.println("Registration ID Not Found.");
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }


    // DELETE REGISTRATION

    public void deleteRegistration(int id) {

        String sql = "DELETE FROM registrations "
                + "WHERE registration_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Registration Deleted Successfully!");
            } else {
                System.out.println("Registration ID Not Found.");
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());
        }
    }
}