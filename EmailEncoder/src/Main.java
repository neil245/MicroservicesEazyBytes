import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class Main {
    public static void main(String[] args) {
        String email = "indranilghoshal5@gmail.com";
        String encodedEmail = Main.emailEncoder(email);
        System.out.println(encodedEmail);
    }

    public static String emailEncoder(String email) {
        String encodedEmail = Base64.getEncoder().encodeToString(email.getBytes(StandardCharsets.UTF_8));
        return encodedEmail;

    }
}