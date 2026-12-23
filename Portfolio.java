import java.io.Serializable;
import java.util.HashMap;

public class Portfolio implements Serializable {

    private static final long serialVersionUID = 1L;

    private HashMap<String, Integer> holdings =
            new HashMap<>();

    private HashMap<String, Double> investments =
            new HashMap<>();

    private double realizedProfitLoss = 0;

    public void buyStock(
            String symbol, int quantity, double price) {

        holdings.put(
            symbol,
            getQuantity(symbol) + quantity
        );

        investments.put(
            symbol,
            getInvestment(symbol) + quantity * price
        );
    }

    public boolean sellStock(
            String symbol, int quantity, double price) {

        int owned = getQuantity(symbol);

        if (quantity <= 0 || quantity > owned) {
            return false;
        }

        double averagePrice =
                getInvestment(symbol) / owned;

        double costPrice = averagePrice * quantity;

        double sellingValue = price * quantity;

        realizedProfitLoss += sellingValue - costPrice;

        holdings.put(symbol, owned - quantity);

        investments.put(
            symbol,
            getInvestment(symbol) - costPrice
        );

        return true;
    }

    public int getQuantity(String symbol) {
        return holdings.getOrDefault(symbol, 0);
    }

    public double getInvestment(String symbol) {
        return investments.getOrDefault(symbol, 0.0);
    }

    public double getTotalInvestment() {

        double total = 0;

        for (double amount : investments.values()) {
            total += amount;
        }

        return total;
    }

    public double getRealizedProfitLoss() {
        return realizedProfitLoss;
    }

    public HashMap<String, Integer> getHoldings() {
        return holdings;
    }
}