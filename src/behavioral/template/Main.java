package behavioral.template;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Email Login ===");
        LoginProcess emailLogin = new EmailLogin();
        emailLogin.login("user@example.com", "password123");
        
        System.out.println("\n=== Social Login ===");
        LoginProcess socialLogin = new SocialLogin();
        socialLogin.login("@john_doe", "oauth_token");
        
        System.out.println("\n=== Admin Login ===");
        LoginProcess adminLogin = new AdminLogin();
        adminLogin.login("admin", "admin123");
        
        System.out.println("\n=== Failed Login ===");
        emailLogin.login("", ""); // This will fail validation
    }
}