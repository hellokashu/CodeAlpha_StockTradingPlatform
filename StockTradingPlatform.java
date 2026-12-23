import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class StockTradingPlatform extends JFrame {

    private ArrayList<Stock> stocks = new ArrayList<>();

    private ArrayList<Transaction> transactions =
            new ArrayList<>();

    private User user;
private Portfolio portfolio;

    private DefaultTableModel marketModel;
    private DefaultTableModel portfolioModel;
    private DefaultTableModel transactionModel;

    private JTable marketTable;

    private JLabel balanceLabel;
    private JLabel investmentLabel;
    private JLabel portfolioValueLabel;
    private JLabel profitLossLabel;
    private JLabel realizedLabel;
    private JLabel returnLabel;

  public StockTradingPlatform() {

    setTitle("Stock Trading Platform");

    setSize(1150, 750);

    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

    setLocationRelativeTo(null);

    initializeStocks();

    loadSavedData();

    createGUI();

    updateAll();

    // Save data when application closes
    addWindowListener(new java.awt.event.WindowAdapter() {

        @Override
        public void windowClosing(java.awt.event.WindowEvent e) {

            saveCurrentData();

            dispose();
        }
    });
setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

addWindowListener(new java.awt.event.WindowAdapter() {
    @Override
    public void windowClosing(java.awt.event.WindowEvent e) {
        saveCurrentData();
        dispose();
    }
});
    setVisible(true);
}
private void loadSavedData() {

    AppData data = DataManager.loadData();

    if (data != null) {

        user = data.getUser();

        portfolio = data.getPortfolio();

        transactions = data.getTransactions();

    } else {

        user = new User("Investor", 100000);

        portfolio = new Portfolio();

        transactions = new ArrayList<>();

    }
}
private void saveCurrentData() {

    AppData data = new AppData(
            user,
            portfolio,
            transactions
    );

    DataManager.saveData(data);
}
    // INITIALIZE STOCKS
    private void initializeStocks() {

        stocks.add(new Stock(
                "RELIANCE", "Reliance Industries", 1450));

        stocks.add(new Stock(
                "TCS", "Tata Consultancy Services", 3200));

        stocks.add(new Stock(
                "INFY", "Infosys Limited", 1500));

        stocks.add(new Stock(
                "HDFCBANK", "HDFC Bank", 1700));

        stocks.add(new Stock(
                "ICICIBANK", "ICICI Bank", 1250));

        stocks.add(new Stock(
                "WIPRO", "Wipro Limited", 450));

        stocks.add(new Stock(
                "ITC", "ITC Limited", 420));

        stocks.add(new Stock(
                "SBIN", "State Bank of India", 800));
    }

    // CREATE GUI
    private void createGUI() {

        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(new Color(25, 35, 55));

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 25, 20, 25
                )
        );

        JLabel title = new JLabel(
                "STOCK TRADING PLATFORM"
        );

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("Arial", Font.BOLD, 25)
        );

        balanceLabel = new JLabel();

        balanceLabel.setForeground(Color.WHITE);

        balanceLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        header.add(title, BorderLayout.WEST);

        header.add(balanceLabel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // TABS
        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Market", createMarketPanel());

        tabs.addTab("My Portfolio", createPortfolioPanel());

        tabs.addTab("Performance", createPerformancePanel());

        tabs.addTab("Transactions", createTransactionPanel());

        add(tabs, BorderLayout.CENTER);
    }

    // MARKET PANEL
   private JPanel createMarketPanel() {

    JPanel panel = new JPanel(new BorderLayout(10, 10));

    panel.setBorder(
        BorderFactory.createEmptyBorder(20, 20, 20, 20)
    );

    String[] columns = {
        "Symbol",
        "Company Name",
        "Price (Rs.)",
        "Previous Price"
    };

    marketModel = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    marketTable = new JTable(marketModel);

    styleTable(marketTable);

    marketTable.setSelectionMode(
        ListSelectionModel.SINGLE_SELECTION
    );

    JScrollPane scrollPane = new JScrollPane(marketTable);

    JLabel heading = new JLabel("Available Stocks");

    heading.setFont(
        new Font("Arial", Font.BOLD, 21)
    );

    JButton buyButton = new JButton("BUY STOCK");
    JButton sellButton = new JButton("SELL STOCK");
    JButton refreshButton = new JButton("REFRESH MARKET");

    buyButton.setBackground(new Color(30, 150, 90));
    buyButton.setForeground(Color.WHITE);

    sellButton.setBackground(new Color(200, 60, 60));
    sellButton.setForeground(Color.WHITE);

    buyButton.setFont(new Font("Arial", Font.BOLD, 13));
    sellButton.setFont(new Font("Arial", Font.BOLD, 13));

    // BUY BUTTON EVENT
    buyButton.addActionListener(e -> {
        buyStock();
    });

    // SELL BUTTON EVENT
    sellButton.addActionListener(e -> {
        sellStock();
    });

    // REFRESH BUTTON EVENT
    refreshButton.addActionListener(e -> {
        refreshMarket();
    });

    JPanel buttons = new JPanel(
        new FlowLayout(FlowLayout.CENTER, 20, 10)
    );

    buttons.add(buyButton);
    buttons.add(sellButton);
    buttons.add(refreshButton);

    panel.add(heading, BorderLayout.NORTH);
    panel.add(scrollPane, BorderLayout.CENTER);
    panel.add(buttons, BorderLayout.SOUTH);

    return panel;
}

    // PORTFOLIO PANEL
    private JPanel createPortfolioPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {
                "Symbol",
                "Company",
                "Quantity",
                "Average Buy Price",
                "Current Price",
                "Investment",
                "Current Value",
                "Profit/Loss"
        };

        portfolioModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(portfolioModel);

        styleTable(table);

        panel.add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        return panel;
    }

    // PERFORMANCE PANEL
    private JPanel createPerformancePanel() {

        JPanel panel = new JPanel(new GridLayout(2, 3, 20, 20));

        panel.setBackground(new Color(240, 243, 248));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        30, 30, 30, 30
                )
        );

        investmentLabel = new JLabel("Rs. 0.00");

        portfolioValueLabel = new JLabel("Rs. 0.00");

        profitLossLabel = new JLabel("Rs. 0.00");

        realizedLabel = new JLabel("Rs. 0.00");

        returnLabel = new JLabel("0.00%");

        panel.add(createCard(
                "TOTAL INVESTMENT", investmentLabel));

        panel.add(createCard(
                "PORTFOLIO VALUE", portfolioValueLabel));

        panel.add(createCard(
                "UNREALIZED PROFIT / LOSS", profitLossLabel));

        panel.add(createCard(
                "REALIZED PROFIT / LOSS", realizedLabel));

        panel.add(createCard(
                "PORTFOLIO RETURN", returnLabel));

        panel.add(createCard(
                "AVAILABLE CASH",
                createCashLabel()));

        return panel;
    }

    // CASH LABEL
    private JLabel createCashLabel() {

        JLabel label = new JLabel("Rs. 100000.00");

        label.setFont(
                new Font("Arial", Font.BOLD, 21)
        );

        return label;
    }

    // PERFORMANCE CARD
    private JPanel createCard(String title, JLabel value) {

        JPanel card = new JPanel(new GridLayout(2, 1));

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 215, 225)
                        ),
                        BorderFactory.createEmptyBorder(
                                20, 15, 20, 15
                        )
                )
        );

        JLabel heading = new JLabel(title);

        heading.setForeground(Color.GRAY);

        heading.setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        value.setFont(
                new Font("Arial", Font.BOLD, 21)
        );

        card.add(heading);

        card.add(value);

        return card;
    }

    // TRANSACTION PANEL
    private JPanel createTransactionPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {
                "Transaction Details"
        };

        transactionModel = new DefaultTableModel(columns, 0);

        JTable table = new JTable(transactionModel);

        styleTable(table);

        panel.add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        return panel;
    }

    // TABLE DESIGN
    private void styleTable(JTable table) {

        table.setRowHeight(35);

        table.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
    }

    // LOAD MARKET
    private void loadMarketData() {

        marketModel.setRowCount(0);

        for (Stock stock : stocks) {

            marketModel.addRow(new Object[] {

                    stock.getSymbol(),

                    stock.getCompanyName(),

                    String.format("%.2f", stock.getPrice()),

                    String.format("%.2f", stock.getPreviousPrice())
            });
        }
    }

    // BUY STOCK
    private void buyStock() {

        int row = marketTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this, "Please select a stock!"
            );

            return;
        }

        String symbol = marketModel.getValueAt(row, 0).toString();

        Stock stock = findStock(symbol);

        String input = JOptionPane.showInputDialog(
                this, "Enter quantity to buy:"
        );

        if (input == null) return;

        try {

            int quantity = Integer.parseInt(input);

            if (quantity <= 0) {

                JOptionPane.showMessageDialog(
                        this, "Quantity must be positive!"
                );

                return;
            }

            double total = stock.getPrice() * quantity;

            if (!user.deductBalance(total)) {

                JOptionPane.showMessageDialog(
                        this, "Insufficient Balance!"
                );

                return;
            }

            portfolio.buyStock(
                    symbol, quantity, stock.getPrice()
            );

            transactions.add(
                    new Transaction(
                            "BUY", symbol,
                            quantity, stock.getPrice()
                    )
            );

            updateAll();
                  saveCurrentData();
            JOptionPane.showMessageDialog(
                    this,
                    "Stock Purchased Successfully!\n"
                            + "Symbol: " + symbol
                            + "\nQuantity: " + quantity
                            + "\nTotal: Rs. "
                            + String.format("%.2f", total)
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid whole number!"
            );
        }
    }

    // SELL STOCK
    private void sellStock() {

        int row = marketTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this, "Please select a stock!"
            );

            return;
        }

        String symbol = marketModel.getValueAt(row, 0).toString();

        Stock stock = findStock(symbol);

        int owned = portfolio.getQuantity(symbol);

        if (owned == 0) {

            JOptionPane.showMessageDialog(
                    this, "You do not own this stock!"
            );

            return;
        }

        String input = JOptionPane.showInputDialog(
                this,
                "You own " + owned
                        + " shares.\nEnter quantity to sell:"
        );

        if (input == null) return;

        try {

            int quantity = Integer.parseInt(input);

            if (quantity <= 0 || quantity > owned) {

                JOptionPane.showMessageDialog(
                        this, "Invalid selling quantity!"
                );

                return;
            }

            double price = stock.getPrice();

            double total = price * quantity;

            if (portfolio.sellStock(
                    symbol, quantity, price)) {

                user.addBalance(total);

                transactions.add(
                        new Transaction(
                                "SELL", symbol,
                                quantity, price
                        )
                );

                updateAll();
                saveCurrentData();
                JOptionPane.showMessageDialog(
                        this,
                        "Stock Sold Successfully!\n"
                                + "Symbol: " + symbol
                                + "\nQuantity: " + quantity
                                + "\nReceived: Rs. "
                                + String.format("%.2f", total)
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid whole number!"
            );
        }
    }

    // FIND STOCK
    private Stock findStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equals(symbol)) {
                return stock;
            }
        }

        return null;
    }

    // UPDATE PORTFOLIO
    private void updatePortfolio() {

        portfolioModel.setRowCount(0);

        for (String symbol : portfolio.getHoldings().keySet()) {

            int quantity = portfolio.getQuantity(symbol);

            if (quantity <= 0) continue;

            Stock stock = findStock(symbol);

            if (stock == null) continue;

            double investment =
                    portfolio.getInvestment(symbol);

            double currentValue =
                    quantity * stock.getPrice();

            double averagePrice =
                    investment / quantity;

            double profit =
                    currentValue - investment;

            portfolioModel.addRow(new Object[] {

                    symbol,

                    stock.getCompanyName(),

                    quantity,

                    String.format("%.2f", averagePrice),

                    String.format("%.2f", stock.getPrice()),

                    String.format("%.2f", investment),

                    String.format("%.2f", currentValue),

                    String.format("%.2f", profit)
            });
        }
    }

    // UPDATE TRANSACTIONS
    private void updateTransactions() {

        transactionModel.setRowCount(0);

        for (Transaction transaction : transactions) {

            transactionModel.addRow(new Object[] {
                    transaction.getDetails()
            });
        }
    }

    // UPDATE BALANCE
    private void updateBalance() {

        balanceLabel.setText(
                "Available Cash: Rs. "
                        + String.format("%.2f", user.getBalance())
        );
    }

    // PERFORMANCE CALCULATION
    private void updatePerformance() {

        double investment =
                portfolio.getTotalInvestment();

        double currentValue = 0;

        for (String symbol : portfolio.getHoldings().keySet()) {

            Stock stock = findStock(symbol);

            if (stock != null) {

                int quantity = portfolio.getQuantity(symbol);

                currentValue += quantity * stock.getPrice();
            }
        }

        double unrealizedProfit =
                currentValue - investment;

        double realizedProfit =
                portfolio.getRealizedProfitLoss();

        double returnPercentage = investment > 0
                ? (unrealizedProfit / investment) * 100
                : 0;

        investmentLabel.setText(
                String.format("Rs. %.2f", investment)
        );

        portfolioValueLabel.setText(
                String.format("Rs. %.2f", currentValue)
        );

        profitLossLabel.setText(
                String.format("Rs. %.2f", unrealizedProfit)
        );

        realizedLabel.setText(
                String.format("Rs. %.2f", realizedProfit)
        );

        returnLabel.setText(
                String.format("%.2f%%", returnPercentage)
        );

        profitLossLabel.setForeground(
                unrealizedProfit >= 0
                        ? new Color(0, 150, 80)
                        : Color.RED
        );

        realizedLabel.setForeground(
                realizedProfit >= 0
                        ? new Color(0, 150, 80)
                        : Color.RED
        );
    }

    // UPDATE EVERYTHING
    private void updateAll() {

        loadMarketData();

        updateBalance();

        updatePortfolio();

        updateTransactions();

        updatePerformance();
    }

    // SIMULATE MARKET REFRESH
    private void refreshMarket() {

        Random random = new Random();

        for (Stock stock : stocks) {

            double change =
                    (random.nextDouble() * 4) - 2;

            double newPrice =
                    stock.getPrice()
                    * (1 + change / 100);

            stock.setPrice(newPrice);
        }

        updateAll();

        JOptionPane.showMessageDialog(
                this,
                "Market prices updated successfully!"
        );
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new StockTradingPlatform();

        });
    }
}