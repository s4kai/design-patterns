package behavioral.template;

public class EmailLogin extends LoginProcess {
    
    @Override
    protected boolean authenticate(String username, String password) {
        System.out.println("Authenticating with email: " + username);
        // Simulate email authentication
        return username.contains("@") && password.length() >= 6;
    }
    
    @Override
    protected void setupUserSession() {
        System.out.println("Setting up email user session");
        System.out.println("Loading user preferences from database");
    }
    
    @Override
    protected void redirectToHomePage() {
        System.out.println("Redirecting to dashboard");
    }
}