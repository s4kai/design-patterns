package behavioral.template;

public class AdminLogin extends LoginProcess {
    
    @Override
    protected boolean authenticate(String username, String password) {
        System.out.println("Authenticating admin user: " + username);
        // Simulate admin authentication with additional security
        return username.equals("admin") && password.equals("admin123") && 
               performSecurityCheck();
    }
    
    private boolean performSecurityCheck() {
        System.out.println("Performing additional security checks...");
        return true; // Simulate security validation
    }
    
    @Override
    protected void setupUserSession() {
        System.out.println("Setting up admin session with elevated privileges");
        System.out.println("Loading admin tools and permissions");
    }
    
    @Override
    protected void redirectToHomePage() {
        System.out.println("Redirecting to admin panel");
    }
}