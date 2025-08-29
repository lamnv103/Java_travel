package Chat_sever;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class SteganographyViewerDialog extends JDialog {
    private JLabel imagePreviewLabel;
    private JTextArea extractedMessageArea;
    private JButton selectImageButton;
    private JButton extractButton;
    private JButton closeButton;
    private JPasswordField decryptKeyField;
    private JCheckBox decryptCheckbox;
    
    private File selectedImageFile = null;
    
    public SteganographyViewerDialog(Frame owner) {
        super(owner, "Steganography Viewer", true);
        
        initComponents();
        setupLayout();
        
        // Set dialog properties
        setSize(550, 600);
        setLocationRelativeTo(owner);
        setResizable(false);
    }
    
    private void initComponents() {
        // Image preview
        imagePreviewLabel = new JLabel("No image selected", JLabel.CENTER);
        imagePreviewLabel.setPreferredSize(new Dimension(400, 300));
        imagePreviewLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        imagePreviewLabel.setBackground(Color.WHITE);
        imagePreviewLabel.setOpaque(true);
        
        // Extracted message area
        extractedMessageArea = new JTextArea();
        extractedMessageArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        extractedMessageArea.setEditable(false);
        extractedMessageArea.setLineWrap(true);
        extractedMessageArea.setWrapStyleWord(true);
        
        // Select image button
        selectImageButton = new JButton("Select Image");
        selectImageButton.addActionListener(e -> selectImage());
        
        // Extract button
        extractButton = new JButton("Extract Hidden Message");
        extractButton.setEnabled(false);
        extractButton.addActionListener(e -> extractHiddenMessage());
        
        // Decrypt checkbox and key field
        decryptCheckbox = new JCheckBox("Decrypt extracted message");
        decryptCheckbox.setSelected(false);
        decryptCheckbox.addActionListener(e -> decryptKeyField.setEnabled(decryptCheckbox.isSelected()));
        
        decryptKeyField = new JPasswordField();
        decryptKeyField.setEnabled(false);
        
        // Close button
        closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
    }
    
    private void setupLayout() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Image selection panel
        JPanel imagePanel = new JPanel(new BorderLayout(10, 10));
        imagePanel.setBorder(BorderFactory.createTitledBorder("Image with Hidden Data"));
        
        JPanel imageButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        imageButtonPanel.add(selectImageButton);
        
        imagePanel.add(imagePreviewLabel, BorderLayout.CENTER);
        imagePanel.add(imageButtonPanel, BorderLayout.SOUTH);
        
        // Extraction options panel
        JPanel optionsPanel = new JPanel(new BorderLayout(10, 10));
        optionsPanel.setBorder(BorderFactory.createTitledBorder("Extraction Options"));
        
        JPanel decryptPanel = new JPanel(new BorderLayout(5, 5));
        decryptPanel.add(decryptCheckbox, BorderLayout.NORTH);
        
        JPanel keyPanel = new JPanel(new BorderLayout(5, 5));
        keyPanel.add(new JLabel("Decryption Key:"), BorderLayout.WEST);
        keyPanel.add(decryptKeyField, BorderLayout.CENTER);
        
        decryptPanel.add(keyPanel, BorderLayout.CENTER);
        
        JPanel extractButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        extractButtonPanel.add(extractButton);
        
        optionsPanel.add(decryptPanel, BorderLayout.CENTER);
        optionsPanel.add(extractButtonPanel, BorderLayout.SOUTH);
        
        // Extracted message panel
        JPanel messagePanel = new JPanel(new BorderLayout(10, 10));
        messagePanel.setBorder(BorderFactory.createTitledBorder("Extracted Message"));
        
        JScrollPane scrollPane = new JScrollPane(extractedMessageArea);
        scrollPane.setPreferredSize(new Dimension(400, 150));
        
        messagePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonsPanel.add(closeButton);
        
        // Add all panels to main panel
        mainPanel.add(imagePanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(optionsPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(messagePanel);
        
        // Add main panel and buttons panel to dialog
        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
        add(buttonsPanel, BorderLayout.SOUTH);
    }
    
    private void selectImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Image with Hidden Data");
        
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
                int maxWidth = 400;
                int maxHeight = 300;
                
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
                
                // Enable extract button
                extractButton.setEnabled(true);
            } catch (Exception e) {
                imagePreviewLabel.setIcon(null);
                imagePreviewLabel.setText("Error loading image");
                e.printStackTrace();
            }
        }
    }
    
    private void extractHiddenMessage() {
        if (selectedImageFile == null) {
            JOptionPane.showMessageDialog(this, 
                "Please select an image first", 
                "No Image Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Extract hidden message from image
            String hiddenMessage = extractMessageFromImage(selectedImageFile);
            
            if (hiddenMessage == null || hiddenMessage.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "No hidden message found in this image", 
                    "No Message Found", JOptionPane.INFORMATION_MESSAGE);
                extractedMessageArea.setText("No hidden message found.");
                return;
            }
            
            // Check if we need to decrypt the message
            if (decryptCheckbox.isSelected()) {
                String key = new String(decryptKeyField.getPassword());
                if (key.isEmpty()) {
                    JOptionPane.showMessageDialog(this, 
                        "Please enter a decryption key", 
                        "Missing Key", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                try {
                    // Try to decrypt the message
                    String decryptedMessage = decryptMessage(hiddenMessage, key);
                    extractedMessageArea.setText("Decrypted message:\n" + decryptedMessage);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, 
                        "Failed to decrypt message: " + e.getMessage(), 
                        "Decryption Error", JOptionPane.ERROR_MESSAGE);
                    extractedMessageArea.setText("Encrypted message (decryption failed):\n" + hiddenMessage);
                }
            } else {
                // Just show the raw message
                extractedMessageArea.setText("Hidden message:\n" + hiddenMessage);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error extracting hidden message: " + e.getMessage(), 
                "Extraction Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private String extractMessageFromImage(File imageFile) throws IOException {
        // Load the steganography image
        BufferedImage stegoImage = ImageIO.read(imageFile);
        if (stegoImage == null) {
            throw new IOException("Could not read image file");
        }
        
        // Extract the message length first (32 bits)
        StringBuilder binaryLengthBuilder = new StringBuilder();
        
        int bitIndex = 0;
        
        // Read the first 32 bits to get the message length
        for (int y = 0; y < stegoImage.getHeight() && bitIndex < 32; y++) {
            for (int x = 0; x < stegoImage.getWidth() && bitIndex < 32; x++) {
                int pixel = stegoImage.getRGB(x, y);
                int blue = pixel & 0xFF;
                
                // Get the least significant bit
                int bit = blue & 0x01;
                binaryLengthBuilder.append(bit);
                
                bitIndex++;
            }
        }
        
        // Convert binary length to integer
        int messageLength;
        try {
            messageLength = Integer.parseInt(binaryLengthBuilder.toString(), 2);
            if (messageLength <= 0 || messageLength > 10000) {
                // Sanity check - if length is unreasonable, probably not a valid stego image
                return null;
            }
        } catch (NumberFormatException e) {
            return null;
        }
        
        // Now extract the actual message
        StringBuilder binaryMessageBuilder = new StringBuilder();
        bitIndex = 32; // Start after the length bits
        
        int extractedBits = 0;
        for (int y = 0; y < stegoImage.getHeight() && extractedBits < messageLength; y++) {
            for (int x = 0; x < stegoImage.getWidth() && extractedBits < messageLength; x++) {
                // Skip the bits we've already read for the length
                if (bitIndex > 0) {
                    bitIndex--;
                    continue;
                }
                
                int pixel = stegoImage.getRGB(x, y);
                int blue = pixel & 0xFF;
                
                // Get the least significant bit
                int bit = blue & 0x01;
                binaryMessageBuilder.append(bit);
                
                extractedBits++;
            }
        }
        
        // Convert binary message to string
        return binaryToString(binaryMessageBuilder.toString());
    }
    
    private String binaryToString(String binary) {
        StringBuilder message = new StringBuilder();
        for (int i = 0; i < binary.length(); i += 8) {
            if (i + 8 <= binary.length()) {
                String charBinary = binary.substring(i, i + 8);
                try {
                    int charCode = Integer.parseInt(charBinary, 2);
                    message.append((char) charCode);
                } catch (NumberFormatException e) {
                    // Skip invalid binary
                }
            }
        }
        return message.toString();
    }
    
    private String decryptMessage(String encryptedMessage, String key) throws Exception {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        byte[] keyBytes = sha.digest(key.getBytes("UTF-8"));
        keyBytes = Arrays.copyOf(keyBytes, 16);
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");

        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedMessage));
        return new String(decryptedBytes, "UTF-8");
    }
}
