
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class TcpClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner consoleScanner = new Scanner(System.in)) {

            System.out.println("Established connection link to Server node. Enter messages below:");
            while (true) {
                System.out.print("Client message text: ");
                String input = consoleScanner.nextLine();
                out.println(input);
                
                String systemResponse = in.readLine();
                System.out.println("Server Node response: " + systemResponse);
                
                if (input.equalsIgnoreCase("exit")) break;
            }
        } catch (Exception e) {
            System.err.println("Client socket processing error found: " + e.getMessage());
        }
    }
}