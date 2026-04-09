import java.util.*;

class Portfolio {
    HashMap<String, Integer> holdings = new HashMap<>();
    double balance = 10000;

    void buyStock(Stock s, int q) {
        double cost = s.price * q;
        if (balance >= cost) {
            balance -= cost;
            holdings.put(s.name,
                holdings.getOrDefault(s.name, 0) + q);
            System.out.println("Bought!");
        } else System.out.println("No money!");
    }

    void sellStock(Stock s, int q) {
        int owned = holdings.getOrDefault(s.name, 0);
        if (owned >= q) {
            holdings.put(s.name, owned - q);
            balance += s.price * q;
            System.out.println("Sold!");
        } else System.out.println("Not enough shares!");
    }

    void show() {
        System.out.println("\nPortfolio:");
        for (String k : holdings.keySet())
            System.out.println(k + " : " + holdings.get(k));
        System.out.println("Balance: " + balance);
    }
}