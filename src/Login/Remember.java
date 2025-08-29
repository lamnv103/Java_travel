package Login;

import java.awt.Color;
import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import SQL.ConnectSQL;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JFrame;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Remember extends JPanel {

    private static final long serialVersionUID = 1L;
    private JTextField Email;
    private JPasswordField passwordField;
    private JPasswordField passwordField_1;
    private JTextField TenTK;
    public Login login;
	private JButton btnNewButton_1;


    
    
    
    
    public Remember() throws SQLException {
    	setBounds(458, 0, 446, 501);
    	setBackground(new Color(255, 255, 255));
        setBorder(new EmptyBorder(5, 5, 5, 5));
        setLayout(null);
        


        JLabel lblNewLabel = new JLabel("Lấy lại tài khoảng");
        lblNewLabel.setForeground(new Color(0, 64, 128));
        lblNewLabel.setFont(new Font("UTM A&S Graceland", Font.BOLD, 42));
        lblNewLabel.setBounds(76, 11, 288, 74);
        add(lblNewLabel);

        Email = new JTextField();
        Email.setBounds(127, 140, 217, 34);
        add(Email);
        Email.setColumns(10);

        JLabel jlaybelmail = new JLabel("Nhập Email TK:");
        jlaybelmail.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jlaybelmail.setBounds(40, 103, 114, 26);
        add(jlaybelmail);

        JLabel jlaybelTK = new JLabel("Nhập Tên TK Của Bạn:");
        jlaybelTK.setFont(new Font("Times New Roman", Font.BOLD, 16));
        jlaybelTK.setBounds(40, 188, 186, 26);
        add(jlaybelTK);

        passwordField = new JPasswordField();
        passwordField.setBounds(127, 373, 217, 26);
        add(passwordField);

        passwordField_1 = new JPasswordField();
        passwordField_1.setBounds(127, 308, 217, 26);
        add(passwordField_1);

        JButton btnNewButton = new JButton("Xác nhận");
        btnNewButton.setForeground(new Color(255, 255, 255));
        btnNewButton.setBackground(new Color(0, 64, 128));
        btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 18));
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resetPassword();
                resetForm();
            }
        });
        btnNewButton.setBounds(169, 431, 135, 47);
        add(btnNewButton);

        TenTK = new JTextField();
        TenTK.setColumns(10);
        TenTK.setBounds(127, 226, 217, 34);
        add(TenTK);

        JLabel lblNewLabel_1 = new JLabel("Nhập MK :");
        lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
        lblNewLabel_1.setBounds(40, 271, 114, 26);
        add(lblNewLabel_1);

        JLabel lblNewLabel_1_1 = new JLabel("Nhập Lại MK:");
        lblNewLabel_1_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
        lblNewLabel_1_1.setBounds(40, 342, 114, 26);
        add(lblNewLabel_1_1);
        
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
    public void resetForm() {
        Email.setText("");
        passwordField.setText("");
        TenTK.requestFocus();
        passwordField_1.setText("");
    }

    private void resetPassword() {
        String email = Email.getText();
        String username = TenTK.getText();
        String newPassword = new String(passwordField.getPassword());
        String confirmPassword = new String(passwordField_1.getPassword());

        if (!newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Mật khẩu không khớp!");
            return;
        }

        try (Connection connection = DriverManager.getConnection("jdbc:sqlserver://Admin-PC:1433;databaseName=master;integratedSecurity=true;encrypt=false;trustServerCertificate=true")) {
            String query = "SELECT * FROM tblDangnhap WHERE Email = ? AND Taikhoan = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, email);
            statement.setString(2, username);

            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                // User exists, update password
                String updateQuery = "UPDATE tblDangnhap SET matkhau = ? WHERE Email = ? AND Taikhoan = ?";
                PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
                updateStatement.setString(1, newPassword);
                updateStatement.setString(2, email);
                updateStatement.setString(3, username);
                updateStatement.executeUpdate();

                JOptionPane.showMessageDialog(this, "Mật khẩu đã được cập nhật!");
            } else {
                JOptionPane.showMessageDialog(this, "Email hoặc tài khoảng sai!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật mật khẩu!");
        }
    }
}
