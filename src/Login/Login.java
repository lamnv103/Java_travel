package Login;

import java.awt.Color;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.net.URL;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import Home.Home;
import SQL.ConnectSQL;

public class Login extends JFrame implements ActionListener{

    private JTextField textField;
    public static JFrame frame;
    public static SignUp sigin;
    public static Remember remember;
    public static String userNameLogin = "";
    PreparedStatement ps = null;
    ResultSet rs = null;
    private JPasswordField passwordField;
    private JButton btnSignIn, btnSignUp;
    JLabel lblNewLabel_1;
	private JButton btnremember;

    /**
     * Create the frame.
     * @throws SQLException 
     */
    @SuppressWarnings("unchecked")
    

    
    public Login() throws SQLException {
        setBounds(100, 100, 920, 540);
        setLocationRelativeTo(null);
        setBackground(Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        
	    URL urliconNotpad = Login.class.getResource("Travel Agency Logo.png");
	    Image img = Toolkit.getDefaultToolkit().createImage(urliconNotpad);
	    this.setIconImage(img);
    
        sigin = new SignUp();
        remember = new Remember();

        JLabel lblNewLabel = new JLabel();
        lblNewLabel.setIcon(new ImageIcon(getClass().getResource("/icon/bien-Da-Nang-9.jpg")));
        lblNewLabel.setBounds(0, 0, 460, 501);
        getContentPane().add(lblNewLabel);

        // Create lblNewLabel_1 and set layout to null
        lblNewLabel_1 = new JLabel();
        lblNewLabel_1.setBackground(Color.WHITE);
        lblNewLabel_1.setOpaque(true);
        lblNewLabel_1.setBounds(458, 0, 446, 501);
        lblNewLabel_1.setLayout(null);
        getContentPane().add(lblNewLabel_1);

        // Move passwordField to lblNewLabel_1
        passwordField = new JPasswordField();
        passwordField.setBounds(126, 251, 221, 27);
        passwordField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                passwordFieldKeyReleased(evt);
            }
        });
        lblNewLabel_1.add(passwordField);

        // Move textField to lblNewLabel_1
        textField = new JTextField();
        textField.setBounds(126, 172, 221, 27);
        textField.setColumns(10);
        textField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                textFieldKeyReleased(evt);
            }
        });
        lblNewLabel_1.add(textField);

        // Move btnNewButton to lblNewLabel_1
        btnSignIn = new JButton("Đăng Nhập");
        btnSignIn.setForeground(Color.WHITE);
        btnSignIn.setBackground(new Color(0, 0, 128));
        btnSignIn.addActionListener(this);
        btnSignIn.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                btnNewButtonKeyReleased(evt);
            }
        });
        btnSignIn.setBounds(181, 317, 101, 38);
        lblNewLabel_1.add(btnSignIn);

        // Other labels
        JLabel lblNewLabel_2 = new JLabel("Tài khoản:");
        lblNewLabel_2.setBounds(107, 141, 133, 20);
        lblNewLabel_1.add(lblNewLabel_2);

        JLabel lblNewLabel_3 = new JLabel("Mật khẩu:");
        lblNewLabel_3.setBounds(107, 220, 122, 20);
        lblNewLabel_1.add(lblNewLabel_3);

        // Move lblNewLabel_4 to lblNewLabel_1
        JLabel lblNewLabel_4 = new JLabel();
        lblNewLabel_4.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\unnamed.gif"));
        lblNewLabel_4.setBounds(119, 43, 240, 97);
        lblNewLabel_1.add(lblNewLabel_4);

        // Move btnNewButton_1 to lblNewLabel_1
        btnremember = new JButton("Quên mật khẩu.");
        btnremember.setOpaque(true);
        btnremember.addActionListener(this);
        btnremember.setBounds(274, 283, 133, 20);
        btnremember.setForeground(Color.BLUE);
        btnremember.setBorderPainted(false);
        btnremember.setContentAreaFilled(false);
        lblNewLabel_1.add(btnremember);

        // Move btnNewButton_2 to lblNewLabel_1
        btnSignUp = new JButton("Bạn chưa có tài khoản.");
        btnSignUp.setBackground(Color.WHITE);
        btnSignUp.setBounds(139, 367, 183, 23);
        btnSignUp.setForeground(Color.BLUE);
        btnSignUp.setBorderPainted(false);
        btnSignUp.setContentAreaFilled(false);
        btnSignUp.setOpaque(true);
        btnSignUp.addActionListener(this);
        lblNewLabel_1.add(btnSignUp);
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if (e.getSource() == btnSignIn) {
	        send();
		} else if (e.getSource() == btnSignUp) {
			lblNewLabel_1.setVisible(false);
            sigin.setVisible(true);
            getContentPane().add(sigin);
		}else if (e.getSource() == btnremember ) {
			lblNewLabel_1.setVisible(false);
			remember.setVisible(true);
			getContentPane().add(remember);
		}
	}

    public void resetForm() {
        textField.setText("");
        passwordField.setText("");
        textField.requestFocus();
    }

    public void send() {
        String user = textField.getText();
        String pass = new String(passwordField.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "UserName And PassWord Isn't Null !");
            this.resetForm();
        } else if (ConnectSQL.open()) {
            try {
                boolean isAuthenticated = false;
                ps = ConnectSQL.cnn.prepareStatement("select Taikhoan,matkhau from tblDangNhap");
                rs = ps.executeQuery();

                while (rs.next()) {
                    String username = rs.getString("Taikhoan");
                    String password = rs.getString("matkhau");

                    if (user.equals(username) && pass.equals(password)) {
                    	userNameLogin = username;
                        isAuthenticated = true;
                        break;
                    }
                }

                if (isAuthenticated) {
                    new Home().frame.setVisible(true);
                    this.dispose();
                } else {
                	this.setVisible(false);
                    JOptionPane.showMessageDialog(null, "Tài khoản hoặc mật khẩu không đúng", "Lỗi đăng nhập", JOptionPane.ERROR_MESSAGE);
                    this.resetForm();
                    new Login().setVisible(true);
                }
            } catch (SQLException ex) {
                Logger.getLogger(Login.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void textFieldKeyReleased(java.awt.event.KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            passwordField.requestFocus();
        }
    }

    private void passwordFieldKeyReleased(java.awt.event.KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            send();
        }
    }

    private void btnNewButtonKeyReleased(java.awt.event.KeyEvent evt) {
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            send();
        }
    }

    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            Logger.getLogger(Login.class.getName()).log(Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
					new Login().setVisible(true);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
            }
        });
    }
}
