package Chat_sever;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import javax.swing.JOptionPane;

public class chat_Travel extends JPanel {

    private static final long serialVersionUID = 1L;
    private JTextField messageField;
    private JTextPane chatPane;
    private File selectedFile = null;
    private JPanel emojiPanel;
    private JLabel attachmentStatusLabel;
    private JPanel contactsPanel;
    private JPanel chatContainer;
    private JScrollPane chatScrollPane;
    private JPanel userInfoPanel;
    private JLabel onlineStatusLabel;
    private JTabbedPane chatTabs;
    private JPanel mainChatPanel;
    private JCheckBox encryptionToggle;
    private JPasswordField encryptionKeyField;
    private JButton stegoButton;
    private JButton voiceButton; // New voice button
    private JPanel leftPanel; // Class field declaration
    
    // Socket
    private Socket socket;
    private DataOutputStream dout;
    private DataInputStream din;
    
    // Colors and styling
    private final Color PRIMARY_COLOR = new Color(56, 142, 233);
    private final Color SECONDARY_COLOR = new Color(240, 242, 245);
    private final Color ACCENT_COLOR = new Color(24, 119, 242);
    private final Color TEXT_COLOR = new Color(5, 5, 5);
    private final Color SENT_BUBBLE_COLOR = new Color(0, 132, 255);
    private final Color RECEIVED_BUBBLE_COLOR = new Color(241, 241, 241);
    private final Font DEFAULT_FONT = new Font("Segoe UI Emoji", Font.PLAIN, 14);
    private final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 16);
    
    
    private VoiceCallManager voiceCallManager;
    private KeyPair clientKeyPair;
    private String serverPublicKey;
    private boolean isKeyExchangeComplete = false;
    private boolean isRecordingVoice = false;
    private File tempVoiceFile = null;
    private VoiceRecorder voiceRecorder = new VoiceRecorder();
    
    // Enhanced emoji map with categories
    private static final Map<String, List<String>> EMOJI_CATEGORIES = new HashMap<>();
    static {
        // Smileys & Emotion
        List<String> smileys = new ArrayList<>();
        smileys.add("😀"); smileys.add("😃"); smileys.add("😄"); smileys.add("😁");
        smileys.add("😆"); smileys.add("😅"); smileys.add("😂"); smileys.add("🤣");
        smileys.add("😊"); smileys.add("😇"); smileys.add("🙂"); smileys.add("🙃");
        smileys.add("😉"); smileys.add("😌"); smileys.add("😍"); smileys.add("🥰");
        EMOJI_CATEGORIES.put("Smileys", smileys);
        
        // Gestures & People
        List<String> gestures = new ArrayList<>();
        gestures.add("👍"); gestures.add("👎"); gestures.add("👌"); gestures.add("✌️");
        gestures.add("🤞"); gestures.add("🤟"); gestures.add("🤘"); gestures.add("👏");
        gestures.add("🙌"); gestures.add("👐"); gestures.add("🤲"); gestures.add("🤝");
        gestures.add("🙏"); gestures.add("✍️"); gestures.add("💪"); gestures.add("🦾");
        EMOJI_CATEGORIES.put("Gestures", gestures);
        
        // Animals & Nature
        List<String> animals = new ArrayList<>();
        animals.add("🐶"); animals.add("🐱"); animals.add("🐭"); animals.add("🐹");
        animals.add("🐰"); animals.add("🦊"); animals.add("🐻"); animals.add("🐼");
        animals.add("🐨"); animals.add("🐯"); animals.add("🦁"); animals.add("🐮");
        animals.add("🐷"); animals.add("🐸"); animals.add("🐵"); animals.add("🐔");
        EMOJI_CATEGORIES.put("Animals", animals);
        
        // Food & Drink
        List<String> food = new ArrayList<>();
        food.add("🍎"); food.add("🍐"); food.add("🍊"); food.add("🍋");
        food.add("🍌"); food.add("🍉"); food.add("🍇"); food.add("🍓");
        food.add("🍈"); food.add("🍒"); food.add("🍑"); food.add("🥭");
        food.add("🍍"); food.add("🥥"); food.add("🥝"); food.add("🍅");
        EMOJI_CATEGORIES.put("Food", food);
        
        // Travel & Places
        List<String> travel = new ArrayList<>();
        travel.add("🚗"); travel.add("🚕"); travel.add("🚙"); travel.add("🚌");
        travel.add("🚎"); travel.add("🏎️"); travel.add("🚓"); travel.add("🚑");
        travel.add("🚒"); travel.add("🚐"); travel.add("🛻"); travel.add("🚚");
        travel.add("🚛"); travel.add("🚜"); travel.add("🛵"); travel.add("🏍️");
        EMOJI_CATEGORIES.put("Travel", travel);
    }
    
    // Mock data for contacts and groups
    private List<Contact> contacts = new ArrayList<>();
    private List<Group> groups = new ArrayList<>();
    private Contact currentContact;
    private Group currentGroup;
    private boolean isGroupChat = false;
    
    // Connection status
    private boolean isConnected = false;
    
    // File transfer constants
    private static final String FILE_TRANSFER_HEADER = "FILE_TRANSFER:";
    private static final String IMAGE_TRANSFER_HEADER = "IMAGE_TRANSFER:";
    private static final String ENCRYPTED_MSG_HEADER = "ENCRYPTED:";
    private static final String STEGO_IMAGE_HEADER = "STEGO_IMAGE:";
    private static final String GROUP_MSG_HEADER = "GROUP_MSG:";
    private static final String VOICE_MSG_HEADER = "VOICE_MSG:";
    private static final int BUFFER_SIZE = 4096;
    private static final String TEMP_DIRECTORY = "temp/";
    
    // Map to store received files and images for later access
    private Map<String, File> receivedFiles = new ConcurrentHashMap<>();
    
    // Encryption key
    private String encryptionKey = "123456"; // Default key
	private JButton settingsButton;

    public chat_Travel() {
    	System.out.println("Initializing chat_Travel...");
        // Initialize mock data
        initializeMockData();
        
        // Create temp directory if it doesn't exist
        File tempDir = new File(TEMP_DIRECTORY);
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }
        
        // Set up the panel
        setBounds(0, 103, 1183, 673);
        setBorder(null);
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        // Create main components
        createLeftPanel();
        createRightPanel();
        
        // Connect to server
        connectToServer();
    }
    
    private void initializeMockData() {
        // Initialize contacts
        contacts.add(new Contact("Travel Guide", "Online", null));
        contacts.add(new Contact("Local Expert", "Last seen 5m ago", null));
        contacts.add(new Contact("Tour Group", "3 members online", null));
        contacts.add(new Contact("Hotel Support", "Available 24/7", null));
        contacts.add(new Contact("Transportation", "Online", null));
        
        // Initialize groups
        List<String> members1 = new ArrayList<>();
        members1.add("You");
        members1.add("Travel Guide");
        members1.add("Local Expert");
        groups.add(new Group("Travel Planning", members1));
        
        List<String> members2 = new ArrayList<>();
        members2.add("You");
        members2.add("Hotel Support");
        members2.add("Transportation");
        groups.add(new Group("Accommodation", members2));
        
        currentContact = contacts.get(0);
    }
    
    private void createLeftPanel() {
        // Left panel (contacts and user profile)
        // Use the class field instead of creating a local variable
        leftPanel = new JPanel();
        leftPanel.setLayout(new BorderLayout());
        leftPanel.setPreferredSize(new Dimension(300, getHeight()));
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(220, 220, 220)));
        
        // User profile section at top
        JPanel profilePanel = new JPanel();
        profilePanel.setLayout(new BorderLayout());
        profilePanel.setBackground(Color.WHITE);
        profilePanel.setPreferredSize(new Dimension(300, 80));
        profilePanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));
        
        // Create avatar label with text instead of image
        JLabel userAvatar = createAvatarLabel("U", new Color(56, 142, 233));
        userAvatar.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));
        
        JPanel userTextPanel = new JPanel();
        userTextPanel.setLayout(new GridLayout(2, 1));
        userTextPanel.setBackground(Color.WHITE);
        
        JLabel userName = new JLabel("Your Name");
        userName.setFont(HEADER_FONT);
        
        onlineStatusLabel = new JLabel("Offline");
        onlineStatusLabel.setForeground(Color.GRAY);
        onlineStatusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        userTextPanel.add(userName);
        userTextPanel.add(onlineStatusLabel);
        
        settingsButton = new JButton("❁");
        settingsButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        settingsButton.setBorderPainted(false);
        settingsButton.setContentAreaFilled(false);
        settingsButton.setFocusPainted(false);
        settingsButton.setPreferredSize(new Dimension(50, 50));
        settingsButton.addActionListener(e -> showSettingsDialog());
        
        profilePanel.add(userAvatar, BorderLayout.WEST);
        profilePanel.add(userTextPanel, BorderLayout.CENTER);
        profilePanel.add(settingsButton, BorderLayout.EAST);
        
        // Search bar
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new BorderLayout());
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        searchPanel.setBackground(Color.WHITE);
        
        JTextField searchField = new JTextField("Search contacts...");
        searchField.setForeground(Color.GRAY);
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        searchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (searchField.getText().equals("Search contacts...")) {
                    searchField.setText("");
                    searchField.setForeground(Color.BLACK);
                }
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Search contacts...");
                    searchField.setForeground(Color.GRAY);
                }
            }
        });
        
        searchPanel.add(searchField, BorderLayout.CENTER);
        
        // Tabs for Contacts and Groups
        JTabbedPane contactsTabs = new JTabbedPane();
        contactsTabs.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        // Contacts tab
        contactsPanel = new JPanel();
        contactsPanel.setLayout(new BoxLayout(contactsPanel, BoxLayout.Y_AXIS));
        contactsPanel.setBackground(Color.WHITE);
        
        // Add contacts to the panel
        for (Contact contact : contacts) {
            JPanel contactItem = createContactItem(contact);
            contactsPanel.add(contactItem);
        }
        
        JScrollPane contactsScrollPane = new JScrollPane(contactsPanel);
        contactsScrollPane.setBorder(null);
        contactsScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        // Groups tab
        JPanel groupsPanel = new JPanel();
        groupsPanel.setLayout(new BoxLayout(groupsPanel, BoxLayout.Y_AXIS));
        groupsPanel.setBackground(Color.WHITE);
        
        // Add groups to the panel
        for (Group group : groups) {
            JPanel groupItem = createGroupItem(group);
            groupsPanel.add(groupItem);
        }
        
        // Add "Create New Group" button
        JPanel newGroupPanel = new JPanel(new BorderLayout());
        newGroupPanel.setBackground(Color.WHITE);
        newGroupPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(240, 240, 240)),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        newGroupPanel.setMaximumSize(new Dimension(300, 50));
        
        JButton newGroupButton = new JButton("+ Create New Group");
        newGroupButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        newGroupButton.setForeground(ACCENT_COLOR);
        newGroupButton.setBorderPainted(false);
        newGroupButton.setContentAreaFilled(false);
        newGroupButton.setHorizontalAlignment(SwingConstants.LEFT);
        newGroupButton.addActionListener(e -> showCreateGroupDialog());
        
        newGroupPanel.add(newGroupButton, BorderLayout.CENTER);
        groupsPanel.add(newGroupPanel);
        
        JScrollPane groupsScrollPane = new JScrollPane(groupsPanel);
        groupsScrollPane.setBorder(null);
        groupsScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        // Add tabs
        contactsTabs.addTab("Contacts", contactsScrollPane);
        contactsTabs.addTab("Groups", groupsScrollPane);
        
        // Add components to left panel
        leftPanel.add(profilePanel, BorderLayout.NORTH);
        leftPanel.add(searchPanel, BorderLayout.CENTER);
        leftPanel.add(contactsTabs, BorderLayout.SOUTH);
        
        // Add left panel to main panel
        add(leftPanel, BorderLayout.WEST);
    }
    
    // Rest of the code remains the same...
    // I'm including the full implementation for completeness
    
    private void showSettingsDialog() {
        JDialog settingsDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Settings", true);
        settingsDialog.setLayout(new BorderLayout());
        settingsDialog.setSize(400, 300);
        settingsDialog.setLocationRelativeTo(this);
        
        JPanel settingsPanel = new JPanel();
        settingsPanel.setLayout(new BoxLayout(settingsPanel, BoxLayout.Y_AXIS));
        settingsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Encryption settings
        JPanel encryptionPanel = new JPanel(new BorderLayout(10, 10));
        encryptionPanel.setBorder(BorderFactory.createTitledBorder("Encryption Settings"));
        
        JPanel keyPanel = new JPanel(new BorderLayout(5, 0));
        JLabel keyLabel = new JLabel("Encryption Key: ");
        encryptionKeyField = new JPasswordField(encryptionKey);
        keyPanel.add(keyLabel, BorderLayout.WEST);
        keyPanel.add(encryptionKeyField, BorderLayout.CENTER);
        
        encryptionPanel.add(keyPanel, BorderLayout.CENTER);
        
        // Theme settings
        JPanel themePanel = new JPanel(new BorderLayout(10, 10));
        themePanel.setBorder(BorderFactory.createTitledBorder("Theme Settings"));
        
        String[] themes = {"Light", "Dark", "System Default"};
        JComboBox<String> themeComboBox = new JComboBox<>(themes);
        themePanel.add(new JLabel("Theme: "), BorderLayout.WEST);
        themePanel.add(themeComboBox, BorderLayout.CENTER);
        
        // Notification settings
        JPanel notificationPanel = new JPanel(new BorderLayout(10, 10));
        notificationPanel.setBorder(BorderFactory.createTitledBorder("Notification Settings"));
        
        JCheckBox soundCheckBox = new JCheckBox("Enable Sound", true);
        JCheckBox desktopCheckBox = new JCheckBox("Desktop Notifications", true);
        
        JPanel checkBoxPanel = new JPanel(new GridLayout(2, 1));
        checkBoxPanel.add(soundCheckBox);
        checkBoxPanel.add(desktopCheckBox);
        notificationPanel.add(checkBoxPanel, BorderLayout.CENTER);
        
        // Add panels to settings
        settingsPanel.add(encryptionPanel);
        settingsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        settingsPanel.add(themePanel);
        settingsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        settingsPanel.add(notificationPanel);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelButton = new JButton("Cancel");
        JButton saveButton = new JButton("Save");
        
        cancelButton.addActionListener(e -> settingsDialog.dispose());
        saveButton.addActionListener(e -> {
            // Save settings
            encryptionKey = new String(encryptionKeyField.getPassword());
            // Save other settings as needed
            settingsDialog.dispose();
        });
        
        buttonsPanel.add(cancelButton);
        buttonsPanel.add(saveButton);
        
        settingsDialog.add(settingsPanel, BorderLayout.CENTER);
        settingsDialog.add(buttonsPanel, BorderLayout.SOUTH);
        settingsDialog.setVisible(true);
    }
    
    private void showCreateGroupDialog() {
        JDialog createGroupDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Create New Group", true);
        createGroupDialog.setLayout(new BorderLayout());
        createGroupDialog.setSize(400, 400);
        createGroupDialog.setLocationRelativeTo(this);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Group name
        JPanel namePanel = new JPanel(new BorderLayout(10, 10));
        namePanel.setBorder(BorderFactory.createTitledBorder("Group Name"));
        JTextField groupNameField = new JTextField();
        namePanel.add(groupNameField, BorderLayout.CENTER);
        
        // Members selection
        JPanel membersPanel = new JPanel(new BorderLayout(10, 10));
        membersPanel.setBorder(BorderFactory.createTitledBorder("Select Members"));
        
        JPanel checkboxPanel = new JPanel();
        checkboxPanel.setLayout(new BoxLayout(checkboxPanel, BoxLayout.Y_AXIS));
        
        Map<String, JCheckBox> memberCheckboxes = new HashMap<>();
        for (Contact contact : contacts) {
            JCheckBox checkbox = new JCheckBox(contact.getName());
            memberCheckboxes.put(contact.getName(), checkbox);
            checkboxPanel.add(checkbox);
        }
        
        JScrollPane membersScrollPane = new JScrollPane(checkboxPanel);
        membersScrollPane.setPreferredSize(new Dimension(350, 200));
        membersPanel.add(membersScrollPane, BorderLayout.CENTER);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelButton = new JButton("Cancel");
        JButton createButton = new JButton("Create Group");
        
        cancelButton.addActionListener(e -> createGroupDialog.dispose());
        createButton.addActionListener(e -> {
            String groupName = groupNameField.getText().trim();
            if (groupName.isEmpty()) {
                JOptionPane.showMessageDialog(createGroupDialog, 
                    "Please enter a group name", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            List<String> selectedMembers = new ArrayList<>();
            selectedMembers.add("You"); // Always include yourself
            
            for (Map.Entry<String, JCheckBox> entry : memberCheckboxes.entrySet()) {
                if (entry.getValue().isSelected()) {
                    selectedMembers.add(entry.getKey());
                }
            }
            
            if (selectedMembers.size() <= 1) {
                JOptionPane.showMessageDialog(createGroupDialog, 
                    "Please select at least one member", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Create new group
            Group newGroup = new Group(groupName, selectedMembers);
            groups.add(newGroup);
            
            // Add to UI
            JPanel groupItem = createGroupItem(newGroup);
            
            // Find the groups panel in the interface
            Component[] components = getComponents();
            for (Component component : components) {
                if (component instanceof JPanel) {
                    JPanel leftPanel = (JPanel) component;
                    Component[] leftComponents = leftPanel.getComponents();
                    for (Component leftComponent : leftComponents) {
                        if (leftComponent instanceof JTabbedPane) {
                            JTabbedPane tabbedPane = (JTabbedPane) leftComponent;
                            if (tabbedPane.getTabCount() > 1) {
                                Component groupsComponent = tabbedPane.getComponentAt(1);
                                if (groupsComponent instanceof JScrollPane) {
                                    JScrollPane scrollPane = (JScrollPane) groupsComponent;
                                    Component view = scrollPane.getViewport().getView();
                                    if (view instanceof JPanel) {
                                        JPanel groupsPanel = (JPanel) view;
                                        // Add the new group before the "Create New Group" button
                                        groupsPanel.add(groupItem, groupsPanel.getComponentCount() - 1);
                                        groupsPanel.revalidate();
                                        groupsPanel.repaint();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            
            createGroupDialog.dispose();
        });
        
        buttonsPanel.add(cancelButton);
        buttonsPanel.add(createButton);
        
        mainPanel.add(namePanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(membersPanel);
        
        createGroupDialog.add(mainPanel, BorderLayout.CENTER);
        createGroupDialog.add(buttonsPanel, BorderLayout.SOUTH);
        createGroupDialog.setVisible(true);
    }
    
    // Helper method to create avatar labels with text
    private JLabel createAvatarLabel(String text, Color bgColor) {
        JLabel avatarLabel = new JLabel(text);
        avatarLabel.setPreferredSize(new Dimension(40, 40));
        avatarLabel.setHorizontalAlignment(JLabel.CENTER);
        avatarLabel.setVerticalAlignment(JLabel.CENTER);
        avatarLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        avatarLabel.setForeground(Color.WHITE);
        avatarLabel.setOpaque(true);
        avatarLabel.setBackground(bgColor);
        
        // Make it round-looking with rounded border
        avatarLabel.setBorder(new EmptyBorder(5, 5, 5, 5));
        
        return avatarLabel;
    }
    
    private JPanel createContactItem(Contact contact) {
        JPanel contactItem = new JPanel();
        contactItem.setLayout(new BorderLayout());
        contactItem.setBackground(Color.WHITE);
        contactItem.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(240, 240, 240)),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        contactItem.setMaximumSize(new Dimension(300, 70));
        
        // Add hover effect
        contactItem.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                contactItem.setBackground(new Color(245, 245, 245));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                contactItem.setBackground(Color.WHITE);
            }
            
            @Override
            public void mouseClicked(MouseEvent e) {
                currentContact = contact;
                isGroupChat = false;
                updateChatHeader();
                // Clear chat area and load messages for this contact
                clearChatArea();
            }
        });
        
        // Create colored avatar with first letter of contact name
        String firstLetter = contact.getName().substring(0, 1);
        Color avatarColor = getColorForName(contact.getName());
        JLabel avatar = createAvatarLabel(firstLetter, avatarColor);
        
        JPanel contactInfo = new JPanel();
        contactInfo.setLayout(new GridLayout(2, 1));
        contactInfo.setBackground(contactItem.getBackground());
        
        JLabel nameLabel = new JLabel(contact.getName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JLabel statusLabel = new JLabel(contact.getStatus());
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(Color.GRAY);
        
        contactInfo.add(nameLabel);
        contactInfo.add(statusLabel);
        
        JLabel timeLabel = new JLabel("12:30 PM");
        timeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        timeLabel.setForeground(Color.GRAY);
        
        contactItem.add(avatar, BorderLayout.WEST);
        contactItem.add(contactInfo, BorderLayout.CENTER);
        contactItem.add(timeLabel, BorderLayout.EAST);
        
        return contactItem;
    }
    
    private JPanel createGroupItem(Group group) {
        JPanel groupItem = new JPanel();
        groupItem.setLayout(new BorderLayout());
        groupItem.setBackground(Color.WHITE);
        groupItem.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(240, 240, 240)),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        groupItem.setMaximumSize(new Dimension(300, 70));
        
        // Add hover effect
        groupItem.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                groupItem.setBackground(new Color(245, 245, 245));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                groupItem.setBackground(Color.WHITE);
            }
            
            @Override
            public void mouseClicked(MouseEvent e) {
                currentGroup = group;
                isGroupChat = true;
                updateChatHeader();
                // Clear chat area and load messages for this group
                clearChatArea();
            }
        });
        
        // Create colored avatar with first letter of group name
        String firstLetter = group.getName().substring(0, 1);
        Color avatarColor = getColorForName(group.getName());
        JLabel avatar = createAvatarLabel(firstLetter, avatarColor);
        
        JPanel groupInfo = new JPanel();
        groupInfo.setLayout(new GridLayout(2, 1));
        groupInfo.setBackground(groupItem.getBackground());
        
        JLabel nameLabel = new JLabel(group.getName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JLabel membersLabel = new JLabel(group.getMembers().size() + " members");
        membersLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        membersLabel.setForeground(Color.GRAY);
        
        groupInfo.add(nameLabel);
        groupInfo.add(membersLabel);
        
        JLabel timeLabel = new JLabel("12:30 PM");
        timeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        timeLabel.setForeground(Color.GRAY);
        
        groupItem.add(avatar, BorderLayout.WEST);
        groupItem.add(groupInfo, BorderLayout.CENTER);
        groupItem.add(timeLabel, BorderLayout.EAST);
        
        return groupItem;
    }
    
    // Generate a consistent color based on the name
    private Color getColorForName(String name) {
        int hash = name.hashCode();
        // Generate pastel colors that are visually pleasing
        int r = (hash & 0xFF0000) >> 16;
        int g = (hash & 0x00FF00) >> 8;
        int b = hash & 0x0000FF;
        
        // Make  >> 16;
        g = (hash & 0x00FF00) >> 8;
        b = hash & 0x0000FF;
        
        // Make sure colors are not too light (add some saturation)
        r = Math.min(255, Math.max(100, r));
        g = Math.min(255, Math.max(100, g));
        b = Math.min(255, Math.max(100, b));
        
        return new Color(r, g, b);
    }
    
    private void createRightPanel() {
        // Right panel (chat area)
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout());
        rightPanel.setBackground(Color.WHITE);
        
        // Chat header
        userInfoPanel = new JPanel();
        userInfoPanel.setLayout(new BorderLayout());
        userInfoPanel.setBackground(Color.WHITE);
        userInfoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        userInfoPanel.setPreferredSize(new Dimension(rightPanel.getWidth(), 70));
        
        updateChatHeader();
        
        // Main chat area with tabs
        chatTabs = new JTabbedPane();
        chatTabs.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
        
        // Main chat panel
        mainChatPanel = new JPanel(new BorderLayout());
        mainChatPanel.setBackground(new Color(245, 245, 245));
        
        // Chat area
        chatContainer = new JPanel();
        chatContainer.setLayout(new BoxLayout(chatContainer, BoxLayout.Y_AXIS));
        chatContainer.setBackground(new Color(245, 245, 245));
        
        chatPane = new JTextPane();
        chatPane.setEditable(false);
        chatPane.setBackground(new Color(245, 245, 245));
        chatPane.setFont(DEFAULT_FONT);
        
        // Add right-click context menu for saving files/images
        JPopupMenu contextMenu = new JPopupMenu();
        JMenuItem saveItem = new JMenuItem("Save File/Image");
        saveItem.addActionListener(e -> {
            // Get selected text to identify which file to save
            String selectedText = chatPane.getSelectedText();
            if (selectedText != null && selectedText.contains("[") && selectedText.contains("]")) {
                saveSelectedFile(selectedText);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Please select a file or image message to save", 
                    "Save File", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        contextMenu.add(saveItem);
        
        // Add decrypt option for encrypted messages
        JMenuItem decryptItem = new JMenuItem("Decrypt Message");
        decryptItem.addActionListener(e -> {
            String selectedText = chatPane.getSelectedText();
            if (selectedText != null && selectedText.startsWith("🔒")) {
                try {
                    String encryptedText = selectedText.substring(1).trim();
                    String decryptedText = decryptMessage(encryptedText, encryptionKey);
                    JOptionPane.showMessageDialog(this, 
                        "Decrypted message: " + decryptedText, 
                        "Decrypted Message", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, 
                        "Could not decrypt message: " + ex.getMessage(), 
                        "Decryption Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Please select an encrypted message (starts with 🔒)", 
                    "Decrypt Message", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        contextMenu.add(decryptItem);
        
        // Add extract hidden data option
        JMenuItem extractItem = new JMenuItem("Extract Hidden Data");
        extractItem.addActionListener(e -> {
            String selectedText = chatPane.getSelectedText();
            if (selectedText != null && selectedText.contains("[Image received:")) {
                extractHiddenData(selectedText);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Please select an image message to extract hidden data", 
                    "Extract Data", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        contextMenu.add(extractItem);
        
        chatPane.setComponentPopupMenu(contextMenu);
        
        // Set up the document for styled text
        StyledDocument doc = chatPane.getStyledDocument();
        Style defaultStyle = StyleContext.getDefaultStyleContext().getStyle(StyleContext.DEFAULT_STYLE);
        
        Style regularStyle = doc.addStyle("regular", defaultStyle);
        StyleConstants.setFontFamily(regularStyle, "Segoe UI Emoji");
        StyleConstants.setFontSize(regularStyle, 14);
        
        chatScrollPane = new JScrollPane(chatPane);
        chatScrollPane.setBorder(null);
        chatScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        mainChatPanel.add(chatScrollPane, BorderLayout.CENTER);
        
        // Add main chat panel to tabs
        chatTabs.addTab("Chat", mainChatPanel);
        
        // Input area
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BorderLayout());
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        
        // Enhanced emoji panel with categories
        emojiPanel = new JPanel();
        emojiPanel.setLayout(new BorderLayout());
        emojiPanel.setBackground(Color.WHITE);
        emojiPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        emojiPanel.setVisible(false);
        
        // Emoji category tabs
        JTabbedPane emojiTabs = new JTabbedPane();
        emojiTabs.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
        
        // Create emoji category panels
        for (Map.Entry<String, List<String>> category : EMOJI_CATEGORIES.entrySet()) {
            JPanel categoryPanel = new JPanel(new GridLayout(0, 8, 5, 5));
            categoryPanel.setBackground(Color.WHITE);
            
            for (String emoji : category.getValue()) {
                JButton emojiButton = new JButton(emoji);
                emojiButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
                emojiButton.setBorderPainted(false);
                emojiButton.setContentAreaFilled(false);
                emojiButton.setFocusPainted(false);
                emojiButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
                emojiButton.setToolTipText(emoji);
                emojiButton.addActionListener(e -> {
                    messageField.setText(messageField.getText() + emoji);
                    messageField.requestFocus();
                });
                categoryPanel.add(emojiButton);
            }
            
            JScrollPane categoryScroll = new JScrollPane(categoryPanel);
            categoryScroll.setBorder(null);
            emojiTabs.addTab(category.getKey(), categoryScroll);
        }
        
        emojiPanel.add(emojiTabs, BorderLayout.CENTER);
        
        // Message input area with additional features
        JPanel messageInputPanel = new JPanel();
        messageInputPanel.setLayout(new BorderLayout());
        messageInputPanel.setBackground(Color.WHITE);
        
        // Left buttons panel
        JPanel leftButtonsPanel = new JPanel();
        leftButtonsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 0));
        leftButtonsPanel.setBackground(Color.WHITE);
        
        JButton emojiButton = new JButton("😊");
        emojiButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        emojiButton.setBorderPainted(false);
        emojiButton.setContentAreaFilled(false);
        emojiButton.setFocusPainted(false);
        emojiButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        emojiButton.setToolTipText("Insert Emoji");
        emojiButton.addActionListener(e -> {
            emojiPanel.setVisible(!emojiPanel.isVisible());
        });
        
        JButton attachButton = new JButton("📎");
        attachButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        attachButton.setBorderPainted(false);
        attachButton.setContentAreaFilled(false);
        attachButton.setFocusPainted(false);
        attachButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        attachButton.setToolTipText("Attach File");
        attachButton.addActionListener(e -> openFileChooser());
        
        stegoButton = new JButton("🔍");
        stegoButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        stegoButton.setBorderPainted(false);
        stegoButton.setContentAreaFilled(false);
        stegoButton.setFocusPainted(false);
        stegoButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        stegoButton.setToolTipText("Hide Message in Image");
        stegoButton.addActionListener(e -> showSteganographyDialog());
        
        // Add voice recording button
        voiceButton = new JButton("🎤");
        voiceButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        voiceButton.setBorderPainted(false);
        voiceButton.setContentAreaFilled(false);
        voiceButton.setFocusPainted(false);
        voiceButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        voiceButton.setToolTipText("Record Voice Message");
        voiceButton.addActionListener(e -> toggleVoiceRecording());
        
        leftButtonsPanel.add(emojiButton);
        leftButtonsPanel.add(attachButton);
        leftButtonsPanel.add(stegoButton);
        leftButtonsPanel.add(voiceButton);
        
        // Message field
        messageField = new JTextField();
        messageField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        messageField.setFont(DEFAULT_FONT);
        messageField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    sendMessage();
                }
            }
        });
        
        // Right buttons panel
        JPanel rightButtonsPanel = new JPanel();
        rightButtonsPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        rightButtonsPanel.setBackground(Color.WHITE);
        
        // Encryption toggle

     // Replace your existing encryption toggle button with this implementation
        encryptionToggle = new JCheckBox("🔒");
        encryptionToggle.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        encryptionToggle.setBorderPainted(false);
        encryptionToggle.setContentAreaFilled(false);
        encryptionToggle.setFocusPainted(false);
        encryptionToggle.setCursor(new Cursor(Cursor.HAND_CURSOR));
        encryptionToggle.setToolTipText("Encryption Options");

        // Create a popup menu for the encryption toggle
        JPopupMenu encryptionMenu = new JPopupMenu();
        JMenuItem encryptMenuItem = new JMenuItem("Hide Message in Image");
        JMenuItem decryptMenuItem = new JMenuItem("View Hidden Messages");

        encryptMenuItem.addActionListener(e -> {
            // Show the encrypted image dialog for hiding messages
            JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
            EncryptedImageDialog dialog = new EncryptedImageDialog(parentFrame, this);
            dialog.setVisible(true);
        });

        decryptMenuItem.addActionListener(e -> {
            // Show the steganography viewer dialog for viewing hidden messages
            JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
            SteganographyViewerDialog dialog = new SteganographyViewerDialog(parentFrame);
            dialog.setVisible(true);
        });

        encryptionMenu.add(encryptMenuItem);
        encryptionMenu.add(decryptMenuItem);

        // Show popup menu when clicked
        encryptionToggle.addActionListener(e -> {
            // Prevent the checkbox from staying checked
            encryptionToggle.setSelected(false);
            
            // Show popup menu
            encryptionMenu.show(encryptionToggle, 0, encryptionToggle.getHeight());
        });
        
        JButton sendButton = new JButton("Send");
        sendButton.setBackground(ACCENT_COLOR);
        sendButton.setForeground(Color.WHITE);
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sendButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        sendButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        sendButton.addActionListener(e -> sendMessage());
        
        rightButtonsPanel.add(encryptionToggle);
        rightButtonsPanel.add(sendButton);
        
        messageInputPanel.add(leftButtonsPanel, BorderLayout.WEST);
        messageInputPanel.add(messageField, BorderLayout.CENTER);
        messageInputPanel.add(rightButtonsPanel, BorderLayout.EAST);
        
        // Attachment status
        attachmentStatusLabel = new JLabel("No file selected");
        attachmentStatusLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        attachmentStatusLabel.setForeground(Color.GRAY);
        attachmentStatusLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
        attachmentStatusLabel.setVisible(false);
        
        // Add components to input panel
        inputPanel.add(emojiPanel, BorderLayout.NORTH);
        inputPanel.add(messageInputPanel, BorderLayout.CENTER);
        inputPanel.add(attachmentStatusLabel, BorderLayout.SOUTH);
        
        // Add components to right panel
        rightPanel.add(userInfoPanel, BorderLayout.NORTH);
        rightPanel.add(chatTabs, BorderLayout.CENTER);
        rightPanel.add(inputPanel, BorderLayout.SOUTH);
        
        // Add right panel to main panel
        add(rightPanel, BorderLayout.CENTER);
    }
    
    private void showSteganographyDialog() {
        if (selectedFile == null || !isImageFile(selectedFile.getName())) {
            JOptionPane.showMessageDialog(this, 
                "Please select an image file first to hide data in", 
                "Steganography", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JDialog stegoDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Hide Message in Image", true);
        stegoDialog.setLayout(new BorderLayout());
        stegoDialog.setSize(400, 300);
        stegoDialog.setLocationRelativeTo(this);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Selected image info
        JLabel imageLabel = new JLabel("Selected image: " + selectedFile.getName());
        imageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Secret message input
        JPanel messagePanel = new JPanel(new BorderLayout(10, 10));
        messagePanel.setBorder(BorderFactory.createTitledBorder("Secret Message"));
        messagePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextArea secretMessageArea = new JTextArea(5, 30);
        secretMessageArea.setLineWrap(true);
        secretMessageArea.setWrapStyleWord(true);
        JScrollPane messageScrollPane = new JScrollPane(secretMessageArea);
        messagePanel.add(messageScrollPane, BorderLayout.CENTER);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelButton = new JButton("Cancel");
        JButton hideButton = new JButton("Hide Message");
        
        cancelButton.addActionListener(e -> stegoDialog.dispose());
        hideButton.addActionListener(e -> {
            String secretMessage = secretMessageArea.getText().trim();
            if (secretMessage.isEmpty()) {
                JOptionPane.showMessageDialog(stegoDialog, 
                    "Please enter a secret message to hide", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                // Create steganography image
                File stegoFile = hideMessageInImage(selectedFile, secretMessage);
                
                // Send the steganography image
                sendStegoImage(stegoFile, secretMessage);
                
                stegoDialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(stegoDialog, 
                    "Error creating steganography image: " + ex.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
        
        buttonsPanel.add(cancelButton);
        buttonsPanel.add(hideButton);
        
        mainPanel.add(imageLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(messagePanel);
        
        stegoDialog.add(mainPanel, BorderLayout.CENTER);
        stegoDialog.add(buttonsPanel, BorderLayout.SOUTH);
        stegoDialog.setVisible(true);
    }
    
    public File hideMessageInImage(File imageFile, String message) throws IOException {
        // Load the original image
        BufferedImage originalImage = ImageIO.read(imageFile);
        
        // Create a copy of the image to hide data in
        BufferedImage stegoImage = new BufferedImage(
            originalImage.getWidth(), 
            originalImage.getHeight(), 
            BufferedImage.TYPE_INT_ARGB
        );
        
        // Copy the original image
        Graphics2D g = stegoImage.createGraphics();
        g.drawImage(originalImage, 0, 0, null);
        g.dispose();
        
        // Convert message to binary
        String binaryMessage = stringToBinary(message);
        
        // Check if message can fit in the image
        int maxBits = originalImage.getWidth() * originalImage.getHeight();
        if (binaryMessage.length() > maxBits) {
            throw new IOException("Message is too large for this image");
        }
        
        // Add message length at the beginning (32 bits for length)
        String binaryLength = Integer.toBinaryString(binaryMessage.length());
        while (binaryLength.length() < 32) {
            binaryLength = "0" + binaryLength;
        }
        
        String binaryData = binaryLength + binaryMessage;
        
        // Hide the binary data in the image
        int bitIndex = 0;
        
        for (int y = 0; y < stegoImage.getHeight() && bitIndex < binaryData.length(); y++) {
            for (int x = 0; x < stegoImage.getWidth() && bitIndex < binaryData.length(); x++) {
                int pixel = stegoImage.getRGB(x, y);
                
                // Modify the least significant bit of the blue channel
                int blue = pixel & 0xFF;
                
                // Clear the least significant bit
                blue = blue & 0xFE;
                
                // Set the least significant bit according to our data
                if (binaryData.charAt(bitIndex) == '1') {
                    blue = blue | 0x01;
                }
                
                // Update the pixel
                pixel = (pixel & 0xFFFFFF00) | blue;
                stegoImage.setRGB(x, y, pixel);
                
                bitIndex++;
            }
        }
        
        // Save the steganography image to a temporary file
        File stegoFile = new File(TEMP_DIRECTORY + "stego_" + imageFile.getName());
        ImageIO.write(stegoImage, "png", stegoFile);
        
        return stegoFile;
    }
    
    private String extractMessageFromImage(File imageFile) throws IOException {
        // Load the steganography image
        BufferedImage stegoImage = ImageIO.read(imageFile);
        
        // Extract the message length first (32 bits)
        StringBuilder binaryLengthBuilder = new StringBuilder();
        
        int bitIndex = 0;
        int messageLength = 0;
        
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
        messageLength = Integer.parseInt(binaryLengthBuilder.toString(), 2);
        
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
    
    private String stringToBinary(String message) {
        StringBuilder binary = new StringBuilder();
        for (char c : message.toCharArray()) {
            String charBinary = Integer.toBinaryString(c);
            // Ensure each character is represented by 8 bits
            while (charBinary.length() < 8) {
                charBinary = "0" + charBinary;
            }
            binary.append(charBinary);
        }
        return binary.toString();
    }
    
    private String binaryToString(String binary) {
        StringBuilder message = new StringBuilder();
        for (int i = 0; i < binary.length(); i += 8) {
            String charBinary = binary.substring(i, Math.min(i + 8, binary.length()));
            int charCode = Integer.parseInt(charBinary, 2);
            message.append((char) charCode);
        }
        return message.toString();
    }
    
    private void extractHiddenData(String selectedText) {
        // Extract file name from selected text
        String fileName = null;
        
        if (selectedText.contains("[Image received:")) {
            int start = selectedText.indexOf("[Image received:") + 17;
            int end = selectedText.indexOf("]", start);
            if (end > start) {
                fileName = selectedText.substring(start, end).trim();
            }
        }
        
        if (fileName != null && receivedFiles.containsKey(fileName)) {
            File imageFile = receivedFiles.get(fileName);
            if (imageFile.exists()) {
                try {
                    String hiddenMessage = extractMessageFromImage(imageFile);
                    JOptionPane.showMessageDialog(this, 
                        "Hidden message found: " + hiddenMessage, 
                        "Hidden Data Extracted", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, 
                        "No hidden data found or error extracting: " + e.getMessage(), 
                        "Extraction Error", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Image file no longer exists in temporary storage", 
                    "File Not Found", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Could not identify image to extract data from", 
                "File Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public void sendStegoImage(File stegoFile, String secretMessage) {
        try {
            // Send the steganography image
            String fileName = stegoFile.getName();
            long fileSize = stegoFile.length();
            
            // Send stego image header
            dout.writeUTF(STEGO_IMAGE_HEADER + fileName + ":" + fileSize);
            dout.flush();
            
            // Add a small delay to ensure the header is processed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                // Ignore
            }
            
            // Send file data
            FileInputStream fis = new FileInputStream(stegoFile);
            byte[] buffer = new byte[BUFFER_SIZE];
            int bytesRead;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                dout.write(buffer, 0, bytesRead);
                dout.flush();
            }
            
            fis.close();
            
            // Log in chat
            appendToChat("You", "[Steganography Image: " + fileName + "]", MessageType.SENT_IMAGE);
            appendToChat("System", "Hidden message: " + secretMessage, MessageType.SYSTEM);
            
        } catch (IOException e) {
            appendToChat("System", "Failed to send steganography image: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }
    
    private void saveSelectedFile(String selectedText) {
        // Extract file name from selected text
        String fileName = null;
        
        if (selectedText.contains("[Image:")) {
            int start = selectedText.indexOf("[Image:") + 8;
            int end = selectedText.indexOf("]", start);
            if (end > start) {
                fileName = selectedText.substring(start, end).trim();
            }
        } else if (selectedText.contains("[File:")) {
            int start = selectedText.indexOf("[File:") + 7;
            int end = selectedText.indexOf("]", start);
            if (end > start) {
                fileName = selectedText.substring(start, end).trim();
            }
        } else if (selectedText.contains("[Image received:")) {
            int start = selectedText.indexOf("[Image received:") + 17;
            int end = selectedText.indexOf("]", start);
            if (end > start) {
                fileName = selectedText.substring(start, end).trim();
            }
        } else if (selectedText.contains("[File received:")) {
            int start = selectedText.indexOf("[File received:") + 16;
            int end = selectedText.indexOf("]", start);
            if (end > start) {
                fileName = selectedText.substring(start, end).trim();
            }
        } else if (selectedText.contains("[Steganography Image:")) {
            int start = selectedText.indexOf("[Steganography Image:") + 22;
            int end = selectedText.indexOf("]", start);
            if (end > start) {
                fileName = selectedText.substring(start, end).trim();
            }
        }
        
        if (fileName != null && receivedFiles.containsKey(fileName)) {
            File sourceFile = receivedFiles.get(fileName);
            if (sourceFile.exists()) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Save File As");
                fileChooser.setSelectedFile(new File(fileName));
                
                int result = fileChooser.showSaveDialog(this);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File destFile = fileChooser.getSelectedFile();
                    try {
                        Files.copy(sourceFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                        JOptionPane.showMessageDialog(this, 
                            "File saved successfully to: " + destFile.getAbsolutePath(), 
                            "File Saved", JOptionPane.INFORMATION_MESSAGE);
                    } catch (IOException e) {
                        JOptionPane.showMessageDialog(this, 
                            "Error saving file: " + e.getMessage(), 
                            "Save Error", JOptionPane.ERROR_MESSAGE);
                        e.printStackTrace();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "File no longer exists in temporary storage", 
                    "File Not Found", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Could not identify file to save. Please select the entire file message.", 
                "File Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void updateChatHeader() {
        if (userInfoPanel != null) {
            userInfoPanel.removeAll();
            
            if (isGroupChat && currentGroup != null) {
                // Group chat header
                String firstLetter = currentGroup.getName().substring(0, 1);
                Color avatarColor = getColorForName(currentGroup.getName());
                JLabel groupAvatar = createAvatarLabel(firstLetter, avatarColor);
                
                JPanel groupInfo = new JPanel();
                groupInfo.setLayout(new GridLayout(2, 1));
                groupInfo.setBackground(Color.WHITE);
                
                JLabel nameLabel = new JLabel(currentGroup.getName());
                nameLabel.setFont(HEADER_FONT);
                
                JLabel membersLabel = new JLabel(currentGroup.getMembers().size() + " members");
                membersLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                membersLabel.setForeground(Color.GRAY);
                
                groupInfo.add(nameLabel);
                groupInfo.add(membersLabel);
                
                JPanel actionButtons = new JPanel();
                actionButtons.setLayout(new FlowLayout(FlowLayout.RIGHT));
                actionButtons.setBackground(Color.WHITE);
                
                JButton infoButton = new JButton("ℹ️");
                infoButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                infoButton.setBorderPainted(false);
                infoButton.setContentAreaFilled(false);
                infoButton.setFocusPainted(false);
                infoButton.addActionListener(e -> showGroupInfoDialog(currentGroup));
                
                JButton moreButton = new JButton("⋮");
                moreButton.setFont(new Font("Segoe UI Emoji", Font.BOLD, 20));
                moreButton.setBorderPainted(false);
                moreButton.setContentAreaFilled(false);
                moreButton.setFocusPainted(false);
                
                actionButtons.add(infoButton);
                actionButtons.add(moreButton);
                
                userInfoPanel.add(groupAvatar, BorderLayout.WEST);
                userInfoPanel.add(groupInfo, BorderLayout.CENTER);
                userInfoPanel.add(actionButtons, BorderLayout.EAST);
            } else if (currentContact != null) {
                // Individual chat header
                String firstLetter = currentContact.getName().substring(0, 1);
                Color avatarColor = getColorForName(currentContact.getName());
                JLabel contactAvatar = createAvatarLabel(firstLetter, avatarColor);
                
                JPanel contactInfo = new JPanel();
                contactInfo.setLayout(new GridLayout(2, 1));
                contactInfo.setBackground(Color.WHITE);
                
                JLabel nameLabel = new JLabel(currentContact.getName());
                nameLabel.setFont(HEADER_FONT);
                
                JLabel statusLabel = new JLabel(currentContact.getStatus());
                statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                statusLabel.setForeground(Color.GRAY);
                
                contactInfo.add(nameLabel);
                contactInfo.add(statusLabel);
                
                JPanel actionButtons = new JPanel();
                actionButtons.setLayout(new FlowLayout(FlowLayout.RIGHT));
                actionButtons.setBackground(Color.WHITE);
                
                // Add voice call button to the action buttons panel
                JButton callButton = new JButton("📞");
                callButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                callButton.setBorderPainted(false);
                callButton.setContentAreaFilled(false);
                callButton.setFocusPainted(false);
                callButton.setToolTipText("Start Voice Call");
                callButton.addActionListener(e -> requestVoiceCall());
                
                JButton videoButton = new JButton("📹");
                videoButton.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
                videoButton.setBorderPainted(false);
                videoButton.setContentAreaFilled(false);
                videoButton.setFocusPainted(false);
                
                JButton moreButton = new JButton("⋮");
                moreButton.setFont(new Font("Segoe UI Emoji", Font.BOLD, 20));
                moreButton.setBorderPainted(false);
                moreButton.setContentAreaFilled(false);
                moreButton.setFocusPainted(false);
                
                actionButtons.add(callButton);
                actionButtons.add(videoButton);
                actionButtons.add(moreButton);
                
                userInfoPanel.add(contactAvatar, BorderLayout.WEST);
                userInfoPanel.add(contactInfo, BorderLayout.CENTER);
                userInfoPanel.add(actionButtons, BorderLayout.EAST);
            }
            
            userInfoPanel.revalidate();
            userInfoPanel.repaint();
        }
    }
    
    private void showGroupInfoDialog(Group group) {
        JDialog groupInfoDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), group.getName() + " Info", true);
        groupInfoDialog.setLayout(new BorderLayout());
        groupInfoDialog.setSize(350, 400);
        groupInfoDialog.setLocationRelativeTo(this);
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Group avatar
        String firstLetter = group.getName().substring(0, 1);
        Color avatarColor = getColorForName(group.getName());
        JLabel groupAvatar = createAvatarLabel(firstLetter, avatarColor);
        groupAvatar.setPreferredSize(new Dimension(80, 80));
        groupAvatar.setFont(new Font("Segoe UI", Font.BOLD, 36));
        
        JPanel avatarPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        avatarPanel.add(groupAvatar);
        avatarPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Group name
        JLabel nameLabel = new JLabel(group.getName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Created date
        JLabel createdLabel = new JLabel("Created on: " + new SimpleDateFormat("MMM dd, yyyy").format(new Date()));
        createdLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        createdLabel.setForeground(Color.GRAY);
        createdLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Members list
        JPanel membersPanel = new JPanel();
        membersPanel.setLayout(new BoxLayout(membersPanel, BoxLayout.Y_AXIS));
        membersPanel.setBorder(BorderFactory.createTitledBorder("Members (" + group.getMembers().size() + ")"));
        membersPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        for (String member : group.getMembers()) {
            JPanel memberItem = new JPanel(new BorderLayout());
            memberItem.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            
            String memberFirstLetter = member.substring(0, 1);
            Color memberColor = getColorForName(member);
            JLabel memberAvatar = createAvatarLabel(memberFirstLetter, memberColor);
            memberAvatar.setPreferredSize(new Dimension(30, 30));
            
            JLabel memberName = new JLabel(member);
            memberName.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            
            memberItem.add(memberAvatar, BorderLayout.WEST);
            memberItem.add(memberName, BorderLayout.CENTER);
            
            membersPanel.add(memberItem);
        }
        
        JScrollPane membersScrollPane = new JScrollPane(membersPanel);
        membersScrollPane.setBorder(null);
        membersScrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Add components
        mainPanel.add(avatarPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        mainPanel.add(nameLabel);
        mainPanel.add(createdLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(membersScrollPane);
        
        // Buttons
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> groupInfoDialog.dispose());
        buttonsPanel.add(closeButton);
        
        groupInfoDialog.add(mainPanel, BorderLayout.CENTER);
        groupInfoDialog.add(buttonsPanel, BorderLayout.SOUTH);
        groupInfoDialog.setVisible(true);
    }
    
    private void clearChatArea() {
        chatPane.setText("");
    }
    
 // Add this method to initialize the voice call manager and RSA keys
    private void initializeAdvancedFeatures() {
        try {
            // Initialize RSA key pair for the client
            clientKeyPair = CryptoUtils.generateRSAKeyPair();
            System.out.println("Client RSA key pair generated");
            
            // Initialize voice call manager
            voiceCallManager = new VoiceCallManager();
            voiceCallManager.setCallStatusListener(new VoiceCallManager.CallStatusListener() {
                @Override
                public void onCallStarted(boolean isIncoming) {
                    SwingUtilities.invokeLater(() -> {
                        appendToChat("System", "Voice call " + (isIncoming ? "received" : "started"), MessageType.SYSTEM);
                    });
                }
                
                @Override
                public void onCallEnded() {
                    SwingUtilities.invokeLater(() -> {
                        appendToChat("System", "Voice call ended", MessageType.SYSTEM);
                    });
                }
            });
            
        } catch (Exception e) {
            appendToChat("System", "Error initializing advanced features: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }
    
 // Add this method to send the client's RSA public key to the server
    private void sendRSAPublicKey() {
        try {
            if (clientKeyPair != null) {
                String publicKeyBase64 = CryptoUtils.getPublicKeyBase64(clientKeyPair);
                dout.writeUTF("RSA_PUBLIC_KEY:" + publicKeyBase64);
                dout.flush();
            }
        } catch (IOException e) {
            appendToChat("System", "Error sending RSA public key: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }

    // Add this method to handle incoming voice call requests
    private void handleIncomingCallRequest(String callerAddress) {
        SwingUtilities.invokeLater(() -> {
            int option = JOptionPane.showConfirmDialog(
                this,
                "Incoming voice call from " + callerAddress + "\nAccept?",
                "Incoming Call",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            
            try {
                if (option == JOptionPane.YES_OPTION) {
                    // Accept the call
                    dout.writeUTF("VOICE_CALL_ACCEPT:" + callerAddress);
                    dout.flush();
                    
                    // Wait for the caller to connect
                    appendToChat("System", "Waiting for caller to connect...", MessageType.SYSTEM);
                } else {
                    // Reject the call
                    dout.writeUTF("VOICE_CALL_REJECT:" + callerAddress);
                    dout.flush();
                }
            } catch (IOException e) {
                appendToChat("System", "Error responding to call request: " + e.getMessage(), MessageType.SYSTEM);
                e.printStackTrace();
            }
        });
    }

    // Add this method to start a voice call
    private void startVoiceCall(String targetAddress) {
        try {
            // Get the server's IP address from the socket
            String serverIP = socket.getInetAddress().getHostAddress();
            
            // Use port + 1 for voice calls
            int callPort = 1202; // Assuming server port is 1201
            
            appendToChat("System", "Starting voice call to " + serverIP + ":" + callPort, MessageType.SYSTEM);
            
            // Start the call
            voiceCallManager.startCall(serverIP, callPort);
        } catch (Exception e) {
            appendToChat("System", "Error starting voice call: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }
    
    private void registerWithServer() {
        try {
            // Send registration message with username
            String username = "Your Name"; // Get this from user settings or prompt
            dout.writeUTF("REGISTER:" + username);
            dout.flush();
            appendToChat("System", "Registering with server as: " + username, MessageType.SYSTEM);
        } catch (IOException e) {
            appendToChat("System", "Error registering with server: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }

    // Add this method to toggle voice recording
    private void toggleVoiceRecording() {
        if (!isRecordingVoice) {
            // Start recording
            try {
                // Create temp file for recording
                tempVoiceFile = File.createTempFile("voice_msg_", ".wav", new File(TEMP_DIRECTORY));
                
                // Start recording
                voiceRecorder.startRecording(tempVoiceFile);
                isRecordingVoice = true;
                
                // Update UI
                voiceButton.setText("⏹️");
                voiceButton.setToolTipText("Stop Recording");
                appendToChat("System", "Voice recording started...", MessageType.SYSTEM);
            } catch (Exception e) {
                appendToChat("System", "Error starting voice recording: " + e.getMessage(), MessageType.SYSTEM);
                e.printStackTrace();
            }
        } else {
            // Stop recording
            try {
                voiceRecorder.stopRecording();
                isRecordingVoice = false;
                
                // Update UI
                voiceButton.setText("🎤");
                voiceButton.setToolTipText("Record Voice Message");
                
                // Ask if user wants to send the recording
                int option = JOptionPane.showConfirmDialog(
                    this,
                    "Send voice message?",
                    "Voice Message",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                
                if (option == JOptionPane.YES_OPTION && tempVoiceFile != null) {
                    // Send the voice message
                    sendVoiceMessage(tempVoiceFile);
                } else {
                    // Discard the recording
                    if (tempVoiceFile != null) {
                        tempVoiceFile.delete();
                    }
                    appendToChat("System", "Voice recording discarded", MessageType.SYSTEM);
                }
                
                tempVoiceFile = null;
            } catch (Exception e) {
                appendToChat("System", "Error stopping voice recording: " + e.getMessage(), MessageType.SYSTEM);
                e.printStackTrace();
            }
        }
    }

    // Add this method to send a voice message
    private void sendVoiceMessage(File voiceFile) {
        try {
            String fileName = voiceFile.getName();
            long fileSize = voiceFile.length();
            
            // Send voice message header
            dout.writeUTF(VOICE_MSG_HEADER + fileName + ":" + fileSize);
            dout.flush();
            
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
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                dout.write(buffer, 0, bytesRead);
                dout.flush();
            }
            
            fis.close();
            
            // Log in chat
            appendToChat("You", "[Voice Message: " + fileName + "]", MessageType.SENT_FILE);
            
        } catch (IOException e) {
            appendToChat("System", "Failed to send voice message: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }

    // Add this method to receive a voice message
    private void receiveVoiceMessage(String voiceInfo) {
        try {
            // Parse voice info
            String[] parts = voiceInfo.split(":", 2);
            String fileName = parts[0];
            long fileSize = Long.parseLong(parts[1]);
            
            // Create file in temp directory
            File outputFile = new File(TEMP_DIRECTORY + fileName);
            FileOutputStream fos = new FileOutputStream(outputFile);
            
            // Show progress dialog
            JDialog progressDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Receiving Voice Message", true);
            progressDialog.setLayout(new BorderLayout());
            progressDialog.setSize(300, 100);
            progressDialog.setLocationRelativeTo(this);
            
            JProgressBar progressBar = new JProgressBar(0, 100);
            progressBar.setStringPainted(true);
            progressBar.setString("Receiving: 0%");
            
            JLabel fileLabel = new JLabel("Receiving: " + fileName);
            fileLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            progressDialog.add(fileLabel, BorderLayout.NORTH);
            progressDialog.add(progressBar, BorderLayout.CENTER);
            
            // Show dialog in a separate thread to not block receiving
            new Thread(() -> {
                progressDialog.setVisible(true);
            }).start();
            
            // Receive file data
            byte[] buffer = new byte[BUFFER_SIZE];
            int bytesRead;
            long totalBytesRead = 0;
            
            while (totalBytesRead < fileSize) {
                bytesRead = din.read(buffer, 0, (int) Math.min(buffer.length, fileSize - totalBytesRead));
                if (bytesRead == -1) break;
                
                fos.write(buffer, 0, bytesRead);
                totalBytesRead += bytesRead;
                
                // Update progress
                final int progress = (int) ((totalBytesRead * 100) / fileSize);
                SwingUtilities.invokeLater(() -> {
                    progressBar.setValue(progress);
                    progressBar.setString("Receiving: " + progress + "%");
                });
            }
            
            fos.close();
            
            // Close progress dialog
            SwingUtilities.invokeLater(() -> {
                progressDialog.dispose();
            });
            
            // Store the file for later access
            receivedFiles.put(fileName, outputFile);
            
            // Log in chat
            appendToChat(currentContact.getName(), "[Voice Message received: " + fileName + "]", MessageType.RECEIVED_FILE);
            
            // Show notification with play option
            int option = JOptionPane.showConfirmDialog(this, 
                "Voice message received. Would you like to play it now?", 
                "Voice Message Received", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);
            
            if (option == JOptionPane.YES_OPTION) {
                playVoiceMessage(outputFile);
            }
            
        } catch (IOException e) {
            appendToChat("System", "Error receiving voice message: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }

    // Add this method to play a voice message
    private void playVoiceMessage(File voiceFile) {
        try {
            // Play the voice file
            VoiceRecorder.playAudioFile(voiceFile, () -> {
                SwingUtilities.invokeLater(() -> {
                    appendToChat("System", "Finished playing voice message", MessageType.SYSTEM);
                });
            });
            appendToChat("System", "Playing voice message...", MessageType.SYSTEM);
        } catch (Exception e) {
            appendToChat("System", "Error playing voice message: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }
    
    private void connectToServer() {
            try {
                socket = new Socket("172.20.10.5", 1201);
                dout = new DataOutputStream(socket.getOutputStream());
                din = new DataInputStream(socket.getInputStream());
                dout.writeUTF("Travel Guide");
                
                // Initialize advanced features
                initializeAdvancedFeatures();
                
                // Update connection status
                isConnected = true;
                onlineStatusLabel.setText("Online");
                onlineStatusLabel.setForeground(new Color(76, 175, 80));
                
                // Add welcome message
                appendToChat("System", "Connected to chat server", MessageType.SYSTEM);
                
                // Exchange RSA public keys
                sendRSAPublicKey();
                
                // Thread to receive messages from server
                Thread receiveThread = new Thread(() -> {
                    try {
                        while (isConnected) {
                            String msgin = din.readUTF();
                            
                            // Check message type
                            if (msgin.startsWith("RSA_PUBLIC_KEY:")) {
                                // Store server's public key
                                serverPublicKey = msgin.substring("RSA_PUBLIC_KEY:".length());
                                isKeyExchangeComplete = true;
                                appendToChat("System", "Secure connection established", MessageType.SYSTEM);
                            }
                            else if (msgin.startsWith("HYBRID_ENCRYPTED:")) {
                                // Decrypt hybrid encrypted message
                                String encryptedData = msgin.substring("HYBRID_ENCRYPTED:".length());
                                CryptoUtils.HybridEncryptedData hybridData = CryptoUtils.HybridEncryptedData.fromString(encryptedData);
                                
                                try {
                                    String decryptedMessage = CryptoUtils.hybridDecrypt(
                                        hybridData, CryptoUtils.getPrivateKeyBase64(clientKeyPair));
                                    
                                    appendToChat(currentContact.getName(), "🔒 " + decryptedMessage, MessageType.RECEIVED_ENCRYPTED);
                                } catch (Exception e) {
                                    appendToChat("System", "Error decrypting message: " + e.getMessage(), MessageType.SYSTEM);
                                }
                            }
                            else if (msgin.startsWith("VOICE_CALL_REQUEST:")) {
                                // Handle incoming voice call request
                                String callerAddress = msgin.substring("VOICE_CALL_REQUEST:".length());
                                handleIncomingCallRequest(callerAddress);
                            }
                            else if (msgin.startsWith("VOICE_CALL_ACCEPTED:")) {
                                // Handle voice call acceptance
                                String calleeAddress = msgin.substring("VOICE_CALL_ACCEPTED:".length());
                                startVoiceCall(calleeAddress);
                            }
                            else if (msgin.startsWith("VOICE_CALL_REJECTED:")) {
                                // Handle voice call rejection
                                appendToChat("System", "Voice call was rejected", MessageType.SYSTEM);
                            }
                            else if (msgin.startsWith("VOICE_CALL_ERROR:")) {
                                // Handle voice call error
                                String errorMessage = msgin.substring("VOICE_CALL_ERROR:".length());
                                appendToChat("System", "Voice call error: " + errorMessage, MessageType.SYSTEM);
                            }
                            else if (msgin.startsWith(FILE_TRANSFER_HEADER)) {
                                receiveFile(msgin.substring(FILE_TRANSFER_HEADER.length()), false);
                            } 
                            else if (msgin.startsWith(IMAGE_TRANSFER_HEADER)) {
                                receiveFile(msgin.substring(IMAGE_TRANSFER_HEADER.length()), true);
                            }
                            else if (msgin.startsWith(ENCRYPTED_MSG_HEADER)) {
                                receiveEncryptedMessage(msgin.substring(ENCRYPTED_MSG_HEADER.length()));
                            }
                            else if (msgin.startsWith(STEGO_IMAGE_HEADER)) {
                                receiveStegoImage(msgin.substring(STEGO_IMAGE_HEADER.length()));
                            }
                            else if (msgin.startsWith(GROUP_MSG_HEADER)) {
                                receiveGroupMessage(msgin.substring(GROUP_MSG_HEADER.length()));
                            }
                            else if (msgin.startsWith(VOICE_MSG_HEADER)) {
                                receiveVoiceMessage(msgin.substring(VOICE_MSG_HEADER.length()));
                            }
                            else {
                                appendToChat(currentContact.getName(), msgin, MessageType.RECEIVED);
                            }
                        }
                    } catch (IOException e) {
                        if (isConnected) {
                        	registerWithServer();
                            isConnected = false;
                            onlineStatusLabel.setText("Offline");
                            onlineStatusLabel.setForeground(Color.GRAY);
                            appendToChat("System", "Connection to server lost", MessageType.SYSTEM);
                            e.printStackTrace();
                        }
                    }
                });
                receiveThread.setDaemon(true);
                receiveThread.start();
                
            } catch (IOException e) {
            isConnected = false;
            onlineStatusLabel.setText("Offline");
            onlineStatusLabel.setForeground(Color.GRAY);
            appendToChat("System", "Could not connect to server", MessageType.SYSTEM);
            e.printStackTrace();
            
            // Retry connection after a delay
            Timer reconnectTimer = new Timer(5000, event -> {
                appendToChat("System", "Attempting to reconnect...", MessageType.SYSTEM);
                connectToServer();
            });
            reconnectTimer.setRepeats(false);
            reconnectTimer.start();
        }
    }
       
    
    private void receiveEncryptedMessage(String encryptedMessage) {
        appendToChat(currentContact.getName(), "🔒 " + encryptedMessage, MessageType.RECEIVED_ENCRYPTED);
    }
    
    private void receiveStegoImage(String imageInfo) {
        try {
            // Parse image info
            String[] parts = imageInfo.split(":", 2);
            String fileName = parts[0];
            long fileSize = Long.parseLong(parts[1]);
            
            // Create file in temp directory
            File outputFile = new File(TEMP_DIRECTORY + fileName);
            FileOutputStream fos = new FileOutputStream(outputFile);
            
            // Show progress dialog
            JDialog progressDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Receiving Steganography Image", true);
            progressDialog.setLayout(new BorderLayout());
            progressDialog.setSize(300, 100);
            progressDialog.setLocationRelativeTo(this);
            
            JProgressBar progressBar = new JProgressBar(0, 100);
            progressBar.setStringPainted(true);
            progressBar.setString("Receiving: 0%");
            
            JLabel fileLabel = new JLabel("Receiving: " + fileName);
            fileLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            progressDialog.add(fileLabel, BorderLayout.NORTH);
            progressDialog.add(progressBar, BorderLayout.CENTER);
            
            // Show dialog in a separate thread to not block receiving
            new Thread(() -> {
                progressDialog.setVisible(true);
            }).start();
            
            // Receive file data
            byte[] buffer = new byte[BUFFER_SIZE];
            int bytesRead;
            long totalBytesRead = 0;
            
            while (totalBytesRead < fileSize) {
                bytesRead = din.read(buffer, 0, (int) Math.min(buffer.length, fileSize - totalBytesRead));
                if (bytesRead == -1) break;
                
                fos.write(buffer, 0, bytesRead);
                totalBytesRead += bytesRead;
                
                // Update progress
                final int progress = (int) ((totalBytesRead * 100) / fileSize);
                SwingUtilities.invokeLater(() -> {
                    progressBar.setValue(progress);
                    progressBar.setString("Receiving: " + progress + "%");
                });
            }
            
            fos.close();
            
            // Close progress dialog
            SwingUtilities.invokeLater(() -> {
                progressDialog.dispose();
            });
            
            // Store the file for later access
            receivedFiles.put(fileName, outputFile);
            
            // Display the image
            try {
                BufferedImage img = ImageIO.read(outputFile);
                if (img != null) {
                    appendImageToChat(currentContact.getName(), img, fileName, true);
                } else {
                    appendToChat(currentContact.getName(), "[Steganography Image received: " + fileName + "]", MessageType.RECEIVED_STEGO);
                }
            } catch (Exception e) {
                appendToChat(currentContact.getName(), "[Steganography Image received: " + fileName + "]", MessageType.RECEIVED_STEGO);
            }
            
            // Show notification about steganography
            appendToChat("System", "This image may contain hidden data. Right-click and select 'Extract Hidden Data' to view.", MessageType.SYSTEM);
            
        } catch (IOException e) {
            appendToChat("System", "Error receiving steganography image: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }
    
    private void receiveGroupMessage(String groupMessage) {
        // Format: GroupName:SenderName:Message
        String[] parts = groupMessage.split(":", 3);
        if (parts.length == 3) {
            String groupName = parts[0];
            String senderName = parts[1];
            String message = parts[2];
            
            // Find the group
            Group targetGroup = null;
            for (Group group : groups) {
                if (group.getName().equals(groupName)) {
                    targetGroup = group;
                    break;
                }
            }
            
            if (targetGroup != null) {
                // If we're currently in this group chat, show the message
                if (isGroupChat && currentGroup == targetGroup) {
                    appendToChat(senderName + " (Group)", message, MessageType.RECEIVED_GROUP);
                } else {
                    // Otherwise, show a notification
                    appendToChat("System", "New message in group " + groupName + " from " + senderName, MessageType.SYSTEM);
                }
            }
        }
    }
    
    private void openFileChooser() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select File");
        
        // Allow all files
        fileChooser.setAcceptAllFileFilterUsed(true);
        
        // Add filter for images
        FileNameExtensionFilter imageFilter = new FileNameExtensionFilter(
            "Image Files", "jpg", "jpeg", "png", "gif", "bmp");
        fileChooser.addChoosableFileFilter(imageFilter);
        
        // Add filter for documents
        FileNameExtensionFilter docFilter = new FileNameExtensionFilter(
            "Documents", "pdf", "doc", "docx", "txt", "rtf");
        fileChooser.addChoosableFileFilter(docFilter);
        
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile();
            attachmentStatusLabel.setText("Selected: " + selectedFile.getName());
            attachmentStatusLabel.setVisible(true);
            
            // Enable steganography button if it's an image
            stegoButton.setEnabled(isImageFile(selectedFile.getName()));
        }
    }
    
 // Modify your sendMessage method to support hybrid encryption
    private void sendMessage() {
        String message = messageField.getText().trim();
        
        if (!message.isEmpty() || selectedFile != null) {
            // Check if connected
            if (!isConnected) {
                appendToChat("System", "Cannot send message: Not connected to server", MessageType.SYSTEM);
                connectToServer(); // Try to reconnect
                return;
            }
            
            // Send text message
            if (!message.isEmpty()) {
                try {
                    // Check if encryption is enabled
                    if (encryptionToggle.isSelected()) {
                        if (isKeyExchangeComplete && serverPublicKey != null) {
                            // Use hybrid encryption (RSA + AES)
                            CryptoUtils.HybridEncryptedData encryptedData = 
                                CryptoUtils.hybridEncrypt(message, serverPublicKey);
                            
                            dout.writeUTF("HYBRID_ENCRYPTED:" + encryptedData.toString());
                            dout.flush();
                            appendToChat("You", "🔒 " + message + " (Encrypted)", MessageType.SENT_ENCRYPTED);
                        } else {
                            // Fallback to AES encryption
                            String encryptedMessage = encryptMessage(message, encryptionKey);
                            dout.writeUTF(ENCRYPTED_MSG_HEADER + encryptedMessage);
                            dout.flush();
                            appendToChat("You", "🔒 " + message + " (Encrypted)", MessageType.SENT_ENCRYPTED);
                        }
                    } 
                    // Check if it's a group message
                    else if (isGroupChat && currentGroup != null) {
                        String groupMessage = GROUP_MSG_HEADER + currentGroup.getName() + ":You:" + message;
                        dout.writeUTF(groupMessage);
                        dout.flush();
                        appendToChat("You (Group)", message, MessageType.SENT_GROUP);
                    }
                    // Regular message
                    else {
                        dout.writeUTF(message);
                        dout.flush();
                        appendToChat("You", message, MessageType.SENT);
                    }
                } catch (Exception e) {
                    appendToChat("System", "Failed to send message: " + e.getMessage(), MessageType.SYSTEM);
                    isConnected = false;
                    onlineStatusLabel.setText("Offline");
                    onlineStatusLabel.setForeground(Color.GRAY);
                    e.printStackTrace();
                    
                    // Try to reconnect
                    connectToServer();
                }
            }
            
            // Handle file attachment
            if (selectedFile != null) {
                try {
                    sendFile(selectedFile);
                } catch (IOException e) {
                    appendToChat("System", "Failed to send file: " + e.getMessage(), MessageType.SYSTEM);
                    e.printStackTrace();
                }
                
                selectedFile = null;
                attachmentStatusLabel.setText("No file selected");
                attachmentStatusLabel.setVisible(false);
                stegoButton.setEnabled(false);
            }
            
            messageField.setText("");
        }
    }
    
 // Add this method to request a voice call
    private void requestVoiceCall() {
        if (!isConnected) {
            appendToChat("System", "Cannot start call: Not connected to server", MessageType.SYSTEM);
            return;
        }
        
        if (currentContact == null) {
            appendToChat("System", "Please select a contact to call", MessageType.SYSTEM);
            return;
        }
        
        try {
            // Get the server's IP address
            String serverIP = socket.getInetAddress().getHostAddress();
            appendToChat("System", "Server IP for call: " + serverIP, MessageType.SYSTEM);
            
            // Send call request to server with your IP address
            String myIP = InetAddress.getLocalHost().getHostAddress();
            dout.writeUTF("VOICE_CALL_REQUEST:" + currentContact.getName());
            dout.flush();
            
            appendToChat("System", "Calling " + currentContact.getName() + "...", MessageType.SYSTEM);
        } catch (IOException e) {
            appendToChat("System", "Error requesting voice call: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }

    
    public String encryptMessage(String message, String key) throws Exception {
        // Validate inputs
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message to encrypt cannot be null or empty");
        }
        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("Key cannot be null or empty");
        }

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

        // Encode to Base64 without line breaks
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }
    
    public String decryptMessage(String encryptedMessage, String key) throws Exception {
        try {
            // Trim any whitespace that might be causing issues
            encryptedMessage = encryptedMessage.trim();
            
            // Check if the message starts with "(Encrypted)" and remove it
            if (encryptedMessage.contains("(Encrypted)")) {
                encryptedMessage = encryptedMessage.replace("(Encrypted)", "").trim();
            }
            
            // Generate the same 128-bit key using SHA-256
            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            byte[] keyBytes = sha.digest(key.getBytes(StandardCharsets.UTF_8));
            keyBytes = Arrays.copyOf(keyBytes, 16); // Use first 16 bytes (128 bits) for AES
            SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");

            // Decode Base64 with error handling
            byte[] decodedBytes;
            try {
                decodedBytes = Base64.getDecoder().decode(encryptedMessage);
            } catch (IllegalArgumentException e) {
                throw new Exception("Invalid Base64 string: " + e.getMessage() + 
                                   "\nEncrypted text: " + encryptedMessage);
            }

            // Check if decoded bytes are long enough for AES decryption
            if (decodedBytes.length < 16) {
                throw new Exception("Decoded message too short for AES decryption (minimum 16 bytes required)");
            }

            // Initialize AES cipher in ECB mode with PKCS5 padding
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);

            // Decrypt the message
            byte[] decryptedBytes;
            try {
                decryptedBytes = cipher.doFinal(decodedBytes);
            } catch (Exception e) {
                throw new Exception("AES decryption failed: " + e.getMessage());
            }

            return new String(decryptedBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            // Add more detailed error information
            throw new Exception("Decryption error: " + e.getMessage(), e);
        }
    }

    private void sendFile(File file) throws IOException {
        String fileName = file.getName();
        long fileSize = file.length();
        
        // Check if it's an image
        boolean isImage = isImageFile(fileName);
        
        // Send file header
        String header = isImage ? IMAGE_TRANSFER_HEADER : FILE_TRANSFER_HEADER;
        dout.writeUTF(header + fileName + ":" + fileSize);
        dout.flush(); // Ensure header is sent immediately
        
        // Show progress dialog
        JDialog progressDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Sending File", true);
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
        
        // Send file data
        FileInputStream fis = new FileInputStream(file);
        byte[] buffer = new byte[BUFFER_SIZE];
        int bytesRead;
        long totalBytesSent = 0;
        
        // Add a small delay to ensure the header is processed
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            // Ignore
        }
        
        while ((bytesRead = fis.read(buffer)) != -1) {
            dout.write(buffer, 0, bytesRead);
            dout.flush(); // Flush after each chunk to ensure data is sent
            
            totalBytesSent += bytesRead;
            final int progress = (int) ((totalBytesSent * 100) / fileSize);
            
            SwingUtilities.invokeLater(() -> {
                progressBar.setValue(progress);
                progressBar.setString("Sending: " + progress + "%");
            });
        }
        
        fis.close();
        
        // Close progress dialog
        SwingUtilities.invokeLater(() -> {
            progressDialog.dispose();
        });
        
        // Log in chat
        String messageType = isImage ? "[Image: " : "[File: ";
        appendToChat("You", messageType + fileName + "]", 
                    isImage ? MessageType.SENT_IMAGE : MessageType.SENT_FILE);
    }
    
    private void receiveFile(String fileInfo, boolean isImage) {
        try {
            // Parse file info
            String[] parts = fileInfo.split(":", 2);
            String fileName = parts[0];
            long fileSize = Long.parseLong(parts[1]);
            
            // Create file in temp directory
            File outputFile = new File(TEMP_DIRECTORY + fileName);
            FileOutputStream fos = new FileOutputStream(outputFile);
            
            // Show progress dialog
            JDialog progressDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Receiving File", true);
            progressDialog.setLayout(new BorderLayout());
            progressDialog.setSize(300, 100);
            progressDialog.setLocationRelativeTo(this);
            
            JProgressBar progressBar = new JProgressBar(0, 100);
            progressBar.setStringPainted(true);
            progressBar.setString("Receiving: 0%");
            
            JLabel fileLabel = new JLabel("Receiving: " + fileName);
            fileLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            progressDialog.add(fileLabel, BorderLayout.NORTH);
            progressDialog.add(progressBar, BorderLayout.CENTER);
            
            // Show dialog in a separate thread to not block receiving
            new Thread(() -> {
                progressDialog.setVisible(true);
            }).start();
            
            // Receive file data
            byte[] buffer = new byte[BUFFER_SIZE];
            int bytesRead;
            long totalBytesRead = 0;
            
            while (totalBytesRead < fileSize) {
                bytesRead = din.read(buffer, 0, (int) Math.min(buffer.length, fileSize - totalBytesRead));
                if (bytesRead == -1) break;
                
                fos.write(buffer, 0, bytesRead);
                totalBytesRead += bytesRead;
                
                // Update progress
                final int progress = (int) ((totalBytesRead * 100) / fileSize);
                SwingUtilities.invokeLater(() -> {
                    progressBar.setValue(progress);
                    progressBar.setString("Receiving: " + progress + "%");
                });
            }
            
            fos.close();
            
            // Close progress dialog
            SwingUtilities.invokeLater(() -> {
                progressDialog.dispose();
            });
            
            // Store the file for later access
            receivedFiles.put(fileName, outputFile);
            
            // Log in chat and show save option
            if (isImage) {
                try {
                    BufferedImage img = ImageIO.read(outputFile);
                    if (img != null) {
                        appendImageToChat(currentContact.getName(), img, fileName, false);
                    } else {
                        appendToChat(currentContact.getName(), "[Image received: " + fileName + "]", MessageType.RECEIVED_IMAGE);
                    }
                } catch (Exception e) {
                    appendToChat(currentContact.getName(), "[Image received: " + fileName + "]", MessageType.RECEIVED_IMAGE);
                }
            } else {
                appendToChat(currentContact.getName(), "[File received: " + fileName + "]", MessageType.RECEIVED_FILE);
            }
            
            // Show notification with save option
            int option = JOptionPane.showConfirmDialog(this, 
                "File received: " + fileName + "\nWould you like to save it now?", 
                "File Received", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);
            
            if (option == JOptionPane.YES_OPTION) {
                saveFile(fileName, outputFile);
            } else {
                appendToChat("System", "File stored temporarily. Right-click on the file message to save it later.", MessageType.SYSTEM);
            }
            
        } catch (IOException e) {
            appendToChat("System", "Error receiving file: " + e.getMessage(), MessageType.SYSTEM);
            e.printStackTrace();
        }
    }
    
    private void saveFile(String fileName, File sourceFile) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save File As");
        fileChooser.setSelectedFile(new File(fileName));
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File destFile = fileChooser.getSelectedFile();
            try {
                Files.copy(sourceFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                appendToChat("System", "File saved to: " + destFile.getAbsolutePath(), MessageType.SYSTEM);
            } catch (IOException e) {
                appendToChat("System", "Error saving file: " + e.getMessage(), MessageType.SYSTEM);
                e.printStackTrace();
            }
        }
    }
    
    private void appendImageToChat(String sender, BufferedImage image, String fileName, boolean isStegoImage) {
        SwingUtilities.invokeLater(() -> {
            try {
                StyledDocument doc = chatPane.getStyledDocument();
                
                // Create styles
                Style style = chatPane.addStyle("ImageStyle", null);
                
                // Get current time
                SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
                String time = sdf.format(new Date());
                
                // Add some spacing
                doc.insertString(doc.getLength(), "\n", style);
                
                // Add sender name
                StyleConstants.setForeground(style, Color.GRAY);
                doc.insertString(doc.getLength(), sender + ":\n", style);
                
                // Scale image if too large
                int maxWidth = 300;
                int maxHeight = 300;
                
                BufferedImage processedImage = image;

                if (image.getWidth() > maxWidth || image.getHeight() > maxHeight) {
                    double scale = Math.min(
                        (double) maxWidth / image.getWidth(),
                        (double) maxHeight / image.getHeight()
                    );
                    int newWidth = (int) (image.getWidth() * scale);
                    int newHeight = (int) (image.getHeight() * scale);
                    
                    BufferedImage scaledImage = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_ARGB);
                    Graphics2D g = scaledImage.createGraphics();
                    g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                    g.drawImage(image, 0, 0, newWidth, newHeight, null);
                    g.dispose();
                    
                    processedImage = scaledImage; // gán cho biến khác
                }

                // Add image
                StyleConstants.setAlignment(style, StyleConstants.ALIGN_LEFT);
                StyleConstants.setIcon(style, new ImageIcon(image));
                doc.insertString(doc.getLength(), ".", style);
                
                // Add file name for reference
                StyleConstants.setIcon(style, null);
                StyleConstants.setForeground(style, Color.GRAY);
                StyleConstants.setItalic(style, true);
                StyleConstants.setFontSize(style, 12);
                
                if (isStegoImage) {
                    doc.insertString(doc.getLength(), "\n[Steganography Image received: " + fileName + "] ", style);
                } else {
                    doc.insertString(doc.getLength(), "\n[Image received: " + fileName + "] ", style);
                }
                
                // Add time with different style
                StyleConstants.setFontSize(style, 10);
                doc.insertString(doc.getLength(), time + "\n", style);
                
                // Scroll to bottom
                chatPane.setCaretPosition(doc.getLength());
                
            } catch (BadLocationException e) {
                e.printStackTrace();
            }
        });
    }
    
    private boolean isImageFile(String fileName) {
        String lowerName = fileName.toLowerCase();
        return lowerName.endsWith(".jpg") || lowerName.endsWith(".jpeg") || 
               lowerName.endsWith(".png") || lowerName.endsWith(".gif") || 
               lowerName.endsWith(".bmp");
    }
    
    private void appendToChat(String sender, String message, MessageType type) {
        SwingUtilities.invokeLater(() -> {
            StyledDocument doc = chatPane.getStyledDocument();
            
            // Create styles for different message types
            Style style = chatPane.addStyle("MessageStyle", null);
            
            // Get current time
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
            String time = sdf.format(new Date());
            
            try {
                // Add some spacing between messages
                doc.insertString(doc.getLength(), "\n", style);
                
                // Format based on message type
                switch (type) {
                    case SENT:
                        StyleConstants.setAlignment(style, StyleConstants.ALIGN_RIGHT);
                        StyleConstants.setBackground(style, SENT_BUBBLE_COLOR);
                        StyleConstants.setForeground(style, Color.WHITE);
                        doc.insertString(doc.getLength(), message + " ", style);
                        
                        // Add time with different style
                        StyleConstants.setForeground(style, Color.GRAY);
                        StyleConstants.setItalic(style, true);
                        StyleConstants.setFontSize(style, 10);
                        doc.insertString(doc.getLength(), time + "\n", style);
                        break;
                        
                    case RECEIVED:
                        StyleConstants.setAlignment(style, StyleConstants.ALIGN_LEFT);
                        StyleConstants.setBackground(style, RECEIVED_BUBBLE_COLOR);
                        StyleConstants.setForeground(style, Color.BLACK);
                        doc.insertString(doc.getLength(), sender + ": " + message + " ", style);
                        
                        // Add time with different style
                        StyleConstants.setForeground(style, Color.GRAY);
                        StyleConstants.setItalic(style, true);
                        StyleConstants.setFontSize(style, 10);
                        doc.insertString(doc.getLength(), time + "\n", style);
                        break;
                        
                    case SENT_ENCRYPTED:
                        StyleConstants.setAlignment(style, StyleConstants.ALIGN_RIGHT);
                        StyleConstants.setBackground(style, new Color(0, 100, 200)); // Darker blue for encrypted
                        StyleConstants.setForeground(style, Color.WHITE);
                        doc.insertString(doc.getLength(), message + " ", style);
                        
                        // Add time with different style
                        StyleConstants.setForeground(style, Color.GRAY);
                        StyleConstants.setItalic(style, true);
                        StyleConstants.setFontSize(style, 10);
                        doc.insertString(doc.getLength(), time + "\n", style);
                        break;
                        
                    case RECEIVED_ENCRYPTED:
                        StyleConstants.setAlignment(style, StyleConstants.ALIGN_LEFT);
                        StyleConstants.setBackground(style, new Color(220, 220, 220)); // Darker gray for encrypted
                        StyleConstants.setForeground(style, Color.BLACK);
                        doc.insertString(doc.getLength(), sender + ": " + message + " ", style);

                        // Add time with different style
                        StyleConstants.setForeground(style, Color.GRAY);
                        StyleConstants.setItalic(style, true);
                        StyleConstants.setFontSize(style, 10);
                        doc.insertString(doc.getLength(), time + "\n", style);
                        break;
                        
                    case SENT_IMAGE:
                    case SENT_FILE:
                        StyleConstants.setAlignment(style, StyleConstants.ALIGN_RIGHT);
                        StyleConstants.setBackground(style, SENT_BUBBLE_COLOR);
                        StyleConstants.setForeground(style, Color.WHITE);
                        doc.insertString(doc.getLength(), message + " ", style);
                        
                        // Add time with different style
                        StyleConstants.setForeground(style, Color.GRAY);
                        StyleConstants.setItalic(style, true);
                        StyleConstants.setFontSize(style, 10);
                        doc.insertString(doc.getLength(), time + "\n", style);
                        break;
                        
                    case RECEIVED_IMAGE:
                    case RECEIVED_FILE:
                    case RECEIVED_STEGO:
                        StyleConstants.setAlignment(style, StyleConstants.ALIGN_LEFT);
                        StyleConstants.setBackground(style, RECEIVED_BUBBLE_COLOR);
                        StyleConstants.setForeground(style, Color.BLACK);
                        doc.insertString(doc.getLength(), sender + ": " + message + " ", style);
                        
                        // Add time with different style
                        StyleConstants.setForeground(style, Color.GRAY);
                        StyleConstants.setItalic(style, true);
                        StyleConstants.setFontSize(style, 10);
                        doc.insertString(doc.getLength(), time + "\n", style);
                        break;
                        
                    case SENT_GROUP:
                        StyleConstants.setAlignment(style, StyleConstants.ALIGN_RIGHT);
                        StyleConstants.setBackground(style, new Color(76, 175, 80)); // Green for group messages
                        StyleConstants.setForeground(style, Color.WHITE);
                        doc.insertString(doc.getLength(), message + " ", style);
                        
                        // Add time with different style
                        StyleConstants.setForeground(style, Color.GRAY);
                        StyleConstants.setItalic(style, true);
                        StyleConstants.setFontSize(style, 10);
                        doc.insertString(doc.getLength(), time + "\n", style);
                        break;
                        
                    case RECEIVED_GROUP:
                        StyleConstants.setAlignment(style, StyleConstants.ALIGN_LEFT);
                        StyleConstants.setBackground(style, new Color(220, 237, 200)); // Light green for received group messages
                        StyleConstants.setForeground(style, Color.BLACK);
                        doc.insertString(doc.getLength(), sender + ": " + message + " ", style);
                        
                        // Add time with different style
                        StyleConstants.setForeground(style, Color.GRAY);
                        StyleConstants.setItalic(style, true);
                        StyleConstants.setFontSize(style, 10);
                        doc.insertString(doc.getLength(), time + "\n", style);
                        break;
                        
                    case SYSTEM:
                        StyleConstants.setAlignment(style, StyleConstants.ALIGN_CENTER);
                        StyleConstants.setForeground(style, Color.GRAY);
                        StyleConstants.setItalic(style, true);
                        doc.insertString(doc.getLength(), "--- " + message + " ---\n", style);
                        break;
                }
                
                // Scroll to bottom
                chatPane.setCaretPosition(doc.getLength());
                
            } catch (BadLocationException e) {
                e.printStackTrace();
            }
        });
    }
    
    // Clean up resources when closing
 // Modify your disconnect method to end any active calls
    public void disconnect() {
        try {
            // End any active voice call
            if (voiceCallManager != null && voiceCallManager.isCallActive()) {
                voiceCallManager.endCall();
            }
            
            // Stop any active voice recording
            if (isRecordingVoice && voiceRecorder != null) {
                voiceRecorder.stopRecording();
                isRecordingVoice = false;
                
                if (tempVoiceFile != null) {
                    tempVoiceFile.delete();
                    tempVoiceFile = null;
                }
            }
            
            isConnected = false;
            if (din != null) din.close();
            if (dout != null) dout.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Helper classes
    private static class Contact {
        private String name;
        private String status;
        private String avatarPath;
        
        public Contact(String name, String status, String avatarPath) {
            this.name = name;
            this.status = status;
            this.avatarPath = avatarPath;
        }
        
        public String getName() {
            return name;
        }
        
        public String getStatus() {
            return status;
        }
        
        public String getAvatarPath() {
            return avatarPath;
        }
    }
    
    private static class Group {
        private String name;
        private List<String> members;
        
        public Group(String name, List<String> members) {
            this.name = name;
            this.members = members;
        }
        
        public String getName() {
            return name;
        }
        
        public List<String> getMembers() {
            return members;
        }
    }
    
    private enum MessageType {
        SENT,
        RECEIVED,
        SENT_IMAGE,
        RECEIVED_IMAGE,
        SENT_FILE,
        RECEIVED_FILE,
        SYSTEM,
        SENT_ENCRYPTED,
        RECEIVED_ENCRYPTED,
        RECEIVED_STEGO,
        SENT_GROUP,
        RECEIVED_GROUP
    }
    
    public static void main(String[] args) {
    	System.out.println("Starting application...");
    	try {
        	System.out.println("Starting application...");
            // Set system look and feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Register emoji font if available
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            try {
            	System.out.println("Starting application...");

                ge.registerFont(Font.createFont(Font.TRUETYPE_FONT, new File("fonts/seguiemj.ttf")));
            } catch (Exception e) {
                // Fallback to system fonts
            	System.out.println("Font loading failed!");
            	System.out.println("Emoji font not found, using system fonts");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Chat Travel - Modern Messenger");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 700);
            frame.setMinimumSize(new Dimension(800, 600));
            frame.setLocationRelativeTo(null);
            
            // Add the chat panel
            chat_Travel chatPanel = new chat_Travel();
            frame.getContentPane().add(chatPanel);
            
            // Add window listener to clean up resources when closing
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    chatPanel.disconnect();
                }
            });
            
            // Display the window
            frame.setVisible(true);
        });
    }
}
