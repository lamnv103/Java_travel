import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TableExample {
    public static void main(String[] args) {
        // Create the frame
        JFrame frame = new JFrame("Table Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 300);

        // Create the panel
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Create the table with a custom table model
        JTable table = new JTable();
        table.setSurrendersFocusOnKeystroke(true);
        table.setModel(new DefaultTableModel(
            new Object[][] {
                {"1", "2024-05-28", "$100.00", "Xem"},
                {"2", "2024-05-29", "$150.00", "Xem"},
            },
            new String[] {
                "ID", "Ng\u00E0y \u0111\u1EB7t h\u00E0ng", "T\u1ED5ng ti\u1EC1n", "Xem chi ti\u1EBFt"
            }
        ));
        table.getColumnModel().getColumn(0).setPreferredWidth(20);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);

        // Add a button to the last column
        table.getColumn("Xem chi ti\u1EBFt").setCellRenderer(new ButtonRenderer());
        table.getColumn("Xem chi ti\u1EBFt").setCellEditor(new ButtonEditor(new JCheckBox(), table));

        // Add the table to a scroll pane (important for large tables)
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Add the panel to the frame
        frame.add(panel);

        // Make the frame visible
        frame.setVisible(true);
    }
}

// Custom ButtonRenderer class
class ButtonRenderer extends JButton implements TableCellRenderer {
    public ButtonRenderer() {
        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        setText((value == null) ? "" : value.toString());
        return this;
    }
}

// Custom ButtonEditor class
class ButtonEditor extends DefaultCellEditor {
    protected JButton button;
    private String label;
    private boolean isPushed;
    private JTable table;

    public ButtonEditor(JCheckBox checkBox, JTable table) {
        super(checkBox);
        this.table = table;
        button = new JButton();
        button.setOpaque(true);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fireEditingStopped();
            }
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        label = (value == null) ? "" : value.toString();
        button.setText(label);
        isPushed = true;
        return button;
    }

    @Override
    public Object getCellEditorValue() {
        if (isPushed) {
            // Show the order details dialog with details of the selected row
            int row = table.getSelectedRow();
            String orderId = table.getValueAt(row, 0).toString();
            String orderDate = table.getValueAt(row, 1).toString();
            String orderTotal = table.getValueAt(row, 2).toString();
            JOptionPane.showMessageDialog(button, createOrderDetailsPanel(orderId, orderDate, orderTotal), "Order Details", JOptionPane.INFORMATION_MESSAGE);
        }
        isPushed = false;
        return label;
    }

    @Override
    public boolean stopCellEditing() {
        isPushed = false;
        return super.stopCellEditing();
    }

    @Override
    protected void fireEditingStopped() {
        super.fireEditingStopped();
    }

    private JPanel createOrderDetailsPanel(String orderId, String orderDate, String orderTotal) {
        // Example panel with order details, replace with actual details
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(new JLabel("Order ID: " + orderId));
        panel.add(new JLabel("Date: " + orderDate));
        panel.add(new JLabel("Total: " + orderTotal));
        // Add more details as needed
        return panel;
    }
}
