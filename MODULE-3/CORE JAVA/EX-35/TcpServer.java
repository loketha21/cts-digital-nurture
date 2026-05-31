
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TcpServer {
    public static void main(String[] args) {
        System.out.println("Initializing TCP Server Hub on Port 5000...");
        try (ServerSocket serverSocket = new ServerSocket(5000);
             Socket clientSocket = serverSocket.accept();
             BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

            System.out.println("Connection handshake verified from client tunnel.");
            String incomingMsg;
            while ((incomingMsg = in.readLine()) != null) {
                System.out.println("Client payload message received: " + incomingMsg);
                out.println("Echo confirmations receipt acknowledging message: (" + incomingMsg + ")");
                if (incomingMsg.equalsIgnoreCase("exit")) break;
            }
        } catch (Exception e) {
            System.err.println("Server tracking runtime fault line: " + e.getMessage());
        }
    }
}