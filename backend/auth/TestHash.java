import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class TestHash {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        String hash = "$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG";
        String password = "admin123";
        
        boolean matches = encoder.matches(password, hash);
        System.out.println("Hash: " + hash);
        System.out.println("Password: " + password);
        System.out.println("Matches: " + matches);
        
        // Générer un nouveau hash
        String newHash = encoder.encode(password);
        System.out.println("New hash: " + newHash);
        
        // Vérifier le nouveau hash
        boolean newMatches = encoder.matches(password, newHash);
        System.out.println("New hash matches: " + newMatches);
    }
}
