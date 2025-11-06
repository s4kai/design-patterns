package behavioral.template;

public class SocialLogin extends LoginProcess {
    
    @Override
    protected boolean authenticate(String username, String password) {
        System.out.println("Authenticating with social media: " + username);
        // Simulate OAuth authentication
        return username.startsWith("@") && password.equals("oauth_token");
    }
    
    @Override
    protected void setupUserSession() {
        System.out.println("Setting up social media user session");
        System.out.println("Fetching profile data from social platform");
    }
    
    @Override
    protected void redirectToHomePage() {
        System.out.println("Redirecting to social feed");
    }
}