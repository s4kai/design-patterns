package behavioral.chains;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        
        System.out.println("=== SISTEMA DE DESCONTOS ===\n");
        
        System.out.println("Cliente comum, 5 itens:");
        cart.checkout(1000.0, "REGULAR", 5);
        
        System.out.println("Cliente VIP, 3 itens:");
        cart.checkout(1000.0, "VIP", 3);
        
        System.out.println("Cliente comum, 15 itens:");
        cart.checkout(1000.0, "REGULAR", 15);
        
        System.out.println("Cliente VIP, 12 itens (todos os descontos):");
        cart.checkout(1000.0, "VIP", 12);
    }
}