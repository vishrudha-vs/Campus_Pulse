import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class WebServer {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0);

        server.createContext("/api/register", exchange -> {

            if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) {
                sendResponse(exchange, 405, "Method Not Allowed");
                return;
            }

            try {
                String body = new String(
                        exchange.getRequestBody().readAllBytes(),
                        StandardCharsets.UTF_8);

                Map<String, String> data = new HashMap<>();

                for (String pair : body.split("&")) {
                    String[] parts = pair.split("=", 2);

                    if (parts.length == 2) {
                        data.put(
                                URLDecoder.decode(parts[0], StandardCharsets.UTF_8),
                                URLDecoder.decode(parts[1], StandardCharsets.UTF_8)
                        );
                    }
                }

                String eventName = data.get("event");
                String category = data.get("category");

                int eventId;

                switch (eventName) {
                    case "AI and GenAI Workshop":
                        eventId = 1;
                        break;
                    case "Technical Symposium":
                        eventId = 2;
                        break;
                    case "Coding Competition":
                        eventId = 3;
                        break;
                    default:
                        sendResponse(exchange, 400, "Invalid event");
                        return;
                }

                String name = data.getOrDefault("name", "");
                String email = data.getOrDefault("email", "");
                String phone = data.getOrDefault("phone", "");
                String institution = data.getOrDefault("institution", "");
                String department = data.getOrDefault("department", "");
                String year = data.getOrDefault("year", "");
                String designation = data.getOrDefault("designation", "");

                if (name.isBlank() || email.isBlank()
                        || phone.isBlank() || category == null) {
                    sendResponse(exchange, 400, "Please fill all required fields.");
                    return;
                }

                Participant participant;

                switch (category) {

                    case "REC Student":
                        participant = new RECStudent(
                                name, email, phone, department, year);
                        break;

                    case "REC Faculty/Staff":
                        participant = new RECStaff(
                                name, email, phone, department, designation);
                        break;

                    case "Other College Student":
                        participant = new OtherCollegeStudent(
                                name, email, phone, institution,
                                department, year);
                        break;

                    case "Other Sector/Professional":
                        participant = new Professional(
                                name, email, phone, institution, designation);
                        break;

                    case "General Audience":
                        participant = new Audience(name, email, phone);
                        break;

                    default:
                        sendResponse(exchange, 400, "Invalid participant category");
                        return;
                }

                RegistrationDAO dao = new RegistrationDAO();

                if (!dao.eventExists(eventId)) {
                    sendResponse(exchange, 400, "Selected event does not exist.");
                    return;
                }

                dao.registerParticipant(eventId, participant);

                sendResponse(exchange, 200,
                        "Registration submitted! Check your registration in CampusPulse.");

            } catch (Exception e) {
                e.printStackTrace();
                sendResponse(exchange, 500, "Registration failed. Please try again.");
            }
        });

        server.createContext("/", exchange -> {
            String response = "CampusPulse Java Server is Running!";
            sendResponse(exchange, 200, response);
        });

        server.start();

        System.out.println("==================================");
        System.out.println("CampusPulse Web Server Started!");
        System.out.println("Open http://localhost:8080");
        System.out.println("==================================");
    }

    private static void sendResponse(
            HttpExchange exchange, int status, String response)
            throws IOException {

        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type", "text/plain; charset=UTF-8");

        exchange.getResponseHeaders().set(
                "Access-Control-Allow-Origin", "*");

        exchange.getResponseHeaders().set(
                "Access-Control-Allow-Methods", "POST, GET, OPTIONS");

        exchange.getResponseHeaders().set(
                "Access-Control-Allow-Headers", "Content-Type");

        exchange.sendResponseHeaders(status, bytes.length);

        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}