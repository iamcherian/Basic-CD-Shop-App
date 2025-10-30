import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class CDShopApp extends JFrame {
    private Connection connection;
    private JTextField customerNameField;
    private JTextField customerEmailField;
    private JTextField movieTitleField;
    private JTextField moviePriceField;
    private JTextField retailerNameField;
    private JTextField retailerAddressField;
    private JComboBox<String> customerComboBox;
    private JComboBox<String> movieComboBox;
    private JComboBox<String> retailerComboBox;
    private JTextArea transactionDetailsArea;

    public CDShopApp() {
        setTitle("CD Shop Management");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdshop", "root", "1234");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        initializeUIComponents();
    }

    private void initializeUIComponents() {
        JTabbedPane tabbedPane = new JTabbedPane();

        // Customer Tab
        JPanel customerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        customerNameField = new JTextField(20);
        customerEmailField = new JTextField(20);
        JButton addCustomerButton = new JButton("Add Customer");
        addCustomerButton.addActionListener(e -> addCustomer());

        gbc.gridx = 0;
        gbc.gridy = 0;
        customerPanel.add(new JLabel("Customer Name:"), gbc);
        gbc.gridx = 1;
        customerPanel.add(customerNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        customerPanel.add(new JLabel("Customer Email:"), gbc);
        gbc.gridx = 1;
        customerPanel.add(customerEmailField, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        customerPanel.add(addCustomerButton, gbc);
        tabbedPane.addTab("Customers", customerPanel);

        // Movie Tab
        JPanel moviePanel = new JPanel(new GridBagLayout());
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        movieTitleField = new JTextField(20);
        moviePriceField = new JTextField(10);
        JButton addMovieButton = new JButton("Add Movie");
        addMovieButton.addActionListener(e -> addMovie());

        gbc.gridx = 0;
        gbc.gridy = 0;
        moviePanel.add(new JLabel("Movie Title:"), gbc);
        gbc.gridx = 1;
        moviePanel.add(movieTitleField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        moviePanel.add(new JLabel("Movie Price:"), gbc);
        gbc.gridx = 1;
        moviePanel.add(moviePriceField, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        moviePanel.add(addMovieButton, gbc);
        tabbedPane.addTab("Movies", moviePanel);

        // Retailer Tab
        JPanel retailerPanel = new JPanel(new GridBagLayout());
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        retailerNameField = new JTextField(20);
        retailerAddressField = new JTextField(20);
        JButton addRetailerButton = new JButton("Add Retailer");
        addRetailerButton.addActionListener(e -> addRetailer());

        gbc.gridx = 0;
        gbc.gridy = 0;
        retailerPanel.add(new JLabel("Retailer Name:"), gbc);
        gbc.gridx = 1;
        retailerPanel.add(retailerNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        retailerPanel.add(new JLabel("Retailer Address:"), gbc);
        gbc.gridx = 1;
        retailerPanel.add(retailerAddressField, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        retailerPanel.add(addRetailerButton, gbc);
        tabbedPane.addTab("Retailers", retailerPanel);

        // Transactions Tab
        JPanel transactionPanel = new JPanel(new GridBagLayout());
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        customerComboBox = new JComboBox<>();
        movieComboBox = new JComboBox<>();
        retailerComboBox = new JComboBox<>();
        JButton addTransactionButton = new JButton("Add Transaction");
        addTransactionButton.addActionListener(e -> addTransaction());

        JButton viewTransactionsButton = new JButton("View Transactions");
        viewTransactionsButton.addActionListener(e -> openTransactionDisplayWindow());

        gbc.gridx = 0;
        gbc.gridy = 0;
        transactionPanel.add(new JLabel("Select Customer:"), gbc);
        gbc.gridx = 1;
        transactionPanel.add(customerComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        transactionPanel.add(new JLabel("Select Movie:"), gbc);
        gbc.gridx = 1;
        transactionPanel.add(movieComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        transactionPanel.add(new JLabel("Select Retailer:"), gbc);
        gbc.gridx = 1;
        transactionPanel.add(retailerComboBox, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        transactionPanel.add(addTransactionButton, gbc);
        gbc.gridy = 4;
        transactionPanel.add(viewTransactionsButton, gbc);
        tabbedPane.addTab("Transactions", transactionPanel);

    
        add(tabbedPane, BorderLayout.CENTER);

        populateComboBoxes();
    }

    private void addCustomer() {
        String name = customerNameField.getText();
        String email = customerEmailField.getText();

        String sql = "INSERT INTO customer (name, email) VALUES (?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Customer added successfully.");
            customerNameField.setText("");
            customerEmailField.setText("");
            populateComboBoxes();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error adding customer: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addMovie() {
        String title = movieTitleField.getText();
        String price = moviePriceField.getText();

        String sql = "INSERT INTO movie (name, price) VALUES (?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setBigDecimal(2, new java.math.BigDecimal(price));
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Movie added successfully.");
            movieTitleField.setText("");
            moviePriceField.setText("");
            populateComboBoxes();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error adding movie: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addRetailer() {
        String name = retailerNameField.getText();
        String address = retailerAddressField.getText();

        String sql = "INSERT INTO retailer (name, address) VALUES (?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, address);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Retailer added successfully.");
            retailerNameField.setText("");
            retailerAddressField.setText("");
            populateComboBoxes();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error adding retailer: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addTransaction() {
        int customerId = getIdFromComboBox((String) customerComboBox.getSelectedItem());
        int movieId = getIdFromComboBox((String) movieComboBox.getSelectedItem());
        int retailerId = getIdFromComboBox((String) retailerComboBox.getSelectedItem());

        String sql = "INSERT INTO transaction (customer_id, movie_id, retailer_id) VALUES (?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, customerId);
            pstmt.setInt(2, movieId);
            pstmt.setInt(3, retailerId);
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Transaction added successfully.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error adding transaction: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openTransactionDisplayWindow() {
        TransactionDisplayWindow transactionDisplayWindow = new TransactionDisplayWindow(connection);
        transactionDisplayWindow.setVisible(true);
    }

    private void populateComboBoxes() {
        populateComboBox("customer", customerComboBox);
        populateComboBox("movie", movieComboBox);
        populateComboBox("retailer", retailerComboBox);
    }

    private void populateComboBox(String table, JComboBox<String> comboBox) {
        comboBox.removeAllItems();
        String sql = "SELECT id, name FROM " + table;

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String item = rs.getInt("id") + " - " + rs.getString("name");
                comboBox.addItem(item);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error populating combo box for table: " + table + "\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int getIdFromComboBox(String selectedItem) {
        return Integer.parseInt(selectedItem.split(" - ")[0]); 
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CDShopApp app = new CDShopApp();
            app.setVisible(true);
        });
    }
}

class TransactionDisplayWindow extends JFrame {
    private Connection connection;
    private JTextArea transactionDetailsArea;

    public TransactionDisplayWindow(Connection connection) {
        this.connection = connection;

        setTitle("Transaction History");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        transactionDetailsArea = new JTextArea();
        transactionDetailsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(transactionDetailsArea);
        add(scrollPane, BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh Transactions");
        refreshButton.addActionListener(e -> fetchTransactions());
        add(refreshButton, BorderLayout.SOUTH);

        fetchTransactions();  
    }

    private void fetchTransactions() {
        String sql = "SELECT t.transaction_id,c.name AS customer_name,m.name AS movie_title,r.name AS retailer_name FROM transaction t JOIN customer c ON t.customer_id = c.id JOIN movie m ON t.movie_id = m.id JOIN retailer r ON t.retailer_id = r.id;";

        transactionDetailsArea.setText("");

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int transactionId = rs.getInt("transaction_id");
                String customerName = rs.getString("customer_name");
                String movieTitle = rs.getString("movie_title");
                String retailerName = rs.getString("retailer_name");
                

                String transactionDetail = String.format("Transaction ID: %d, Customer: %s, Movie: %s, Retailer: %s\n",
                        transactionId, customerName, movieTitle, retailerName);
                transactionDetailsArea.append(transactionDetail);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching transactions: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

