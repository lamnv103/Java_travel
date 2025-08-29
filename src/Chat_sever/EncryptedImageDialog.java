package Chat_sever;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class EncryptedImageDialog extends JDialog {
    private JTextField messageField;
    private JPasswordField encryptionKeyField;
    private JLabel imagePreviewLabel;
    private JButton selectImageButton;
    private JButton sendButton;
    private JButton cancelButton;
    
    private File selectedImageFile = null;
    private final chat_Travel parentChat;
    
    public EncryptedImageDialog(Frame owner, chat_Travel parentChat) {
        super(owner, "Encrypted Image Message", true);
        this.parentChat = parentChat;
        
        initComponents();
        setupLayout();
        
        // Set dialog properties
        setSize(500, 450);
        setLocationRelativeTo(owner);
        setResizable(false);
    }
    
    private void initComponents() {
        // Message field
        messageField = new JTextField();
        messageField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        // Encryption key field
        encryptionKeyField = new JPasswordField();
        encryptionKeyField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        // Image preview
        imagePreviewLabel = new JLabel("No image selected", JLabel.CENTER);
        imagePreviewLabel.setPreferredSize(new Dimension(300, 200));
        imagePreviewLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        imagePreviewLabel.setBackground(Color.WHITE);
        imagePreviewLabel.setOpaque(true);
        
        // Select image button
        selectImageButton = new JButton("Select Image");
        selectImageButton.addActionListener(e -> selectImage());
        
        // Send button
        sendButton = new JButton("Send Encrypted Message");
        sendButton.setBackground(new Color(24, 119, 242));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sendButton.addActionListener(e -> sendEncryptedImageMessage());
        
        // Cancel button
        cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
    }
    
    private void setupLayout() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Image selection panel
        JPanel imagePanel = new JPanel(new BorderLayout(10, 10));
        imagePanel.setBorder(BorderFactory.createTitledBorder("Image"));
        
        JPanel imageButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        imageButtonPanel.add(selectImageButton);
        
        imagePanel.add(imagePreviewLabel, BorderLayout.CENTER);
        imagePanel.add(imageButtonPanel, BorderLayout.SOUTH);
        
        // Message panel
        JPanel messagePanel = new JPanel(new BorderLayout(10, 10));
        messagePanel.setBorder(BorderFactory.createTitledBorder("Secret Message"));
        
        JLabel messageLabel = new JLabel("Enter your message:");
        messagePanel.add(messageLabel, BorderLayout.NORTH);
        messagePanel.add(new JScrollPane(messageField), BorderLayout.CENTER);
        
        // Encryption key panel
        JPanel keyPanel = new JPanel(new BorderLayout(10, 10));
        keyPanel.setBorder(BorderFactory.createTitledBorder("Encryption Key"));
        
        JLabel keyLabel = new JLabel("Enter encryption key:");
        keyPanel.add(keyLabel, BorderLayout.NORTH);
        keyPanel.add(encryptionKeyField, BorderLayout.CENTER);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonsPanel.add(cancelButton);
        buttonsPanel.add(sendButton);
        
        // Add all panels to main panel
        mainPanel.add(imagePanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(messagePanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(keyPanel);
        
        // Add main panel and buttons panel to dialog
        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
        add(buttonsPanel, BorderLayout.SOUTH);
    }
    
    private void selectImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Image");
        
        // Filter for images
        FileNameExtensionFilter imageFilter = new FileNameExtensionFilter(
            "Image Files", "jpg", "jpeg", "png", "gif", "bmp");
        fileChooser.setFileFilter(imageFilter);
        
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedImageFile = fileChooser.getSelectedFile();
            
            // Update image preview
            try {
                ImageIcon originalIcon = new ImageIcon(selectedImageFile.getPath());
                Image originalImage = originalIcon.getImage();
                
                // Scale image to fit preview area
                int maxWidth = 300;
                int maxHeight = 200;
                
                double scale = Math.min(
                    (double) maxWidth / originalImage.getWidth(null),
                    (double) maxHeight / originalImage.getHeight(null)
                );
                
                int scaledWidth = (int) (originalImage.getWidth(null) * scale);
                int scaledHeight = (int) (originalImage.getHeight(null) * scale);
                
                Image scaledImage = originalImage.getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
                ImageIcon scaledIcon = new ImageIcon(scaledImage);
                
                imagePreviewLabel.setIcon(scaledIcon);
                imagePreviewLabel.setText("");
            } catch (Exception e) {
                imagePreviewLabel.setIcon(null);
                imagePreviewLabel.setText("Error loading image");
                e.printStackTrace();
            }
        }
    }
    
    private void sendEncryptedImageMessage() {
        // Validate inputs
        if (selectedImageFile == null) {
            JOptionPane.showMessageDialog(this, 
                "Please select an image first", 
                "Missing Image", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String message = messageField.getText().trim();
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a message to encrypt", 
                "Missing Message", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String encryptionKey = new String(encryptionKeyField.getPassword()).trim();
        if (encryptionKey.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter an encryption key", 
                "Missing Key", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Encrypt the message
            String encryptedMessage = encryptMessage(message, encryptionKey);
            
            // Create steganography image with encrypted message
            File stegoFile = hideMessageInImage(selectedImageFile, encryptedMessage);
            
            // Send the steganography image
            sendStegoImage(stegoFile, encryptedMessage);
            
            // Close dialog
            dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error creating encrypted message: " + e.getMessage(), 
                "Encryption Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private String encryptMessage(String message, String key) throws Exception {
        // Generate a 128-bit key from the provided key using SHA-256
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        byte[] keyBytes = sha.digest(key.getBytes(StandardCharsets.UTF_8));
        keyBytes = Arrays.copyOf(keyBytes, 16); // Use first 16 bytes (128 bits) for AES
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");

        // Initialize AES cipher in ECB mode with PKCS5 padding
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        // Encrypt the message
        byte[] encryptedBytes = cipher.doFinal(message.getBytes(StandardCharsets.UTF_8));

        // Encode to Base64
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }
    
    private File hideMessageInImage(File imageFile, String message) throws Exception {
        // This method would call the existing steganography method from the chat_Travel class
        // For this implementation, we'll assume the parent chat has a method to handle this
        return parentChat.hideMessageInImage(imageFile, message);
    }
    
    private void sendStegoImage(File stegoFile, String encryptedMessage) throws Exception {
        // This method would call the existing method from the chat_Travel class
        // For this implementation, we'll assume the parent chat has a method to handle this
        parentChat.sendStegoImage(stegoFile, "Encrypted message (requires key to decrypt)");
    }
}