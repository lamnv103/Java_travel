package Login;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Enumeration;

import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import SQL.ConnectSQL;

public class SignUp extends JPanel {
    public static SignUp sigin;

    public static final long serialVersionUID = 1L;
    public JPanel contentPane;
    public JTextField textField;
    public JPasswordField password1;
    public JPasswordField password2;
    public JTextField Email;
    private JTextField Taikhoan;
    private JTextField Ten;

    private boolean Gioitinh;

    private JButton btnNewButton;

    private ConnectSQL conn;
    PreparedStatement ps;
    ResultSet rs;

    private JRadioButton btn_gioiTinh_Nam;
    private JRadioButton btn_gioiTinh_Nu;
    private ButtonGroup btn_gioiTinh;
    private JButton btnNewButton_1;

    public SignUp() throws SQLException {
        setBounds(458, 0, 446, 501);
        setBackground(new Color(255, 255, 255));
        setBorder(new EmptyBorder(5, 5, 5, 5));
        setLayout(null);

        Taikhoan = new JTextField();
        Taikhoan.setBounds(110, 195, 240, 35);
        add(Taikhoan);
        Taikhoan.setColumns(10);

        password1 = new JPasswordField();
        password1.setBounds(110, 264, 240, 35);
        add(password1);

        password2 = new JPasswordField();
        password2.setBounds(110, 332, 240, 35);
        add(password2);

        Email = new JTextField();
        Email.setBounds(110, 392, 240, 35);
        add(Email);
        Email.setColumns(10);

        JLabel lblNewLabel_38 = new JLabel("Tên người dùng: ");
        lblNewLabel_38.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lblNewLabel_38.setBounds(44, 97, 112, 23);
        add(lblNewLabel_38);

        JLabel lblNewLabel_39 = new JLabel("Giới tính: ");
        lblNewLabel_39.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lblNewLabel_39.setBounds(127, 143, 65, 18);
        add(lblNewLabel_39);

        btn_gioiTinh_Nam = new JRadioButton("Nam");
        btn_gioiTinh_Nam.setBounds(194, 142, 64, 23);
        add(btn_gioiTinh_Nam);
        
        btn_gioiTinh_Nu = new JRadioButton("Nữ");
        btn_gioiTinh_Nu.setBounds(260, 142, 47, 23);
        add(btn_gioiTinh_Nu);
        
        btn_gioiTinh = new ButtonGroup();
        btn_gioiTinh.add(btn_gioiTinh_Nam);
        btn_gioiTinh.add(btn_gioiTinh_Nu);
        
        Ten = new JTextField();
        Ten.setColumns(10);
        Ten.setBounds(161, 95, 226, 29);
        add(Ten);

        JLabel lblNewLabel = new JLabel("Đăng kí");
        lblNewLabel.setForeground(new Color(0, 128, 255));
        lblNewLabel.setFont(new Font("UTM A&S Graceland", Font.PLAIN, 64));
        lblNewLabel.setBounds(127, -23, 211, 109);
        add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Tên tài khoản:");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblNewLabel_1.setBounds(75, 172, 135, 21);
        add(lblNewLabel_1);

        JLabel lblNewLabel_1_1 = new JLabel("Mật khẩu:");
        lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblNewLabel_1_1.setBounds(75, 241, 135, 21);
        add(lblNewLabel_1_1);

        JLabel lblNewLabel_1_2 = new JLabel("Nhập lại mật khẩu:");
        lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblNewLabel_1_2.setBounds(75, 310, 135, 21);
        add(lblNewLabel_1_2);

        JLabel lblNewLabel_1_3 = new JLabel("Nhập email:");
        lblNewLabel_1_3.setFont(new Font("Tahoma", Font.BOLD, 11));
        lblNewLabel_1_3.setBounds(75, 370, 135, 21);
        add(lblNewLabel_1_3);

        btnNewButton = new JButton("Xác Nhận");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String taikhoan = Taikhoan.getText();
                String ten = Ten.getText();
                String email = Email.getText();
                String matkhau1 = new String(password1.getPassword());
                String matkhau2 = new String(password2.getPassword());
                String gioiTinh = getSelectedGender();
                
                // Validate all fields
                if (taikhoan.isEmpty() || ten.isEmpty() || email.isEmpty() || matkhau1.isEmpty() || matkhau2.isEmpty() || gioiTinh.isEmpty()) {
                    JOptionPane.showMessageDialog(btnNewButton, "Vui lòng điền đầy đủ thông tin!");
                    return;
                }

                // Validate password match
                if (!matkhau1.equals(matkhau2)) {
                    JOptionPane.showMessageDialog(btnNewButton, "Mật khẩu không khớp!");
                    return;
                }
                
                // Validate email format
                if (!EmailValidator.validate(email)) {
                    JOptionPane.showMessageDialog(btnNewButton, "Email không hợp lệ! Vui lòng nhập đúng định dạng email.");
                    return;
                }
                
                // Check if email already exists
                if (isEmailExists(email)) {
                    JOptionPane.showMessageDialog(btnNewButton, "Email này đã được sử dụng! Vui lòng sử dụng email khác.");
                    return;
                }
                
                // Generate verification code
                String verificationCode = EmailSender.generateVerificationCode();
                
                // Send verification email
                boolean emailSent = EmailSender.sendVerificationEmail(email, verificationCode);
                if (!emailSent) {
                    JOptionPane.showMessageDialog(btnNewButton, "Không thể gửi email xác nhận. Vui lòng kiểm tra lại email hoặc thử lại sau.");
                    return;
                }
                
                // Show verification dialog
                JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(SignUp.this);
                VerificationDialog dialog = new VerificationDialog(parentFrame, verificationCode);
                dialog.setVisible(true);
                
                // Check if verification was successful
                if (dialog.isVerified()) {
                    // Register the user
                    registerUser(taikhoan, matkhau1, email, ten, gioiTinh);
                } else {
                    JOptionPane.showMessageDialog(btnNewButton, "Xác thực không thành công. Vui lòng thử lại.");
                }
            }
        });
        
        btnNewButton.setForeground(new Color(255, 255, 255));
        btnNewButton.setBackground(new Color(0, 64, 128));
        btnNewButton.setBounds(152, 455, 151, 35);
        add(btnNewButton);
        
        btnNewButton_1 = new JButton("<-");
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(btnNewButton_1);
                topFrame.dispose();  // Đóng cửa sổ Remember hiện tại
                try {
                    new Login().setVisible(true);  // Mở cửa sổ Login
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }
        });
        btnNewButton_1.setForeground(Color.WHITE);
        btnNewButton_1.setFont(new Font("Trebuchet MS", Font.BOLD, 16));
        btnNewButton_1.setBackground(new Color(0, 64, 128));
        btnNewButton_1.setBounds(10, 11, 52, 23);
        add(btnNewButton_1);
    }
    
    /**
     * Check if an email already exists in the database
     * @param email The email to check
     * @return true if the email exists, false otherwise
     */
    private boolean isEmailExists(String email) {
        try (Connection connection = DriverManager.getConnection(
            "jdbc:sqlserver://Admin-PC:1433;databaseName=master;encrypt=true;trustServerCertificate=true",
            "sa", // username
            "123456789" // password
        )) {
            String sql = "SELECT COUNT(*) FROM tblDangnhap WHERE Email = ?";
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, email);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt(1) > 0;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Lỗi khi kiểm tra email: " + e.getMessage());
        }
        return false;
    }

    /**
     * Register a new user in the database
     * @param taikhoan Username
     * @param matkhau Password
     * @param email Email
     * @param ten Name
     * @param gioiTinh Gender
     */
    private void registerUser(String taikhoan, String matkhau, String email, String ten, String gioiTinh) {
        try (Connection connection = DriverManager.getConnection(
        	    "jdbc:sqlserver://Admin-PC:1433;databaseName=master;encrypt=true;trustServerCertificate=true",
        	    "sa", // hoặc user SQL khác
        	    "123456789" // thay bằng mật khẩu thực tế
        	)) {
            String sql = "INSERT INTO tblDangnhap (Taikhoan, matkhau, Email, Ten, GioiTinh) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, taikhoan);
                ps.setString(2, matkhau); // Bạn nên hash mật khẩu trước khi lưu
                ps.setString(3, email);
                ps.setString(4, ten);
                ps.setString(5, gioiTinh);

                int x = ps.executeUpdate();
                if (x > 0) {
                    JOptionPane.showMessageDialog(this, "Đăng ký thành công!");
                    xoaFrom();
                } else {
                    JOptionPane.showMessageDialog(this, "Đăng ký thất bại!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi kết nối cơ sở dữ liệu: " + e.getMessage());
        }
    }
    
    private String getSelectedGender() {
        Enumeration<AbstractButton> buttons = btn_gioiTinh.getElements();
        while (buttons.hasMoreElements()) {
            AbstractButton button = buttons.nextElement();
            if (button.isSelected()) {
                return button.getText();
            }
        }
        return "";
    }
    
    public void xoaFrom() {
        Ten.setText("");
        Taikhoan.setText("");
        Email.setText("");
        password1.setText("");
        password2.setText("");
        btn_gioiTinh.clearSelection();
    }
}
