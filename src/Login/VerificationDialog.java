package Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VerificationDialog extends JDialog {
    private static final long serialVersionUID = 1L;
    private JTextField codeField;
    private JButton verifyButton;
    private JButton cancelButton;
    private boolean verified = false;
    private String expectedCode;
    
    /**
     * Create a verification dialog
     * @param parent The parent frame
     * @param verificationCode The expected verification code
     */
    public VerificationDialog(JFrame parent, String verificationCode) {
        super(parent, "Xác nhận email", true);
        this.expectedCode = verificationCode;
        
        // Set up the dialog
        setSize(350, 200);
        setLocationRelativeTo(parent);
        setResizable(false);
        setLayout(new BorderLayout());
        
        // Create components
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JLabel instructionLabel = new JLabel("Mã xác nhận đã được gửi đến email của bạn.");
        instructionLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));
        
        JLabel codeLabel = new JLabel("Nhập mã xác nhận:");
        codeLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
        
        codeField = new JTextField(10);
        codeField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        verifyButton = new JButton("Xác nhận");
        verifyButton.setBackground(new Color(0, 64, 128));
        verifyButton.setForeground(Color.WHITE);
        
        cancelButton = new JButton("Hủy");
        
        // Add components to panel
        mainPanel.add(instructionLabel, gbc);
        mainPanel.add(Box.createVerticalStrut(10), gbc);
        mainPanel.add(codeLabel, gbc);
        mainPanel.add(codeField, gbc);
        
        buttonPanel.add(verifyButton);
        buttonPanel.add(cancelButton);
        
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Add action listeners
        verifyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String enteredCode = codeField.getText().trim();
                if (enteredCode.equals(expectedCode)) {
                    verified = true;
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(VerificationDialog.this, 
                        "Mã xác nhận không đúng. Vui lòng thử lại.", 
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    
    /**
     * Check if the verification was successful
     * @return true if verified, false otherwise
     */
    public boolean isVerified() {
        return verified;
    }
}
