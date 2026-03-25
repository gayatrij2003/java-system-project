import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        System.out.println("🚀 Jenkins Java Project Running...");

        // Date & Time
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("Current Time: " + now.format(format));

        // User
        String user = System.getProperty("user.name");
        System.out.println("System User: " + user);

        // OS Info
        String os = System.getProperty("os.name");
        System.out.println("Operating System: " + os);

        // Simple Logic
        int a = 15;
        int b = 25;
        System.out.println("Sum: " + (a + b));

        System.out.println("✅ Build Successful via Jenkins!");
    }
}
