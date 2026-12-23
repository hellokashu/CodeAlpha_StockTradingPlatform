import java.io.Serializable;
import java.util.ArrayList;

public class AppData implements Serializable {

    private static final long serialVersionUID = 1L;

    private User user;
    private Portfolio portfolio;
    private ArrayList<Transaction> transactions;

    public AppData(
            User user,
            Portfolio portfolio,
            ArrayList<Transaction> transactions) {

        this.user = user;
        this.portfolio = portfolio;
        this.transactions = transactions;
    }

    public User getUser() {
        return user;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
}