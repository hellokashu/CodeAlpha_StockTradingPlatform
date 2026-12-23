import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction implements Serializable {

    private static final long serialVersionUID = 1L;

    private String type;
    private String symbol;
    private int quantity;
    private double price;
    private LocalDateTime date;

    public Transaction(
            String type,
            String symbol,
            int quantity,
            double price) {

        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;

        this.date = LocalDateTime.now();
    }

    public String getDetails() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd-MM-yyyy HH:mm:ss"
                );

        return date.format(formatter)
                + " | " + type
                + " | " + symbol
                + " | " + quantity
                + " | Rs. " + String.format("%.2f", price)
                + " | Total: Rs. "
                + String.format("%.2f", price * quantity);
    }
}