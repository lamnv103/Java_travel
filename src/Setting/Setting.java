package Setting;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Home.DVNhaHang;
import Home.DVKhachSan;
import Home.Home;
import Home.Home1;
import Login.Login;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Frame;
import java.awt.GraphicsDevice;
import java.awt.Window;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.JSeparator;
import javax.swing.SwingUtilities;

public class Setting extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JPanel panel_2;

	private JButton nnhahang;

	private JButton btnDchVKhch;
	
	public static Home home;
	public static Home1 home1;
	public static DVNhaHang dvnhahang;
	public static DVKhachSan dvkhachsan;
	public static Login login;
	public Frame frame;
	private JButton btnngXut;

	
	public Setting() throws SQLException {
		setBounds(0, 103, 1183, 673);
		setBorder(new EmptyBorder(5, 5, 5, 5));
		setLayout(null);
		
        dvnhahang = new DVNhaHang();
        dvkhachsan = new DVKhachSan();
        login = new Login();
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 64, 128));
		panel.setBounds(0, 0, 192, 673);
		add(panel);
		panel.setLayout(null);
		
		nnhahang = new JButton("Dịch vụ nhà hàng");
		nnhahang.setForeground(new Color(255, 255, 255));
		nnhahang.setBackground(new Color(0, 64, 128));
		nnhahang.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        panel_2.setVisible(false);
		        dvkhachsan.setVisible(false);
		        dvnhahang.setVisible(true);
		        try {
					dvnhahang.loadData();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
		        add(dvnhahang);
		    }
		});
		nnhahang.setFont(new Font("Times New Roman", Font.BOLD, 16));
		nnhahang.setBounds(10, 178, 172, 61);
		nnhahang.setBorderPainted(false);
		panel.add(nnhahang);

		
		btnDchVKhch = new JButton("Dịch vụ khách sạn");
		btnDchVKhch.setForeground(Color.WHITE);
		btnDchVKhch.setFont(new Font("Times New Roman", Font.BOLD, 16));
		btnDchVKhch.setBorderPainted(false);
		btnDchVKhch.setBackground(new Color(0, 64, 128));
		btnDchVKhch.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        panel_2.setVisible(false);
		        dvnhahang.setVisible(false);
		        dvkhachsan.setVisible(true);
		        try {
		            dvkhachsan.loadData();
		        } catch (SQLException e1) {
		            e1.printStackTrace();
		        }
		        
		        if (panel.getComponentZOrder(dvkhachsan) == -1) {
		            add(dvkhachsan);
		        }
		    }
		});
		btnDchVKhch.setBounds(10, 262, 172, 61);
		panel.add(btnDchVKhch);

		
		JButton btnCcTourDu = new JButton("Các tour du lịch");
		btnCcTourDu.setForeground(Color.WHITE);
		btnCcTourDu.setFont(new Font("Times New Roman", Font.BOLD, 16));
		btnCcTourDu.setBorderPainted(false);
		btnCcTourDu.setBackground(new Color(0, 64, 128));
		btnCcTourDu.setBounds(10, 333, 172, 61);
		panel.add(btnCcTourDu);
		
		btnngXut = new JButton("Đăng xuất");
		btnngXut.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đăng xuất?", "Xác nhận",
                        JOptionPane.YES_NO_OPTION);
                if (confirmResult == JOptionPane.YES_OPTION) {
                    JFrame topLevelFrame = (JFrame) SwingUtilities.getWindowAncestor(Setting.this);
                    if (topLevelFrame != null) {
                        topLevelFrame.dispose();
                        try {
							new Login().setVisible(true);
						} catch (SQLException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
                    } else {
                        System.err.println("Unable to find top-level JFrame.");
                    }
                }
            }
        });
		btnngXut.setForeground(Color.WHITE);
		btnngXut.setFont(new Font("Times New Roman", Font.BOLD, 16));
		btnngXut.setBorderPainted(false);
		btnngXut.setBackground(new Color(0, 64, 128));
		btnngXut.setBounds(10, 423, 172, 61);
		panel.add(btnngXut);

		JSeparator separator = new JSeparator();
		separator.setBackground(new Color(255, 255, 255));
		separator.setBounds(0, 573, 1182, 8);
		panel.add(separator);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(0, 64, 128));
		panel_1.setBounds(186, 577, 997, 96);
		add(panel_1);
		
		panel_2 = new JPanel();
		panel_2.setBounds(192, 0, 991, 577);
		add(panel_2);
		
		
	}
	
  
}
