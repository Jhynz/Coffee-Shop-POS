import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// INHERITANCE
// Uses JFrame features for the window
public class CoffeeShopGUI extends JFrame {

    // POLYMORPHISM
    // This list holds any object that is a MenuItem
    private List<MenuItem> currentOrder = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JLabel totalLabel;

    public CoffeeShopGUI() {
        // Window setup
        setTitle("Java Cafe POS System");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Menu buttons
        JPanel menuPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        menuPanel.setBorder(BorderFactory.createTitledBorder("Available Items"));

        JButton btnCoffee = new JButton("Add House Coffee ($3.50)");
        JButton btnLargeCoffee = new JButton("Add Large Coffee ($5.25)");
        JButton btnMuffin = new JButton("Add Muffin ($3.00)");
        JButton btnCroissant = new JButton("Add Croissant ($2.50)");

        menuPanel.add(btnCoffee);
        menuPanel.add(btnLargeCoffee);
        menuPanel.add(btnMuffin);
        menuPanel.add(btnCroissant);

        // Order table
        String[] cols = { "Item", "Category", "Price" };
        tableModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(tableModel);

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        totalLabel = new JLabel("Total: $0.00", SwingConstants.RIGHT);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JButton btnCheckout = new JButton("Checkout & Save to File");
        btnCheckout.setBackground(new Color(100, 200, 100));

        bottomPanel.add(totalLabel, BorderLayout.NORTH);
        bottomPanel.add(btnCheckout, BorderLayout.SOUTH);

        // Button actions
        btnCoffee.addActionListener(e -> addItem(new Coffee("House Coffee", 3.50, "Medium")));
        btnLargeCoffee.addActionListener(e -> addItem(new Coffee("Large Coffee", 3.50, "Large")));
        btnMuffin.addActionListener(e -> addItem(new Pastry("Muffin", 3.00)));
        btnCroissant.addActionListener(e -> addItem(new Pastry("Croissant", 2.50)));

        btnCheckout.addActionListener(e -> processCheckout());

        add(menuPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addItem(MenuItem item) {
        currentOrder.add(item);

        // POLYMORPHISM
        // Calls the correct price calculation depending on the actual item type
        tableModel.addRow(new Object[] {
                item.getName(),
                item.getCategory(),
                String.format("$%.2f", item.calculateFinalPrice())
        });
        updateTotal();
    }

    private void updateTotal() {
        double total = 0;
        for (MenuItem item : currentOrder) {
            total += item.calculateFinalPrice();
        }
        totalLabel.setText(String.format("Total: $%.2f", total));
    }

    private void processCheckout() {
        if (currentOrder.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Order is empty!");
            return;
        }

        StringBuilder receipt = new StringBuilder();
        double total = 0;
        for (MenuItem item : currentOrder) {
            double price = item.calculateFinalPrice();
            receipt.append(item.getName()).append(" - $").append(String.format("%.2f", price)).append("\n");
            total += price;
        }
        receipt.append("Total: $").append(String.format("%.2f", total));

        // Save data via FileHandler
        FileHandler.saveTransaction(receipt.toString());

        JOptionPane.showMessageDialog(this, "Receipt Saved!\n\n" + receipt.toString());

        currentOrder.clear();
        tableModel.setRowCount(0);
        updateTotal();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }

        SwingUtilities.invokeLater(() -> new CoffeeShopGUI().setVisible(true));
    }
}