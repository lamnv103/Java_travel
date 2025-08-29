package Chat_sever;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

import Chat_sever.CharsetFix.UTF8DataInputStream;
import Chat_sever.CharsetFix.UTF8DataInputStream.UTF8DataOutputStream;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.io.*;
import javax.sound.sampled.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

public class Chat_server extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField msgField;
    private JTextArea msgArea;
    private JButton sendButton;
    private JLabel statusLabel;
    private JButton startServerButton;
    private JButton stopServerButton;
    private JButton attachButton;
    private JLabel attachmentStatusLabel;
    private JComboBox<String> recipientSelector;
    private JCheckBox encryptionToggle;
    private JButton fileManagerButton;
    private UTF8DataInputStream din;
    private UTF8DataInputStream dout;
    
    private VoiceCallManager.CallServer callServer;
    private Map<String, String> clientPublicKeys = new HashMap<>(); // Store client public keys for RSA encryption
    private KeyPair serverKeyPair; // Server's RSA key pair
    private Map<String, String> pendingCallRequests = new HashMap<>(); // caller -> callee
    private Map<String, Socket> activeCallSockets = new HashMap<>(); // username -> call socket
    
    // Server components
    private ServerSocket serverSocket;
    private List<ClientHandler> clients = new ArrayList<>();
    private boolean isRunning = false;
    private int port = 1201;
    
    // File transfer
    private File selectedFile = null;
    private static final String FILE_TRANSFER_HEADER = "FILE_TRANSFER:";
    private static final String IMAGE_TRANSFER_HEADER = "IMAGE_TRANSFER:";
    private static final String ENCRYPTED_MSG_HEADER = "ENCRYPTED:";
    private static final String STEGO_IMAGE_HEADER = "STEGO_IMAGE:";
    private static final String GROUP_MSG_HEADER = "GROUP_MSG:";
    private static final String VOICE_MSG_HEADER = "VOICE_MSG:"; // New constant for voice messages
    private static final int BUFFER_SIZE = 4096;
    private static final String TEMP_DIRECTORY = "server_temp/";
    
    // Group management
    private Map<String, Set<ClientHandler>> groups = new ConcurrentHashMap<>();
    
    // Encryption key
    private String encryptionKey = "123456";
    
    // File manager
    private List<ReceivedFile> receivedFiles = new ArrayList<>();

    public static void main(String[] args) {
        // Set UTF-8 as default encoding for the JVM to handle emojis properly
        System.setProperty("file.encoding", "UTF-8");
        System.setProperty("sun.jnu.encoding", "UTF-8");
        
        // Print charset information for debugging
        CharsetFix.UTF8DataInputStream.printCharsetInfo();;
        
        try {
            // Set system look and feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Chat_server frame = new Chat_server();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Chat_server() {
        setTitle("Chat Server");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        
        // Create temp directory if it doesn't exist
        File tempDir = new File(TEMP_DIRECTORY);
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }
        
        // Initialize default groups
        groups.put("Travel Planning", ConcurrentHashMap.newKeySet());
        groups.put("Accommodation", ConcurrentHashMap.newKeySet());
        
        // Add window listener to handle closing properly
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                stopServer();
            }
        });
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 10));
        
        // Top panel for server controls
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout(10, 0));
        topPanel.setBorder(new EmptyBorder(0, 0, 10, 0));
        
        // Server status
        statusLabel = new JLabel("Server Status: Stopped");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        statusLabel.setForeground(Color.RED);
        topPanel.add(statusLabel, BorderLayout.WEST);
        
        // Server control buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        
        startServerButton = new JButton("Start Server");
        startServerButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        startServerButton.addActionListener(e -> startServer());
        
        stopServerButton = new JButton("Stop Server");
        stopServerButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        stopServerButton.setEnabled(false);
        stopServerButton.addActionListener(e -> stopServer());
        
        JButton settingsButton = new JButton("Settings");
        settingsButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        settingsButton.addActionListener(e -> showSettingsDialog());
        
        fileManagerButton = new JButton("File Manager");
        fileManagerButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        fileManagerButton.addActionListener(e -> showFileManager());
        fileManagerButton.setEnabled(false);
        
        buttonPanel.add(startServerButton);
        buttonPanel.add(stopServerButton);
        buttonPanel.add(fileManagerButton);
        buttonPanel.add(settingsButton);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        contentPane.add(topPanel, BorderLayout.NORTH);
        
        // Message area with scroll pane
        msgArea = new JTextArea();
        msgArea.setEditable(false);
        msgArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        msgArea.setLineWrap(true);
        msgArea.setWrapStyleWord(true);
        
        // Add right-click menu to message area for decrypting messages
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem decryptItem = new JMenuItem("Decrypt Selected Message");
        decryptItem.addActionListener(e -> decryptSelectedMessage());
        popupMenu.add(decryptItem);
        
        msgArea.setComponentPopupMenu(popupMenu);
        
        JScrollPane scrollPane = new JScrollPane(msgArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        contentPane.add(scrollPane, BorderLayout.CENTER);
        
        // Bottom panel for message input
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout(10, 5));
        
        // Recipient selector and encryption toggle
        JPanel controlPanel = new JPanel(new BorderLayout(5, 0));
        
        JPanel recipientPanel = new JPanel(new BorderLayout(5, 0));
        JLabel recipientLabel = new JLabel("Send to:");
        recipientLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        recipientSelector = new JComboBox<>(new String[]{"All Clients", "Travel Planning", "Accommodation"});
        recipientSelector.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        recipientSelector.setEnabled(false);
        
        recipientPanel.add(recipientLabel, BorderLayout.WEST);
        recipientPanel.add(recipientSelector, BorderLayout.CENTER);
        
        encryptionToggle = new JCheckBox("Encrypt Message");
        encryptionToggle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        encryptionToggle.setEnabled(true); // Make sure it's enabled when you want to use it
        encryptionToggle.setToolTipText("Encryption Options");

        // Add this action listener to show the dialog when clicked
        encryptionToggle.addActionListener(e -> {
            // If the checkbox is checked, show the steganography dialog
            if (encryptionToggle.isSelected()) {
                // Show dialog for hiding messages in images
                JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
                
                // Create and show the steganography dialog
                SteganographyViewerDialog dialog = new SteganographyViewerDialog(parentFrame);
                dialog.setVisible(true);
                
                // Reset the checkbox state after dialog is closed
                encryptionToggle.setSelected(false);
            }
        });
        
        controlPanel.add(recipientPanel, BorderLayout.CENTER);
        controlPanel.add(encryptionToggle, BorderLayout.EAST);
        
        // Attachment status
        attachmentStatusLabel = new JLabel("No file selected");
        attachmentStatusLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        attachmentStatusLabel.setForeground(Color.GRAY);
        attachmentStatusLabel.setVisible(false);
        
        JPanel inputPanel = new JPanel(new BorderLayout(5, 0));
        
        attachButton = new JButton("📎");
        attachButton.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        attachButton.setEnabled(false);
        attachButton.addActionListener(e -> openFileChooser());
        
        msgField = new JTextField();
        msgField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        msgField.setEnabled(false);
        msgField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    sendMessage();
                }
            }
        });
        
        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sendButton.setEnabled(false);
        sendButton.addActionListener(e -> sendMessage());
        
        inputPanel.add(attachButton, BorderLayout.WEST);
        inputPanel.add(msgField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        
        bottomPanel.add(controlPanel, BorderLayout.NORTH);
        bottomPanel.add(inputPanel, BorderLayout.CENTER);
        bottomPanel.add(attachmentStatusLabel, BorderLayout.SOUTH);
        
        contentPane.add(bottomPanel, BorderLayout.SOUTH);
        
        // Log server startup
        logMessage("Server application started. Click 'Start Server' to begin listening for connections.");
        logMessage("Default groups created: Travel Planning, Accommodation");
    }
    
    private void decryptSelectedMessage() {
        String selectedText = msgArea.getSelectedText();
        if (selectedText == null || selectedText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select an encrypted message first", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Check if the selected text contains an encrypted message
        if (!selectedText.contains(ENCRYPTED_MSG_HEADER)) {
            JOptionPane.showMessageDialog(this, "Selected text does not appear to be an encrypted message", "Not Encrypted", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Extract the encrypted part
        String encryptedPart = selectedText.substring(selectedText.indexOf(ENCRYPTED_MSG_HEADER) + ENCRYPTED_MSG_HEADER.length()).trim();
        
        // Ask for decryption key
        String key = JOptionPane.showInputDialog(this, "Enter decryption key:", encryptionKey);
        if (key == null || key.isEmpty()) {
            return;
        }
        
        try {
            // Try to decrypt
            String decryptedMessage = decryptMessage(encryptedPart, key);
            
            // Show decrypted message
            JTextArea textArea = new JTextArea(decryptedMessage);
            textArea.setEditable(false);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            textArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 200));
            
            JOptionPane.showMessageDialog(this, scrollPane, "Decrypted Message", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Failed to decrypt message: " + e.getMessage(), "Decryption Error", JOptionPane.ERROR_MESSAGE);
        }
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
    
    private void showFileManager() {
        JDialog fileManagerDialog = new JDialog(this, "File Manager", false);
        fileManagerDialog.setLayout(new BorderLayout());
        fileManagerDialog.setSize(800, 500);
        fileManagerDialog.setLocationRelativeTo(this);
        
        // Create table model
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        model.addColumn("Type");
        model.addColumn("File Name");
        model.addColumn("Size");
        model.addColumn("Received From");
        model.addColumn("Date/Time");
        
        // Create table
        JTable fileTable = new JTable(model);
        fileTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        fileTable.setRowHeight(25);
        
        // Set column widths
        fileTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        fileTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        fileTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        fileTable.getColumnModel().getColumn(3).setPreferredWidth(150);
        fileTable.getColumnModel().getColumn(4).setPreferredWidth(150);
        
        // Add data to table
        for (ReceivedFile file : receivedFiles) {
            model.addRow(new Object[]{
                file.getType(),
                file.getFileName(),
                formatFileSize(file.getFileSize()),
                file.getSenderAddress(),
                file.getTimestamp()
            });
        }
        
        JScrollPane tableScrollPane = new JScrollPane(fileTable);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton openButton = new JButton("Open");
        JButton deleteButton = new JButton("Delete");
        JButton refreshButton = new JButton("Refresh");
        
        openButton.addActionListener(e -> {
            int selectedRow = fileTable.getSelectedRow();
            if (selectedRow >= 0 && selectedRow < receivedFiles.size()) {
                openFile(receivedFiles.get(selectedRow));
            } else {
                JOptionPane.showMessageDialog(fileManagerDialog, "Please select a file to open", "No Selection", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        deleteButton.addActionListener(e -> {
            int selectedRow = fileTable.getSelectedRow();
            if (selectedRow >= 0 && selectedRow < receivedFiles.size()) {
                ReceivedFile file = receivedFiles.get(selectedRow);
                
                int confirm = JOptionPane.showConfirmDialog(fileManagerDialog, 
                    "Are you sure you want to delete " + file.getFileName() + "?", 
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    // Delete the file
                    File fileToDelete = new File(file.getFilePath());
                    if (fileToDelete.exists()) {
                        fileToDelete.delete();
                    }
                    
                    // Remove from list and table
                    receivedFiles.remove(selectedRow);
                    model.removeRow(selectedRow);
                }
            } else {
                JOptionPane.showMessageDialog(fileManagerDialog, "Please select a file to delete", "No Selection", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        refreshButton.addActionListener(e -> {
            // Clear table
            while (model.getRowCount() > 0) {
                model.removeRow(0);
            }
            
            // Refresh file list from directory
            refreshReceivedFilesList();
            
            // Add data to table
            for (ReceivedFile file : receivedFiles) {
                model.addRow(new Object[]{
                    file.getType(),
                    file.getFileName(),
                    formatFileSize(file.getFileSize()),
                    file.getSenderAddress(),
                    file.getTimestamp()
                });
            }
        });
        
        buttonPanel.add(openButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        fileManagerDialog.add(tableScrollPane, BorderLayout.CENTER);
        fileManagerDialog.add(buttonPanel, BorderLayout.SOUTH);
        
        fileManagerDialog.setVisible(true);
    }
    
    private void refreshReceivedFilesList() {
        receivedFiles.clear();
        
        File tempDir = new File(TEMP_DIRECTORY);
        if (tempDir.exists() && tempDir.isDirectory()) {
            File[] files = tempDir.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile()) {
                        String fileName = file.getName();
                        String type = determineFileType(fileName);
                        long fileSize = file.length();
                        String senderAddress = "Unknown"; // We don't store this info currently
                        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(file.lastModified()));
                        
                        receivedFiles.add(new ReceivedFile(type, fileName, fileSize, senderAddress, timestamp, file.getAbsolutePath()));
                    }
                }
            }
        }
    }
    
    private String determineFileType(String fileName) {
        String lowerName = fileName.toLowerCase();
        if (lowerName.endsWith(".jpg") || lowerName.endsWith(".jpeg") || 
            lowerName.endsWith(".png") || lowerName.endsWith(".gif") || 
            lowerName.endsWith(".bmp")) {
            return "Image";
        } else if (lowerName.endsWith(".pdf")) {
            return "PDF";
        } else if (lowerName.endsWith(".doc") || lowerName.endsWith(".docx")) {
            return "Word";
        } else if (lowerName.endsWith(".xls") || lowerName.endsWith(".xlsx")) {
            return "Excel";
        } else if (lowerName.endsWith(".txt")) {
            return "Text";
        } else if (lowerName.endsWith(".wav") || lowerName.endsWith(".mp3")) {
            return "Voice";
        } else {
            return "File";
        }
    }
    
    private String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.1f KB", size / 1024.0);
        } else if (size < 1024 * 1024 * 1024) {
            return String.format("%.1f MB", size / (1024.0 * 1024));
        } else {
            return String.format("%.1f GB", size / (1024.0 * 1024 * 1024));
        }
    }
    
    private void openFile(ReceivedFile file) {
        File fileToOpen = new File(file.getFilePath());
        if (!fileToOpen.exists()) {
            JOptionPane.showMessageDialog(this, "File does not exist: " + file.getFilePath(), "File Not Found", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            // For images, show in a dialog
            if (file.getType().equals("Image")) {
                showImageViewer(fileToOpen);
            } 
            // For voice files, play them
            else if (file.getType().equals("Voice")) {
                playVoiceFile(fileToOpen);
            }
            // For text files, show in a text viewer
            else if (file.getType().equals("Text")) {
                showTextViewer(fileToOpen);
            }
            // For other files, try to open with system default application
            else {
                Desktop desktop = Desktop.getDesktop();
                if (desktop.isSupported(Desktop.Action.OPEN)) {
                    desktop.open(fileToOpen);
                } else {
                    JOptionPane.showMessageDialog(this, "Opening files is not supported on this platform", "Not Supported", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error opening file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void playVoiceFile(File voiceFile) {
        try {
            // Play the voice file
            VoiceRecorder.playAudioFile(voiceFile, () -> {
                logMessage("Finished playing voice message: " + voiceFile.getName());
            });
            logMessage("Playing voice message: " + voiceFile.getName());
        } catch (Exception e) {
            logMessage("Error playing voice message: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void showImageViewer(File imageFile) {
        try {
            BufferedImage img = ImageIO.read(imageFile);
            if (img == null) {
                JOptionPane.showMessageDialog(this, "Could not read image file", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            JDialog imageDialog = new JDialog(this, "Image Viewer: " + imageFile.getName(), false);
            imageDialog.setLayout(new BorderLayout());
            
            // Create a panel to display the image
            JPanel imagePanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    
                    // Calculate scaling to fit the panel while maintaining aspect ratio
                    double scale = Math.min(
                        (double)getWidth() / img.getWidth(),
                        (double)getHeight() / img.getHeight()
                    );
                    
                    int scaledWidth = (int)(img.getWidth() * scale);
                    int scaledHeight = (int)(img.getHeight() * scale);
                    
                    // Center the image in the panel
                    int x = (getWidth() - scaledWidth) / 2;
                    int y = (getHeight() - scaledHeight) / 2;
                    
                    // Draw the image
                    g.drawImage(img, x, y, scaledWidth, scaledHeight, this);
                }
            };
            
            imagePanel.setPreferredSize(new Dimension(800, 600));
            
            // Add a scroll pane in case the image is large
            JScrollPane scrollPane = new JScrollPane(imagePanel);
            imageDialog.add(scrollPane, BorderLayout.CENTER);
            
            // Add info panel at the bottom
            JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            infoPanel.add(new JLabel("Dimensions: " + img.getWidth() + " x " + img.getHeight() + " pixels"));
            infoPanel.add(new JLabel(" | File size: " + formatFileSize(imageFile.length())));
            
            // Add save button
            JButton saveButton = new JButton("Save As...");
            saveButton.addActionListener(e -> {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Save Image As");
                fileChooser.setSelectedFile(new File(imageFile.getName()));
                
                int result = fileChooser.showSaveDialog(imageDialog);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File saveFile = fileChooser.getSelectedFile();
                    try {
                        Files.copy(imageFile.toPath(), saveFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                        JOptionPane.showMessageDialog(imageDialog, "Image saved successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(imageDialog, "Error saving image: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });
            
            JPanel bottomPanel = new JPanel(new BorderLayout());
            bottomPanel.add(infoPanel, BorderLayout.WEST);
            bottomPanel.add(saveButton, BorderLayout.EAST);
            
            imageDialog.add(bottomPanel, BorderLayout.SOUTH);
            
            // Set dialog size and position
            imageDialog.setSize(800, 600);
            imageDialog.setLocationRelativeTo(this);
            imageDialog.setVisible(true);
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading image: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void showTextViewer(File textFile) {
        try {
            // Read the text file
            StringBuilder content = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new FileReader(textFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                }
            }
            
            JDialog textDialog = new JDialog(this, "Text Viewer: " + textFile.getName(), false);
            textDialog.setLayout(new BorderLayout());
            
            // Create text area to display content
            JTextArea textArea = new JTextArea(content.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            
            JScrollPane scrollPane = new JScrollPane(textArea);
            textDialog.add(scrollPane, BorderLayout.CENTER);
            
            // Add save button
            JButton saveButton = new JButton("Save As...");
            saveButton.addActionListener(e -> {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Save Text As");
                fileChooser.setSelectedFile(new File(textFile.getName()));
                
                int result = fileChooser.showSaveDialog(textDialog);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File saveFile = fileChooser.getSelectedFile();
                    try {
                        Files.copy(textFile.toPath(), saveFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                        JOptionPane.showMessageDialog(textDialog, "Text file saved successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(textDialog, "Error saving text file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });
            
            JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            bottomPanel.add(saveButton);
            
            textDialog.add(bottomPanel, BorderLayout.SOUTH);
            
            // Set dialog size and position
            textDialog.setSize(600, 400);
            textDialog.setLocationRelativeTo(this);
            textDialog.setVisible(true);
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading text file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void showSettingsDialog() {
        JDialog settingsDialog = new JDialog(this, "Server Settings", true);
        settingsDialog.setLayout(new BorderLayout());
        settingsDialog.setSize(400, 300);
        settingsDialog.setLocationRelativeTo(this);
        
        JPanel settingsPanel = new JPanel();
        settingsPanel.setLayout(new BoxLayout(settingsPanel, BoxLayout.Y_AXIS));
        settingsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Port settings
        JPanel portPanel = new JPanel(new BorderLayout(10, 10));
        portPanel.setBorder(BorderFactory.createTitledBorder("Server Port"));
        
        JTextField portField = new JTextField(String.valueOf(port));
        portPanel.add(new JLabel("Port: "), BorderLayout.WEST);
        portPanel.add(portField, BorderLayout.CENTER);
        
        // Encryption settings
        JPanel encryptionPanel = new JPanel(new BorderLayout(10, 10));
        encryptionPanel.setBorder(BorderFactory.createTitledBorder("Encryption Settings"));
        
        JPanel keyPanel = new JPanel(new BorderLayout(5, 0));
        JLabel keyLabel = new JLabel("Encryption Key: ");
        JPasswordField keyField = new JPasswordField(encryptionKey);
        keyPanel.add(keyLabel, BorderLayout.WEST);
        keyPanel.add(keyField, BorderLayout.CENTER);
        
        encryptionPanel.add(keyPanel, BorderLayout.CENTER);
        
        // Group management
        JPanel groupPanel = new JPanel(new BorderLayout(10, 10));
        groupPanel.setBorder(BorderFactory.createTitledBorder("Group Management"));
        
        JButton addGroupButton = new JButton("Add New Group");
        addGroupButton.addActionListener(e -> {
            String groupName = JOptionPane.showInputDialog(settingsDialog, "Enter new group name:");
            if (groupName != null && !groupName.trim().isEmpty()) {
                if (!groups.containsKey(groupName)) {
                    groups.put(groupName, ConcurrentHashMap.newKeySet());
                    recipientSelector.addItem(groupName);
                    logMessage("New group created: " + groupName);
                } else {
                    JOptionPane.showMessageDialog(settingsDialog, "Group already exists", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        groupPanel.add(addGroupButton, BorderLayout.CENTER);
        
        // Add panels to settings
        settingsPanel.add(portPanel);
        settingsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        settingsPanel.add(encryptionPanel);
        settingsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        settingsPanel.add(groupPanel);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelButton = new JButton("Cancel");
        JButton saveButton = new JButton("Save");
        
        cancelButton.addActionListener(e -> settingsDialog.dispose());
        saveButton.addActionListener(e -> {
            // Save port setting
            try {
                int newPort = Integer.parseInt(portField.getText().trim());
                if (newPort > 0 && newPort < 65536) {
                    port = newPort;
                } else {
                    JOptionPane.showMessageDialog(settingsDialog, "Invalid port number", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(settingsDialog, "Invalid port number", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Save encryption key
            encryptionKey = new String(keyField.getPassword());
            
            settingsDialog.dispose();
            logMessage("Settings updated");
        });
        
        buttonsPanel.add(cancelButton);
        buttonsPanel.add(saveButton);
        
        settingsDialog.add(settingsPanel, BorderLayout.CENTER);
        settingsDialog.add(buttonsPanel, BorderLayout.SOUTH);
        settingsDialog.setVisible(true);
    }
    
    private void openFileChooser() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select File");
        
        // Allow all files
        fileChooser.setAcceptAllFileFilterUsed(true);
        
        // Add filter for images
        fileChooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "Image Files", "jpg", "jpeg", "png", "gif", "bmp"));
        
        // Add filter for documents
        fileChooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "Documents", "pdf", "doc", "docx", "txt", "rtf"));
        
        // Add filter for audio files
        fileChooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "Audio Files", "wav", "mp3"));
        
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile();
            attachmentStatusLabel.setText("Selected: " + selectedFile.getName());
            attachmentStatusLabel.setVisible(true);
        }
    }
    // Add this method to initialize the voice call server and RSA keys
    private void initializeAdvancedFeatures() {
        try {
            // Initialize RSA key pair for the server
            serverKeyPair = CryptoUtils.generateRSAKeyPair();
            System.out.println("Server RSA key pair generated");
            
            // Initialize voice call server
            int callPort = port + 1; // Use port + 1 for voice calls
            callServer = new VoiceCallManager.CallServer(callPort);
            callServer.setIncomingCallListener(this::handleIncomingCall);
            callServer.start();
            System.out.println("Voice call server started on port " + callPort);
            logMessage("Voice call server started on port " + callPort);
            
        } catch (Exception e) {
            logMessage("Error initializing advanced features: " + e.getMessage());
            e.printStackTrace();
        }
    }
    // Add this method to handle incoming voice calls
    private void handleIncomingCall(Socket callSocket) {
        String clientAddress = callSocket.getInetAddress().getHostAddress();
        logMessage("Incoming voice call from: " + clientAddress);
        
        // Find the client handler by IP address
        ClientHandler sourceHandler = null;
        for (ClientHandler client : clients) {
            if (client.getClientAddress().equals(clientAddress)) {
                sourceHandler = client;
                break;
            }
        }
        
        if (sourceHandler != null) {
            // We found the client, but we need to check if there's an active call request
            // This would be tracked in a separate data structure
            // For now, we'll just log it and accept the connection
            logMessage("Accepted incoming call connection from: " + sourceHandler.getClientName());
        } else {
            // No matching client, reject the call
            try {
                logMessage("No matching client found for address: " + clientAddress + ", rejecting call");
                callSocket.close();
            } catch (IOException e) {
                logMessage("Error closing rejected call socket: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    
    private void startServer() {
        if (isRunning) return;
        
        new Thread(() -> {
            try {
                serverSocket = new ServerSocket(port);
                isRunning = true;
                
                // Initialize advanced features
                initializeAdvancedFeatures();
                
                // Update UI on EDT
                SwingUtilities.invokeLater(() -> {
                    statusLabel.setText("Server Status: Running on port " + port);
                    statusLabel.setForeground(new Color(0, 128, 0)); // Dark green
                    startServerButton.setEnabled(false);
                    stopServerButton.setEnabled(true);
                    msgField.setEnabled(true);
                    sendButton.setEnabled(true);
                    attachButton.setEnabled(true);
                    recipientSelector.setEnabled(true);
                    encryptionToggle.setEnabled(true);
                    fileManagerButton.setEnabled(true);
                    logMessage("Server started on port " + port);
                });
                
                // Initialize received files list
                refreshReceivedFilesList();
                
                // Accept client connections
                while (isRunning) {
                    try {
                        Socket clientSocket = serverSocket.accept();
                        ClientHandler clientHandler = new ClientHandler(clientSocket);
                        clients.add(clientHandler);
                        
                        // Add client to all groups
                        for (Set<ClientHandler> groupMembers : groups.values()) {
                            groupMembers.add(clientHandler);
                        }
                        
                        new Thread(clientHandler).start();
                        
                        logMessage("New client connected: " + clientSocket.getInetAddress().getHostAddress());
                        
                        // Send welcome message to client
                        clientHandler.sendMessage("Welcome to the Chat Server! You are connected from " + 
                                                 clientSocket.getInetAddress().getHostAddress());
                    } catch (SocketException e) {
                        if (isRunning) {
                            logMessage("Error accepting client connection: " + e.getMessage());
                        }
                        // If server socket is closed, break the loop
                        break;
                    }
                }
            } catch (IOException e) {
                logMessage("Server error: " + e.getMessage());
                e.printStackTrace();
                
                // Update UI on EDT
                SwingUtilities.invokeLater(() -> {
                    statusLabel.setText("Server Status: Error");
                    statusLabel.setForeground(Color.RED);
                    startServerButton.setEnabled(true);
                    stopServerButton.setEnabled(false);
                    msgField.setEnabled(false);
                    sendButton.setEnabled(false);
                    attachButton.setEnabled(false);
                    recipientSelector.setEnabled(false);
                    encryptionToggle.setEnabled(false);
                    fileManagerButton.setEnabled(false);
                });
            }
        }).start();
    }
    
    private void stopServer() {
        if (!isRunning) return;
        
        isRunning = false;
        
        try {
            // Close all client connections
            for (ClientHandler client : clients) {
                client.close();
            }
            clients.clear();
            
            // Clear group memberships
            for (Set<ClientHandler> groupMembers : groups.values()) {
                groupMembers.clear();
            }
            
            // Close server socket
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
            // Stop the call server
            if (callServer != null) {
                callServer.stop();
            }
            // Update UI
            SwingUtilities.invokeLater(() -> {
                statusLabel.setText("Server Status: Stopped");
                statusLabel.setForeground(Color.RED);
                startServerButton.setEnabled(true);
                stopServerButton.setEnabled(false);
                msgField.setEnabled(false);
                sendButton.setEnabled(false);
                attachButton.setEnabled(false);
                recipientSelector.setEnabled(false);
                encryptionToggle.setEnabled(false);
                fileManagerButton.setEnabled(false);
                logMessage("Server stopped");
            });
        } catch (IOException e) {
            logMessage("Error stopping server: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void sendMessage() {
        String message = msgField.getText().trim();
        
        if (clients.isEmpty()) {
            logMessage("No clients connected. Message not sent.");
            return;
        }
        
        // Get selected recipient
        String recipient = (String) recipientSelector.getSelectedItem();
        
        // Send text message if not empty
        if (!message.isEmpty()) {
            // Check if encryption is enabled
            if (encryptionToggle.isSelected()) {
                try {
                    String encryptedMessage = encryptMessage(message, encryptionKey);
                    if ("All Clients".equals(recipient)) {
                        broadcastMessage(ENCRYPTED_MSG_HEADER + encryptedMessage);
                    } else {
                        // Send to specific group
                        sendToGroup(ENCRYPTED_MSG_HEADER + encryptedMessage, recipient);
                    }
                    logMessage("Server (Encrypted): " + message);
                } catch (Exception e) {
                    logMessage("Error encrypting message: " + e.getMessage());
                    e.printStackTrace();
                }
            } 
            // Check if it's a group message
            else if (!"All Clients".equals(recipient)) {
                String groupMessage = GROUP_MSG_HEADER + recipient + ":Server:" + message;
                sendToGroup(groupMessage, recipient);
                logMessage("Server to group " + recipient + ": " + message);
            }
            // Regular message to all
            else {
                broadcastMessage(message);
                logMessage("Server: " + message);
            }
            
            msgField.setText("");
        }
        
        // Send file if selected
        if (selectedFile != null) {
            try {
                // Check if it's an audio file
                boolean isAudio = isAudioFile(selectedFile.getName());
                
                if (isAudio) {
                    // Send as voice message
                    if ("All Clients".equals(recipient)) {
                        sendVoiceMessage(selectedFile);
                    } else {
                        sendVoiceMessageToGroup(selectedFile, recipient);
                    }
                } else {
                    // Send as regular file
                    if ("All Clients".equals(recipient)) {
                        sendFile(selectedFile);
                    } else {
                        sendFileToGroup(selectedFile, recipient);
                    }
                }
                
                selectedFile = null;
                attachmentStatusLabel.setText("No file selected");
                attachmentStatusLabel.setVisible(false);
            } catch (IOException e) {
                logMessage("Error sending file: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    
    private boolean isAudioFile(String fileName) {
        String lowerName = fileName.toLowerCase();
        return lowerName.endsWith(".wav") || lowerName.endsWith(".mp3");
    }
    
    private void sendVoiceMessage(File voiceFile) throws IOException {
        String fileName = voiceFile.getName();
        long fileSize = voiceFile.length();
        
        // Log what we're sending
        logMessage("Sending voice message: " + fileName + " (" + fileSize + " bytes)");
        
        // Show progress dialog
        JDialog progressDialog = new JDialog(this, "Sending Voice Message", true);
        progressDialog.setLayout(new BorderLayout());
        progressDialog.setSize(300, 100);
        progressDialog.setLocationRelativeTo(this);
        
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setString("Sending: 0%");
        
        JLabel fileLabel = new JLabel("Sending: " + fileName);
        fileLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        progressDialog.add(fileLabel, BorderLayout.NORTH);
        progressDialog.add(progressBar, BorderLayout.CENTER);
        
        // Show dialog in a separate thread
        new Thread(() -> {
            progressDialog.setVisible(true);
        }).start();
        
        // Send to all clients
        List<ClientHandler> failedClients = new ArrayList<>();
        
        for (ClientHandler client : clients) {
            try {
                // Send voice message header
                client.sendMessage(VOICE_MSG_HEADER + fileName + ":" + fileSize);
                
                // Add a small delay to ensure the header is processed
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    // Ignore
                }
                
                // Send file data
                FileInputStream fis = new FileInputStream(voiceFile);
                byte[] buffer = new byte[BUFFER_SIZE];
                int bytesRead;
                long totalBytesRead = 0;
                
                while ((bytesRead = fis.read(buffer)) != -1) {
                    client.sendData(buffer, 0, bytesRead);
                    
                    // Update progress
                    totalBytesRead += bytesRead;
                    final int progress = (int) ((totalBytesRead * 100) / fileSize);
                    SwingUtilities.invokeLater(() -> {
                        progressBar.setValue(progress);
                        progressBar.setString("Sending: " + progress + "%");
                    });
                }
                
                fis.close();
            } catch (IOException e) {
                logMessage("Error sending voice message to client: " + e.getMessage());
                failedClients.add(client);
            }
        }
        
        // Close progress dialog
        SwingUtilities.invokeLater(() -> {
            progressDialog.dispose();
        });
        
        // Remove failed clients
        for (ClientHandler client : failedClients) {
            clients.remove(client);
            for (Set<ClientHandler> members : groups.values()) {
                members.remove(client);
            }
            logMessage("Client disconnected: " + client.getClientAddress());
        }
    }
    
    private void sendVoiceMessageToGroup(File voiceFile, String groupName) throws IOException {
        if (!groups.containsKey(groupName)) {
            logMessage("Group not found: " + groupName);
            return;
        }
        
        String fileName = voiceFile.getName();
        long fileSize = voiceFile.length();
        
        // Log what we're sending
        logMessage("Sending voice message to group " + groupName + ": " + fileName + " (" + fileSize + " bytes)");
        
        // Show progress dialog
        JDialog progressDialog = new JDialog(this, "Sending Voice Message", true);
        progressDialog.setLayout(new BorderLayout());
        progressDialog.setSize(300, 100);
        progressDialog.setLocationRelativeTo(this);
        
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setString("Sending: 0%");
        
        JLabel fileLabel = new JLabel("Sending: " + fileName);
        fileLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        progressDialog.add(fileLabel, BorderLayout.NORTH);
        progressDialog.add(progressBar, BorderLayout.CENTER);
        
        // Show dialog in a separate thread
        new Thread(() -> {
            progressDialog.setVisible(true);
        }).start();
        
        // Send to group members
        Set<ClientHandler> groupMembers = groups.get(groupName);
        List<ClientHandler> failedClients = new ArrayList<>();
        
        for (ClientHandler client : groupMembers) {
            try {
                // Send voice message header
                client.sendMessage(VOICE_MSG_HEADER + fileName + ":" + fileSize);
                
                // Add a small delay to ensure the header is processed
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    // Ignore
                }
                
                // Send file data
                FileInputStream fis = new FileInputStream(voiceFile);
                byte[] buffer = new byte[BUFFER_SIZE];
                int bytesRead;
                long totalBytesRead = 0;
                
                while ((bytesRead = fis.read(buffer)) != -1) {
                    client.sendData(buffer, 0, bytesRead);
                    
                    // Update progress
                    totalBytesRead += bytesRead;
                    final int progress = (int) ((totalBytesRead * 100) / fileSize);
                    SwingUtilities.invokeLater(() -> {
                        progressBar.setValue(progress);
                        progressBar.setString("Sending: " + progress + "%");
                    });
                }
                
                fis.close();
            } catch (IOException e) {
                logMessage("Error sending voice message to client: " + e.getMessage());
                failedClients.add(client);
            }
        }
        
        // Close progress dialog
        SwingUtilities.invokeLater(() -> {
            progressDialog.dispose();
        });
        
        // Remove failed clients
        for (ClientHandler client : failedClients) {
            clients.remove(client);
            for (Set<ClientHandler> members : groups.values()) {
                members.remove(client);
            }
            logMessage("Client disconnected: " + client.getClientAddress());
        }
    }
    
    private String encryptMessage(String message, String key) throws Exception {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        byte[] keyBytes = sha.digest(key.getBytes("UTF-8"));
        keyBytes = Arrays.copyOf(keyBytes, 16);
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");

        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = cipher.doFinal(message.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }
    
    private void sendToGroup(String message, String groupName) {
        if (!groups.containsKey(groupName)) {
            logMessage("Group not found: " + groupName);
            return;
        }
        
        Set<ClientHandler> groupMembers = groups.get(groupName);
        List<ClientHandler> disconnectedClients = new ArrayList<>();
        
        for (ClientHandler client : groupMembers) {
            if (!client.sendMessage(message)) {
                disconnectedClients.add(client);
            }
        }
        
        // Remove disconnected clients
        for (ClientHandler client : disconnectedClients) {
            clients.remove(client);
            for (Set<ClientHandler> members : groups.values()) {
                members.remove(client);
            }
            logMessage("Client disconnected: " + client.getClientAddress());
        }
    }
    
    private void sendFileToGroup(File file, String groupName) throws IOException {
        if (!groups.containsKey(groupName)) {
            logMessage("Group not found: " + groupName);
            return;
        }
        
        String fileName = file.getName();
        long fileSize = file.length();
        
        // Check if it's an image
        boolean isImage = isImageFile(fileName);
        
        // Log what we're sending
        logMessage("Sending " + (isImage ? "image" : "file") + " to group " + groupName + ": " + fileName + " (" + fileSize + " bytes)");
        
        // Show progress dialog
        JDialog progressDialog = new JDialog(this, "Sending File", true);
        progressDialog.setLayout(new BorderLayout());
        progressDialog.setSize(300, 100);
        progressDialog.setLocationRelativeTo(this);
        
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setString("Sending: 0%");
        
        JLabel fileLabel = new JLabel("Sending: " + fileName);
        fileLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        progressDialog.add(fileLabel, BorderLayout.NORTH);
        progressDialog.add(progressBar, BorderLayout.CENTER);
        
        // Show dialog in a separate thread
        new Thread(() -> {
            progressDialog.setVisible(true);
        }).start();
        
        // Send to group members
        Set<ClientHandler> groupMembers = groups.get(groupName);
        List<ClientHandler> failedClients = new ArrayList<>();
        
        for (ClientHandler client : groupMembers) {
            try {
                // Send file header
                String header = isImage ? IMAGE_TRANSFER_HEADER : FILE_TRANSFER_HEADER;
                client.sendMessage(header + fileName + ":" + fileSize);
                
                // Add a small delay to ensure the header is processed
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    // Ignore
                }
                
                // Send file data
                FileInputStream fis = new FileInputStream(file);
                byte[] buffer = new byte[BUFFER_SIZE];
                int bytesRead;
                long totalBytesRead = 0;
                
                while ((bytesRead = fis.read(buffer)) != -1) {
                    client.sendData(buffer, 0, bytesRead);
                    
                    // Update progress
                    totalBytesRead += bytesRead;
                    final int progress = (int) ((totalBytesRead * 100) / fileSize);
                    SwingUtilities.invokeLater(() -> {
                        progressBar.setValue(progress);
                        progressBar.setString("Sending: " + progress + "%");
                    });
                }
                
                fis.close();
            } catch (IOException e) {
                logMessage("Error sending file to client: " + e.getMessage());
                failedClients.add(client);
            }
        }
        
        // Close progress dialog
        SwingUtilities.invokeLater(() -> {
            progressDialog.dispose();
        });
        
        // Remove failed clients
        for (ClientHandler client : failedClients) {
            clients.remove(client);
            for (Set<ClientHandler> members : groups.values()) {
                members.remove(client);
            }
            logMessage("Client disconnected: " + client.getClientAddress());
        }
    }
    
    private boolean isImageFile(String fileName) {
        String lowerName = fileName.toLowerCase();
        return lowerName.endsWith(".jpg") || lowerName.endsWith(".jpeg") || 
               lowerName.endsWith(".png") || lowerName.endsWith(".gif") || 
               lowerName.endsWith(".bmp");
    }
    
    private void sendFile(File file) throws IOException {
        String fileName = file.getName();
        long fileSize = file.length();
        
        // Check if it's an image
        boolean isImage = isImageFile(fileName);
        
        // Log what we're sending
        logMessage("Sending " + (isImage ? "image" : "file") + ": " + fileName + " (" + fileSize + " bytes)");
        
        // Show progress dialog
        JDialog progressDialog = new JDialog(this, "Sending File", true);
        progressDialog.setLayout(new BorderLayout());
        progressDialog.setSize(300, 100);
        progressDialog.setLocationRelativeTo(this);
        
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setString("Sending: 0%");
        
        JLabel fileLabel = new JLabel("Sending: " + fileName);
        fileLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        progressDialog.add(fileLabel, BorderLayout.NORTH);
        progressDialog.add(progressBar, BorderLayout.CENTER);
        
        // Show dialog in a separate thread
        new Thread(() -> {
            progressDialog.setVisible(true);
        }).start();
        
        // Send to all clients
        List<ClientHandler> failedClients = new ArrayList<>();
        
        for (ClientHandler client : clients) {
            try {
                // Send file header
                String header = isImage ? IMAGE_TRANSFER_HEADER : FILE_TRANSFER_HEADER;
                client.sendMessage(header + fileName + ":" + fileSize);
                
                // Add a small delay to ensure the header is processed
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    // Ignore
                }
                
                // Send file data
                FileInputStream fis = new FileInputStream(file);
                byte[] buffer = new byte[BUFFER_SIZE];
                int bytesRead;
                long totalBytesRead = 0;
                
                while ((bytesRead = fis.read(buffer)) != -1) {
                    client.sendData(buffer, 0, bytesRead);
                    
                    // Update progress
                    totalBytesRead += bytesRead;
                    final int progress = (int) ((totalBytesRead * 100) / fileSize);
                    SwingUtilities.invokeLater(() -> {
                        progressBar.setValue(progress);
                        progressBar.setString("Sending: " + progress + "%");
                    });
                }
                
                fis.close();
            } catch (IOException e) {
                logMessage("Error sending file to client: " + e.getMessage());
                failedClients.add(client);
            }
        }
        
        // Close progress dialog
        SwingUtilities.invokeLater(() -> {
            progressDialog.dispose();
        });
        
        // Remove failed clients
        for (ClientHandler client : failedClients) {
            clients.remove(client);
            for (Set<ClientHandler> members : groups.values()) {
                members.remove(client);
            }
            logMessage("Client disconnected: " + client.getClientAddress());
        }
    }
    
    private void broadcastMessage(String message) {
        List<ClientHandler> disconnectedClients = new ArrayList<>();
        
        for (ClientHandler client : clients) {
            if (!client.sendMessage(message)) {
                disconnectedClients.add(client);
            }
        }
        
        // Remove disconnected clients
        for (ClientHandler client : disconnectedClients) {
            clients.remove(client);
            for (Set<ClientHandler> members : groups.values()) {
                members.remove(client);
            }
            logMessage("Client disconnected: " + client.getClientAddress());
        }
    }
    
    private void logMessage(String message) {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        String timestamp = sdf.format(new Date());
        
        SwingUtilities.invokeLater(() -> {
            msgArea.append("[" + timestamp + "] " + message + "\n");
            // Auto-scroll to bottom
            msgArea.setCaretPosition(msgArea.getDocument().getLength());
        });
    }
    
    // Inner class to store received file information
    private class ReceivedFile {
        private String type;
        private String fileName;
        private long fileSize;
        private String senderAddress;
        private String timestamp;
        private String filePath;
        
        public ReceivedFile(String type, String fileName, long fileSize, String senderAddress, String timestamp, String filePath) {
            this.type = type;
            this.fileName = fileName;
            this.fileSize = fileSize;
            this.senderAddress = senderAddress;
            this.timestamp = timestamp;
            this.filePath = filePath;
        }
        
        public String getType() { return type; }
        public String getFileName() { return fileName; }
        public long getFileSize() { return fileSize; }
        public String getSenderAddress() { return senderAddress; }
        public String getTimestamp() { return timestamp; }
        public String getFilePath() { return filePath; }
    }
    
    // Inner class to handle client connections
    private class ClientHandler implements Runnable {
        private Socket socket;
        private UTF8DataInputStream din;
        private UTF8DataOutputStream dout;
        private String clientAddress;
        private String clientName; // Add this field
        private boolean isConnected = true;
        private String publicKey;
        
        
        // Update constructor to initialize clientName
        public ClientHandler(Socket socket) {
            this.socket = socket;
            this.clientAddress = socket.getInetAddress().getHostAddress();

            try {
                din = new UTF8DataInputStream(socket.getInputStream());
                dout = new UTF8DataOutputStream(socket.getOutputStream());

                // Add timeout for reading username
                socket.setSoTimeout(5000); // 5 second timeout
                this.clientName = din.readUTF();
                socket.setSoTimeout(0); // Remove timeout
                
                logMessage("Client connected: " + clientName + " (" + clientAddress + ")");
                isConnected = true;
                
            } catch (IOException e) {
                logMessage("Error setting up client handler: " + e.getMessage());
                isConnected = false;
            }
        }
        
        // Add getter for clientName
        public String getClientName() {
            return clientName;
        }
   
     // Add this method to Chat_server.java
        public void printClientList() {
            logMessage("=== Current Clients ===");
            for (ClientHandler client : clients) {
                logMessage("Client: " + client.getClientName() + " (" + client.getClientAddress() + ")");
            }
            logMessage("=====================");
        }

        public void checkCallServerStatus() {
            if (callServer == null) {
                logMessage("Call server is not initialized");
            } else if (callServer.isRunning()) {
                logMessage("Call server is running on port " + (port + 1));
            } else {
                logMessage("Call server is initialized but not running");
            }
        }

        @Override
        public void run() {
            try {
                while (isConnected) {
                    String message = din.readUTF();
                    
                    // Check message type
                    if (message.startsWith(FILE_TRANSFER_HEADER)) {
                        receiveFile(message.substring(FILE_TRANSFER_HEADER.length()), false);
                    }
                    else if (message.equals("DEBUG_CLIENTS")) {
                        printClientList();
                    }
                    else if (message.equals("DEBUG_CALL_SERVER")) {
                        checkCallServerStatus();
                    }
                    // Check message type
                    else if (message.startsWith("RSA_PUBLIC_KEY:")) {
                        // Store client's public key
                        publicKey = message.substring("RSA_PUBLIC_KEY:".length());
                        clientPublicKeys.put(clientAddress, publicKey);
                        
                        // Send server's public key
                        sendMessage("RSA_PUBLIC_KEY:" + CryptoUtils.getPublicKeyBase64(serverKeyPair));
                        
                        logMessage("Exchanged RSA keys with client: " + clientAddress);
                    }
                    else if (message.startsWith("REGISTER:")) {
                        // Format: REGISTER:username
                        String username = message.substring("REGISTER:".length());
                        this.clientName = username;
                        logMessage("Client registered: " + username + " (" + clientAddress + ")");
                        
                        // Send confirmation to client
                        sendMessage("REGISTERED:" + username);
                        
                        // Send client list to all clients
                        updateClientList();
                    }
                    else if (message.startsWith("HYBRID_ENCRYPTED:")) {
                        // Decrypt hybrid encrypted message
                        String encryptedData = message.substring("HYBRID_ENCRYPTED:".length());
                        CryptoUtils.HybridEncryptedData hybridData = CryptoUtils.HybridEncryptedData.fromString(encryptedData);
                        
                        try {
                            String decryptedMessage = CryptoUtils.hybridDecrypt(
                                hybridData, CryptoUtils.getPrivateKeyBase64(serverKeyPair));
                            
                            logMessage("Received encrypted message from client (" + clientAddress + "): " + decryptedMessage);
                            
                            // Forward to all other clients
                            forwardToAllExcept(message, this);
                        } catch (Exception e) {
                            logMessage("Error decrypting message: " + e.getMessage());
                        }
                    }
                    else if (message.startsWith("VOICE_CALL_REQUEST:")) {
                        // Format: VOICE_CALL_REQUEST:targetUsername
                        String targetUsername = message.substring("VOICE_CALL_REQUEST:".length());
                        logMessage("Voice call request from " + clientName + " to " + targetUsername);
                        
                        // Find the target client by username
                        ClientHandler targetClient = null;
                        for (ClientHandler client : clients) {
                            if (client.getClientName().equals(targetUsername)) {
                                targetClient = client;
                                break;
                            }
                        }
                        
                        if (targetClient != null) {
                            // Forward the call request to the target client with caller's name
                            targetClient.sendMessage("VOICE_CALL_REQUEST:" + clientName);
                            logMessage("Forwarded call request to " + targetUsername);
                        } else {
                            // Target client not found
                            sendMessage("VOICE_CALL_ERROR:Target client not found");
                            logMessage("Target client not found: " + targetUsername);
                        }
                    }
                    else if (message.startsWith("VOICE_CALL_ACCEPT:")) {
                        // Format: VOICE_CALL_ACCEPT:callerUsername
                        String callerUsername = message.substring("VOICE_CALL_ACCEPT:".length());
                        
                        // Find the caller client by username
                        ClientHandler callerClient = null;
                        for (ClientHandler client : clients) {
                            if (client.getClientName().equals(callerUsername)) {
                                callerClient = client;
                                break;
                            }
                        }
                        
                        if (callerClient != null) {
                            // Notify the caller that the call was accepted
                            // Include IP address for direct connection
                            callerClient.sendMessage("VOICE_CALL_ACCEPTED:" + clientName + ":" + clientAddress);
                            logMessage("Call accepted: " + callerUsername + " -> " + clientName);
                        } else {
                            sendMessage("VOICE_CALL_ERROR:Caller not found");
                            logMessage("Caller not found: " + callerUsername);
                        }
                    }
                    else if (message.startsWith("VOICE_CALL_REJECT:")) {
                        // Format: VOICE_CALL_REJECT:callerUsername
                        String callerUsername = message.substring("VOICE_CALL_REJECT:".length());
                        
                        // Find the caller client by username
                        ClientHandler callerClient = null;
                        for (ClientHandler client : clients) {
                            if (client.getClientName().equals(callerUsername)) {
                                callerClient = client;
                                break;
                            }
                        }
                        
                        if (callerClient != null) {
                            // Notify the caller that the call was rejected
                            callerClient.sendMessage("VOICE_CALL_REJECTED:" + clientName);
                            logMessage("Call rejected: " + callerUsername + " -> " + clientName);
                        }
                    }
                    else if (message.startsWith(VOICE_MSG_HEADER)) {
                        receiveVoiceMessage(message.substring(VOICE_MSG_HEADER.length()));
                    }
                    else if (message.startsWith(STEGO_IMAGE_HEADER)) {
                        receiveStegoImage(message.substring(STEGO_IMAGE_HEADER.length()));
                    }
                    else if (message.startsWith(IMAGE_TRANSFER_HEADER)) {
                        receiveFile(message.substring(IMAGE_TRANSFER_HEADER.length()), true);
                    }
                    else if (message.startsWith(ENCRYPTED_MSG_HEADER)) {
                        // Forward encrypted message to all clients
                        logMessage("Received encrypted message from client: " + clientAddress);
                        forwardToAllExcept(message, this);
                    }
                    else if (message.startsWith(STEGO_IMAGE_HEADER)) {
                        receiveStegoImage(message.substring(STEGO_IMAGE_HEADER.length()));
                    }
                    else if (message.startsWith(GROUP_MSG_HEADER)) {
                        // Parse group message
                        logMessage("Received group message: " + message.substring(GROUP_MSG_HEADER.length()));
                        forwardToAllExcept(message, this);
                        String groupInfo = message.substring(GROUP_MSG_HEADER.length());
                        String[] parts = groupInfo.split(":", 3);
                        if (parts.length == 3) {
                            String groupName = parts[0];
                            String senderName = parts[1];
                            String groupMessage = parts[2];
                            
                            logMessage("Received group message for " + groupName + " from " + senderName + ": " + groupMessage);
                            
                            // Forward to all members of the group except sender
                            if (groups.containsKey(groupName)) {
                                for (ClientHandler client : groups.get(groupName)) {
                                    if (client != this) {
                                        client.sendMessage(message);
                                    }
                                }
                            }
                        }
                    }
                    // New handler for voice messages
                    else if (message.startsWith(VOICE_MSG_HEADER)) {
                        receiveVoiceMessage(message.substring(VOICE_MSG_HEADER.length()));
                    }
                    else {
                        // Regular message
                        logMessage("Client (" + clientAddress + "): " + message);
                        
                        // Forward message to all other clients
                        forwardToAllExcept(message, this);
                    }
                }
            } catch (IOException e) {
                // Client disconnected or error occurred
                isConnected = false;
                clients.remove(this);
                
                // Remove from all groups
                for (Set<ClientHandler> groupMembers : groups.values()) {
                    groupMembers.remove(this);
                }
                
                logMessage("Client disconnected: " + clientAddress);
            } finally {
                close();
            }
        }
        
        private void updateClientList() {
            StringBuilder clientList = new StringBuilder("CLIENT_LIST:");
            for (ClientHandler client : clients) {
                if (client.getClientName() != null && !client.getClientName().equals("Unknown")) {
                    clientList.append(client.getClientName()).append(",");
                }
            }
            
            // Remove trailing comma if exists
            if (clientList.charAt(clientList.length() - 1) == ',') {
                clientList.deleteCharAt(clientList.length() - 1);
            }
            
            // Send to all clients
            broadcastMessage(clientList.toString());
        }
        
        private void forwardToAllExcept(String message, ClientHandler sender) {
            List<ClientHandler> disconnectedClients = new ArrayList<>();
            
            for (ClientHandler client : clients) {
                if (client != sender) {
                    if (!client.sendMessage(message)) {
                        disconnectedClients.add(client);
                    }
                }
            }
            
            // Remove disconnected clients
            for (ClientHandler client : disconnectedClients) {
                clients.remove(client);
                for (Set<ClientHandler> members : groups.values()) {
                    members.remove(client);
                }
                logMessage("Client disconnected: " + client.getClientAddress());
            }
        }
        
        private void receiveFile(String fileInfo, boolean isImage) {
            try {
                // Parse file info
                String[] parts = fileInfo.split(":", 2);
                String fileName = parts[0];
                long fileSize = Long.parseLong(parts[1]);
                
                logMessage("Receiving " + (isImage ? "image" : "file") + " from client: " + fileName + " (" + fileSize + " bytes)");
                
                // Create file in temp directory
                File outputFile = new File(TEMP_DIRECTORY + fileName);
                FileOutputStream fos = new FileOutputStream(outputFile);
                
                // Receive file data
                byte[] buffer = new byte[BUFFER_SIZE];
                int bytesRead;
                long totalBytesRead = 0;
                
                while (totalBytesRead < fileSize) {
                    bytesRead = din.read(buffer, 0, (int) Math.min(buffer.length, fileSize - totalBytesRead));
                    if (bytesRead == -1) break;
                    
                    fos.write(buffer, 0, bytesRead);
                    totalBytesRead += bytesRead;
                }
                
                fos.close();
                
                logMessage("File received and saved to " + outputFile.getAbsolutePath());
                
                // Add to received files list
                String type = isImage ? "Image" : determineFileType(fileName);
                String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
                receivedFiles.add(new ReceivedFile(type, fileName, fileSize, clientAddress, timestamp, outputFile.getAbsolutePath()));
                
                // Forward file to all other clients
                for (ClientHandler client : clients) {
                    if (client != this) {
                        try {
                            // Send file header
                            String header = isImage ? IMAGE_TRANSFER_HEADER : FILE_TRANSFER_HEADER;
                            client.sendMessage(header + fileName + ":" + fileSize);
                            
                            // Add a small delay to ensure the header is processed
                            try {
                                Thread.sleep(100);
                            } catch (InterruptedException e) {
                                // Ignore
                            }
                            
                            // Send file data
                            FileInputStream fis = new FileInputStream(outputFile);
                            while ((bytesRead = fis.read(buffer)) != -1) {
                                client.sendData(buffer, 0, bytesRead);
                            }
                            fis.close();
                            
                            logMessage("File forwarded to client: " + client.getClientAddress());
                        } catch (IOException e) {
                            logMessage("Error forwarding file to client: " + e.getMessage());
                        }
                    }
                }
                
            } catch (IOException e) {
                logMessage("Error receiving file: " + e.getMessage());
                e.printStackTrace();
            }
        }
        
        
        // New method to handle voice messages
        private void receiveVoiceMessage(String voiceInfo) {
            try {
                // Parse voice info
                String[] parts = voiceInfo.split(":", 2);
                String fileName = parts[0];
                long fileSize = Long.parseLong(parts[1]);
                
                logMessage("Receiving voice message from client: " + fileName + " (" + fileSize + " bytes)");
                
                // Create file in temp directory
                File outputFile = new File(TEMP_DIRECTORY + fileName);
                FileOutputStream fos = new FileOutputStream(outputFile);
                
                // Receive file data
                byte[] buffer = new byte[BUFFER_SIZE];
                int bytesRead;
                long totalBytesRead = 0;
                
                while (totalBytesRead < fileSize) {
                    bytesRead = din.read(buffer, 0, (int) Math.min(buffer.length, fileSize - totalBytesRead));
                    if (bytesRead == -1) break;
                    
                    fos.write(buffer, 0, bytesRead);
                    totalBytesRead += bytesRead;
                }
                
                fos.close();
                
                logMessage("Voice message received and saved to " + outputFile.getAbsolutePath());
                
                // Add to received files list
                String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
                receivedFiles.add(new ReceivedFile("Voice", fileName, fileSize, clientAddress, timestamp, outputFile.getAbsolutePath()));
                
                // Forward voice message to all other clients
                for (ClientHandler client : clients) {
                    if (client != this) {
                        try {
                            // Send voice message header
                            client.sendMessage(VOICE_MSG_HEADER + fileName + ":" + fileSize);
                            
                            // Add a small delay to ensure the header is processed
                            try {
                                Thread.sleep(100);
                            } catch (InterruptedException e) {
                                // Ignore
                            }
                            
                            // Send file data
                            FileInputStream fis = new FileInputStream(outputFile);
                            while ((bytesRead = fis.read(buffer)) != -1) {
                                client.sendData(buffer, 0, bytesRead);
                            }
                            fis.close();
                            
                            logMessage("Voice message forwarded to client: " + client.getClientAddress());
                        } catch (IOException e) {
                            logMessage("Error forwarding voice message to client: " + e.getMessage());
                        }
                    }
                }
                
            } catch (IOException e) {
                logMessage("Error receiving voice message: " + e.getMessage());
                e.printStackTrace();
            }
        }
        
        private void receiveStegoImage(String imageInfo) {
            try {
                // Parse image info
                String[] parts = imageInfo.split(":", 2);
                String fileName = parts[0];
                long fileSize = Long.parseLong(parts[1]);
                
                logMessage("Receiving steganography image from client: " + fileName + " (" + fileSize + " bytes)");
                
                // Create file in temp directory
                File outputFile = new File(TEMP_DIRECTORY + fileName);
                FileOutputStream fos = new FileOutputStream(outputFile);
                
                // Receive file data
                byte[] buffer = new byte[BUFFER_SIZE];
                int bytesRead;
                long totalBytesRead = 0;
                
                while (totalBytesRead < fileSize) {
                    bytesRead = din.read(buffer, 0, (int) Math.min(buffer.length, fileSize - totalBytesRead));
                    if (bytesRead == -1) break;
                    
                    fos.write(buffer, 0, bytesRead);
                    totalBytesRead += bytesRead;
                }
                
                fos.close();
                
                logMessage("Steganography image received and saved to " + outputFile.getAbsolutePath());
                
                // Add to received files list
                String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
                receivedFiles.add(new ReceivedFile("Stego Image", fileName, fileSize, clientAddress, timestamp, outputFile.getAbsolutePath()));
                
                // Try to extract hidden message for server logs
                try {
                    String hiddenMessage = extractMessageFromImage(outputFile);
                    if (hiddenMessage != null && !hiddenMessage.isEmpty()) {
                        logMessage("Hidden message found in image: " + hiddenMessage);
                    }
                } catch (Exception e) {
                    // Just log the attempt, don't stop processing if extraction fails
                    logMessage("Attempted to extract hidden message but failed: " + e.getMessage());
                }
                
                // Forward steganography image to all other clients
                for (ClientHandler client : clients) {
                    if (client != this) {
                        try {
                            client.sendMessage(STEGO_IMAGE_HEADER + fileName + ":" + fileSize);
                            
                            // Add a small delay to ensure the header is processed
                            try {
                                Thread.sleep(100);
                            } catch (InterruptedException e) {
                                // Ignore
                            }
                            
                            // Send file data
                            FileInputStream fis = new FileInputStream(outputFile);
                            while ((bytesRead = fis.read(buffer)) != -1) {
                                client.sendData(buffer, 0, bytesRead);
                            }
                            fis.close();
                            
                            logMessage("Steganography image forwarded to client: " + client.getClientAddress());
                        } catch (IOException e) {
                            logMessage("Error forwarding steganography image to client: " + e.getMessage());
                        }
                    }
                }
                
            } catch (IOException e) {
                logMessage("Error receiving steganography image: " + e.getMessage());
                e.printStackTrace();
            }
        }
        
        // Basic steganography extraction method
        private String extractMessageFromImage(File imageFile) throws IOException {
            // Load the steganography image
            BufferedImage stegoImage = ImageIO.read(imageFile);
            if (stegoImage == null) {
                return null;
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
        
        public boolean sendMessage(String message) {
            if (!isConnected) return false;
            
            try {
                dout.writeUTF(message);
                dout.flush(); // Ensure data is sent immediately
                return true;
            } catch (IOException e) {
                isConnected = false;
                return false;
            }
        }
        
        public void sendData(byte[] data, int offset, int length) throws IOException {
            if (!isConnected) return;
            
            try {
                dout.write(data, offset, length);
                dout.flush(); // Ensure data is sent immediately
            } catch (IOException e) {
                isConnected = false;
                throw e;
            }
        }
        
        public String getClientAddress() {
            return clientAddress;
        }
        
        public void close() {
            isConnected = false;
            try {
                if (din != null) din.close();
                if (dout != null) dout.close();
                if (socket != null) socket.close();
            } catch (IOException e) {
                logMessage("Error closing client connection: " + e.getMessage());
            }
        }
    }
}
