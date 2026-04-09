import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AuthSystem auth = new AuthSystem();
        User user = null;
        Portfolio portfolio = new Portfolio();

        HashMap<String, Stock> market = new HashMap<>();
        market.put("TCS", new Stock("TCS", 3500));
        market.put("INFY", new Stock("INFY", 1500));
        market.put("RELIANCE", new Stock("RELIANCE", 2500));

        while (user == null) {
            System.out.println("\n1.Register 2.Login");
            int ch = sc.nextInt();

            System.out.print("Username: ");
            String u = sc.next();
            System.out.print("Password: ");
            String p = sc.next();

            if (ch == 1) auth.register(u, p);
            else user = auth.login(u, p);
        }

        while (true) {
            System.out.println("\n1.Market 2.Buy 3.Sell 4.Portfolio 5.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    for (Stock s : market.values())
                        System.out.println(s.name + " : " + s.price);
                    break;

                case 2:
                    System.out.print("Stock: ");
                    String b = sc.next();
                    System.out.print("Qty: ");
                    int bq = sc.nextInt();
                    if (market.containsKey(b))
                        portfolio.buyStock(market.get(b), bq);
                    break;

                case 3:
                    System.out.print("Stock: ");
                    String s = sc.next();
                    System.out.print("Qty: ");
                    int sq = sc.nextInt();
                    if (market.containsKey(s))
                        portfolio.sellStock(market.get(s), sq);
                    break;

                case 4:
                    portfolio.show();
                    break;

                case 5:
                    return;
            }
        }
    }
}