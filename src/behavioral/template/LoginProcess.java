package behavioral.template;

// Abstract class defining the template method
public abstract class LoginProcess {
    
    // Template Method - defines the general algorithm
    public final void login(String username, String password) {
        if (!validateInput(username, password)) {
            return;
        }
        
        if (!authenticate(username, password)) {
            return;
        }
        
        setupUserSession();
        redirectToHomePage();
    }
    
    // Common method for all login types
    private boolean validateInput(String username, String password) {
        System.out.println("Validating input...");
        return username != null && !username.isEmpty() && 
               password != null && !password.isEmpty();
    }
    
    // Abstract methods to be implemented by subclasses
    protected abstract boolean authenticate(String username, String password);
    protected abstract void setupUserSession();
    protected abstract void redirectToHomePage();
}