
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClientDemo {
    public static void main(String[] args) {
        HttpClient client = HttpClient.newHttpClient();
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.github.com/zen"))
                .header("User-Agent", "Java11HttpClientDemo")
                .GET()
                .build();

        try {
            System.out.println("Dispatching async HTTP request tracking thread...");
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Response status tracking metrics: " + response.statusCode());
            System.out.println("Response text content payloads:\n" + response.body());
        } catch (Exception e) {
            System.err.println("Failed network transmission operations: " + e.getMessage());
        }
    }
}