package Home;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.sql.Date;
import java.util.Random;
import java.util.Vector;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import Login.Login;
import SQL.ConnectSQL;

import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class KhachSan extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnNewButton;
	private JLabel lblNewLabel;
	private JButton btnNewButton_1;
	private JPanel panel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JButton btnNewButton_2;
	private JPanel panel_2;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JButton btnNewButton_3;
	private JPanel panel_3;
	private JLabel lblNewLabel_6;
	private JLabel lblNewLabel_7;
	private JButton btnNewButton_4;
	private JPanel panel_4;
	private JLabel lblNewLabel_8;
	private JLabel lblNewLabel_9;
	private JButton btnNewButton_5;
	private JPanel panel_5;
	private JLabel lblNewLabel_10;
	private JLabel lblNewLabel_11;
	private JButton btnNewButton_6;
	private JPanel panel_6;
	private JLabel lblNewLabel_12;
	private JLabel lblNewLabel_13;
	private JButton btnNewButton_7;
	private JPanel panel_7;
	private JLabel lblNewLabel_14;
	private JLabel lblNewLabel_15;
	private JButton btnNewButton_8;
	private JPanel panel_8;
	private JLabel lblNewLabel_16;
	private JLabel lblNewLabel_17;
	private JLabel lblNewLabel_18;
	private JLabel lblNewLabel_19;
	private JLabel lblNewLabel_20;
	private JLabel lblNewLabel_21;
	private JLabel lblNewLabel_22;
	private JLabel lblNewLabel_23;
	private JLabel lblNewLabel_24;
	private JLabel lblNewLabel_25;
	private JLabel lblNewLabel_26;
	private JLabel lblNewLabel_27;
	private JLabel lblNewLabel_28;
	private JLabel lblNewLabel_29;
	private JLabel lblNewLabel_30;
	private JLabel lblNewLabel_31;
	private JLabel lblNewLabel_32;
	private JLabel lblNewLabel_33;
	private JLabel lblNewLabel_34;
	private JLabel lblNewLabel_35;
	private JPanel panel_9;
	private JLabel lblNewLabel_36;
	private JLabel lblNewLabel_37;
	private JTextField tfCCCD;
	private JLabel lblNewLabel_41;
	private JPanel panel_10;
	private JTable table;
	private JScrollPane scrollPane;
	public DVKhachSan dvkhachsan;

	private JButton btnDelete;
	private ConnectSQL conn;
	PreparedStatement ps;
	ResultSet rs;

	int n1 = 0, n2 = 0, n3 = 0, n4 = 0, n5 = 0, n6 = 0, n7 = 0, n8 = 0, n9 = 0;
	private JTextField pays;

	private JLabel total;

	private JLabel bals;
	private JDateChooser dateChooserDat, dateChooserTra;
	private JButton btnThanhtien;
	private long soNgay;
	private java.sql.Date ngayDatPhong, ngayTraPhong;

	public KhachSan() throws SQLException {
		conn = new ConnectSQL();
		int[] ids = getIDPhong();
		int[] soluongs = getSoluong();
		createUI(ids, soluongs);
	}

	public void createUI(int[] ids, int[] soluongs) {
		setBackground(new Color(240, 240, 240));
		setBounds(195, 0, 1005, 608);
		setLayout(null);

		btnNewButton = new JButton("");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Show confirmation dialog
				int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt phòng?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirmResult == JOptionPane.YES_OPTION) {
					int i;
					try {
						i = Integer.parseInt(lblNewLabel.getText());
					} catch (NumberFormatException ex) {
						// Handle the case where lblNewLabel.getText() is not a valid integer
						JOptionPane.showMessageDialog(null, "Số lượng phòng không hợp lệ.", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
						return; // Exit the method early
					}

					if (i <= 0) {
						JOptionPane.showMessageDialog(null, "Phòng đã hết.");
					} else {
						i--; // Decrement i by 1
						n1++; // Increment n by 1
						lblNewLabel.setText(String.valueOf(i));

						addtable(ids[0], n1, 1, "Phòng Thường", 200000, "1 ngày");

						cal();
					}
				}
			}
		});

		btnNewButton.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\khachsan1.jpg"));
		btnNewButton.setBounds(10, 11, 180, 140);
		add(btnNewButton);

		JPanel panel = new JPanel();
		panel.setBounds(10, 153, 180, 48);
		add(panel);
		panel.setLayout(null);

		lblNewLabel = new JLabel(soluongs[0] + "");
		lblNewLabel.setBounds(48, 6, 25, 20);
		panel.add(lblNewLabel);
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setToolTipText("");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));

		JLabel lblNewLabel_1 = new JLabel("Còn lại");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(10, 9, 39, 14);
		panel.add(lblNewLabel_1);

		lblNewLabel_18 = new JLabel("Phòng Thường");
		lblNewLabel_18.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_18.setForeground(new Color(64, 0, 64));
		lblNewLabel_18.setBounds(91, 28, 89, 20);
		panel.add(lblNewLabel_18);

		lblNewLabel_19 = new JLabel("Tầng 1");
		lblNewLabel_19.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_19.setBounds(77, 6, 59, 20);
		panel.add(lblNewLabel_19);

		btnNewButton_1 = new JButton("");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Show confirmation dialog
				int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt phòng?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirmResult == JOptionPane.YES_OPTION) {
					int i;
					try {
						i = Integer.parseInt(lblNewLabel_2.getText());
					} catch (NumberFormatException ex) {
						// Handle the case where lblNewLabel.getText() is not a valid integer
						JOptionPane.showMessageDialog(null, "Số lượng phòng không hợp lệ.", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
						return; // Exit the method early
					}

					if (i <= 0) {
						JOptionPane.showMessageDialog(null, "Phòng đã hết.");
					} else {
						i--; // Decrement i by 1
						n2++; // Increment n by 1
						lblNewLabel_2.setText(String.valueOf(i));

						addtable(ids[1], n2, 2, "Phòng VIP 1", 400000, "1 ngày");

						cal();
					}
				}
			}
		});

		btnNewButton_1.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\khachsan2 .jpg"));
		btnNewButton_1.setBounds(200, 11, 180, 140);
		add(btnNewButton_1);

		panel_1 = new JPanel();
		panel_1.setLayout(null);
		panel_1.setBounds(200, 153, 180, 48);
		add(panel_1);

		lblNewLabel_2 = new JLabel(soluongs[1] + "");
		lblNewLabel_2.setToolTipText("");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_2.setBounds(48, 6, 25, 20);
		panel_1.add(lblNewLabel_2);

		lblNewLabel_3 = new JLabel("Còn lại");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_3.setBounds(10, 9, 46, 14);
		panel_1.add(lblNewLabel_3);

		lblNewLabel_20 = new JLabel("Tầng 2");
		lblNewLabel_20.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_20.setBounds(77, 6, 59, 20);
		panel_1.add(lblNewLabel_20);

		lblNewLabel_21 = new JLabel("Phòng VIP 1");
		lblNewLabel_21.setForeground(new Color(64, 0, 64));
		lblNewLabel_21.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_21.setBounds(91, 28, 89, 20);
		panel_1.add(lblNewLabel_21);

		btnNewButton_2 = new JButton("");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Show confirmation dialog
				int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt phòng?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirmResult == JOptionPane.YES_OPTION) {
					int i;
					try {
						i = Integer.parseInt(lblNewLabel_4.getText());
					} catch (NumberFormatException ex) {
						// Handle the case where lblNewLabel.getText() is not a valid integer
						JOptionPane.showMessageDialog(null, "Số lượng phòng không hợp lệ.", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
						return; // Exit the method early
					}

					if (i <= 0) {
						JOptionPane.showMessageDialog(null, "Phòng đã hết.");
					} else {
						i--; // Decrement i by 1
						n3++; // Increment n by 1
						lblNewLabel_4.setText(String.valueOf(i));

						addtable(ids[2], n3, 2, "Phòng VIP 2", 600000, "1 ngày");

						cal();
					}
				}
			}
		});

		btnNewButton_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\khachsan3.png"));
		btnNewButton_2.setBounds(390, 11, 180, 140);
		add(btnNewButton_2);

		panel_2 = new JPanel();
		panel_2.setLayout(null);
		panel_2.setBounds(390, 153, 180, 48);
		add(panel_2);

		lblNewLabel_4 = new JLabel(soluongs[2] + "");
		lblNewLabel_4.setToolTipText("");
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_4.setBounds(48, 6, 25, 20);
		panel_2.add(lblNewLabel_4);

		lblNewLabel_5 = new JLabel("Còn lại");
		lblNewLabel_5.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_5.setBounds(10, 9, 46, 14);
		panel_2.add(lblNewLabel_5);

		lblNewLabel_22 = new JLabel("Tầng 2");
		lblNewLabel_22.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_22.setBounds(77, 6, 59, 20);
		panel_2.add(lblNewLabel_22);

		lblNewLabel_23 = new JLabel("Phòng VIP 2");
		lblNewLabel_23.setForeground(new Color(64, 0, 64));
		lblNewLabel_23.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_23.setBounds(91, 28, 89, 20);
		panel_2.add(lblNewLabel_23);

		btnNewButton_3 = new JButton("");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Show confirmation dialog
				int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt phòng?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirmResult == JOptionPane.YES_OPTION) {
					int i;
					try {
						i = Integer.parseInt(lblNewLabel.getText());
					} catch (NumberFormatException ex) {
						// Handle the case where lblNewLabel.getText() is not a valid integer
						JOptionPane.showMessageDialog(null, "Số lượng phòng không hợp lệ.", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
						return; // Exit the method early
					}

					if (i <= 0) {
						JOptionPane.showMessageDialog(null, "Phòng đã hết.");
					} else {
						i--; // Decrement i by 1
						n4++; // Increment n by 1
						lblNewLabel_6.setText(String.valueOf(i));

						addtable(ids[3], n4, 3, "Phòng VIP 1", 400000, "1 ngày");

						cal();
					}
				}
			}
		});

		btnNewButton_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\khachsan4.jpg"));
		btnNewButton_3.setBounds(10, 212, 180, 140);
		add(btnNewButton_3);

		panel_3 = new JPanel();
		panel_3.setLayout(null);
		panel_3.setBounds(10, 354, 180, 48);
		add(panel_3);

		lblNewLabel_6 = new JLabel(soluongs[3] + "");
		lblNewLabel_6.setToolTipText("");
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_6.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_6.setBounds(48, 6, 25, 20);
		panel_3.add(lblNewLabel_6);

		lblNewLabel_7 = new JLabel("Còn lại");
		lblNewLabel_7.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_7.setBounds(10, 9, 46, 14);
		panel_3.add(lblNewLabel_7);

		lblNewLabel_24 = new JLabel("Tầng 3");
		lblNewLabel_24.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_24.setBounds(77, 6, 59, 20);
		panel_3.add(lblNewLabel_24);

		lblNewLabel_25 = new JLabel("Phòng VIP 1");
		lblNewLabel_25.setForeground(new Color(64, 0, 64));
		lblNewLabel_25.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_25.setBounds(91, 28, 89, 20);
		panel_3.add(lblNewLabel_25);

		btnNewButton_4 = new JButton("");
		btnNewButton_4.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\khachsan5.jpg"));
		btnNewButton_4.setBounds(200, 212, 180, 140);
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Show confirmation dialog
				int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt phòng?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirmResult == JOptionPane.YES_OPTION) {
					int i;
					try {
						i = Integer.parseInt(lblNewLabel_8.getText());
					} catch (NumberFormatException ex) {
						// Handle the case where lblNewLabel.getText() is not a valid integer
						JOptionPane.showMessageDialog(null, "Số lượng phòng không hợp lệ.", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
						return; // Exit the method early
					}

					if (i <= 0) {
						JOptionPane.showMessageDialog(null, "Phòng đã hết.");
					} else {
						i--; // Decrement i by 1
						n5++; // Increment n by 1
						lblNewLabel_8.setText(String.valueOf(i));

						addtable(ids[4], n5, 3, "Phòng VIP 2", 600000, "1 ngày");

						cal();
					}
				}
			}
		});

		add(btnNewButton_4);

		panel_4 = new JPanel();
		panel_4.setLayout(null);
		panel_4.setBounds(200, 354, 180, 48);
		add(panel_4);

		lblNewLabel_8 = new JLabel(soluongs[4] + "");
		lblNewLabel_8.setToolTipText("");
		lblNewLabel_8.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_8.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_8.setBounds(48, 6, 25, 20);
		panel_4.add(lblNewLabel_8);

		lblNewLabel_9 = new JLabel("Còn lại");
		lblNewLabel_9.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_9.setBounds(10, 9, 46, 14);
		panel_4.add(lblNewLabel_9);

		lblNewLabel_26 = new JLabel("Tầng 3");
		lblNewLabel_26.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_26.setBounds(77, 6, 59, 20);
		panel_4.add(lblNewLabel_26);

		lblNewLabel_27 = new JLabel("Phòng VIP 2");
		lblNewLabel_27.setForeground(new Color(64, 0, 64));
		lblNewLabel_27.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_27.setBounds(91, 28, 89, 20);
		panel_4.add(lblNewLabel_27);

		btnNewButton_5 = new JButton("");
		btnNewButton_5.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\khachsan6.jpg"));
		btnNewButton_5.setBounds(390, 212, 180, 140);
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Show confirmation dialog
				int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt phòng?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirmResult == JOptionPane.YES_OPTION) {
					int i;
					try {
						i = Integer.parseInt(lblNewLabel_10.getText());
					} catch (NumberFormatException ex) {
						// Handle the case where lblNewLabel.getText() is not a valid integer
						JOptionPane.showMessageDialog(null, "Số lượng phòng không hợp lệ.", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
						return; // Exit the method early
					}

					if (i <= 0) {
						JOptionPane.showMessageDialog(null, "Phòng đã hết.");
					} else {
						i--; // Decrement i by 1
						n6++; // Increment n by 1
						lblNewLabel_10.setText(String.valueOf(i));

						addtable(ids[5], n6, 4, "Phòng VIP 1", 400000, "1 ngày");

						cal();
					}
				}
			}
		});

		add(btnNewButton_5);

		panel_5 = new JPanel();
		panel_5.setLayout(null);
		panel_5.setBounds(390, 354, 180, 48);
		add(panel_5);

		lblNewLabel_10 = new JLabel(soluongs[5] + "");
		lblNewLabel_10.setToolTipText("");
		lblNewLabel_10.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_10.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_10.setBounds(48, 6, 25, 20);
		panel_5.add(lblNewLabel_10);

		lblNewLabel_11 = new JLabel("Còn lại");
		lblNewLabel_11.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_11.setBounds(10, 9, 46, 14);
		panel_5.add(lblNewLabel_11);

		lblNewLabel_28 = new JLabel("Tầng 4");
		lblNewLabel_28.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_28.setBounds(77, 6, 59, 20);
		panel_5.add(lblNewLabel_28);

		lblNewLabel_29 = new JLabel("Phòng VIP 1");
		lblNewLabel_29.setForeground(new Color(64, 0, 64));
		lblNewLabel_29.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_29.setBounds(91, 28, 89, 20);
		panel_5.add(lblNewLabel_29);

		btnNewButton_6 = new JButton("");
		btnNewButton_6.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\khachsan7.jpg"));
		btnNewButton_6.setBounds(10, 413, 180, 140);
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Show confirmation dialog
				int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt phòng?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirmResult == JOptionPane.YES_OPTION) {
					int i;
					try {
						i = Integer.parseInt(lblNewLabel_12.getText());
					} catch (NumberFormatException ex) {
						// Handle the case where lblNewLabel.getText() is not a valid integer
						JOptionPane.showMessageDialog(null, "Số lượng phòng không hợp lệ.", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
						return; // Exit the method early
					}

					if (i <= 0) {
						JOptionPane.showMessageDialog(null, "Phòng đã hết.");
					} else {
						i--; // Decrement i by 1
						n7++; // Increment n by 1
						lblNewLabel_12.setText(String.valueOf(i));

						addtable(ids[6], n7, 4, "Phòng VIP 2", 600000, "1 ngày");

						cal();
					}
				}
			}
		});

		add(btnNewButton_6);

		panel_6 = new JPanel();
		panel_6.setLayout(null);
		panel_6.setBounds(10, 555, 180, 48);
		add(panel_6);

		lblNewLabel_12 = new JLabel(soluongs[6] + "");
		lblNewLabel_12.setToolTipText("");
		lblNewLabel_12.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_12.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_12.setBounds(48, 6, 25, 20);
		panel_6.add(lblNewLabel_12);

		lblNewLabel_13 = new JLabel("Còn lại");
		lblNewLabel_13.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_13.setBounds(10, 9, 46, 14);
		panel_6.add(lblNewLabel_13);

		lblNewLabel_30 = new JLabel("Tầng 4");
		lblNewLabel_30.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_30.setBounds(77, 6, 59, 20);
		panel_6.add(lblNewLabel_30);

		lblNewLabel_31 = new JLabel("Phòng VIP 2");
		lblNewLabel_31.setForeground(new Color(64, 0, 64));
		lblNewLabel_31.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_31.setBounds(91, 28, 89, 20);
		panel_6.add(lblNewLabel_31);

		btnNewButton_7 = new JButton("");
		btnNewButton_7.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\khachsan8.jpg"));
		btnNewButton_7.setBounds(200, 413, 180, 140);
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Show confirmation dialog
				int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt phòng?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirmResult == JOptionPane.YES_OPTION) {
					int i;
					try {
						i = Integer.parseInt(lblNewLabel_14.getText());
					} catch (NumberFormatException ex) {
						// Handle the case where lblNewLabel.getText() is not a valid integer
						JOptionPane.showMessageDialog(null, "Số lượng phòng không hợp lệ.", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
						return; // Exit the method early
					}

					if (i <= 0) {
						JOptionPane.showMessageDialog(null, "Phòng đã hết.");
					} else {
						i--; // Decrement i by 1
						n8++; // Increment n by 1
						lblNewLabel_14.setText(String.valueOf(i));

						addtable(ids[7], n8, 5, "Phòng VIP 1", 400000, "1 ngày");

						cal();
					}
				}
			}
		});

		add(btnNewButton_7);

		panel_7 = new JPanel();
		panel_7.setLayout(null);
		panel_7.setBounds(200, 555, 180, 48);
		add(panel_7);

		lblNewLabel_14 = new JLabel(soluongs[7] + "");
		lblNewLabel_14.setToolTipText("");
		lblNewLabel_14.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_14.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_14.setBounds(48, 6, 25, 20);
		panel_7.add(lblNewLabel_14);

		lblNewLabel_15 = new JLabel("Còn lại");
		lblNewLabel_15.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_15.setBounds(10, 9, 46, 14);
		panel_7.add(lblNewLabel_15);

		lblNewLabel_32 = new JLabel("Tầng 5");
		lblNewLabel_32.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_32.setBounds(77, 6, 59, 20);
		panel_7.add(lblNewLabel_32);

		lblNewLabel_33 = new JLabel("Phòng VIP 1");
		lblNewLabel_33.setForeground(new Color(64, 0, 64));
		lblNewLabel_33.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_33.setBounds(91, 28, 89, 20);
		panel_7.add(lblNewLabel_33);

		btnNewButton_8 = new JButton("");
		btnNewButton_8.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\khachsanjpg.jpg"));
		btnNewButton_8.setBounds(390, 413, 180, 140);
		btnNewButton_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Show confirmation dialog
				int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt phòng?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirmResult == JOptionPane.YES_OPTION) {
					int i;
					try {
						i = Integer.parseInt(lblNewLabel_16.getText());
					} catch (NumberFormatException ex) {
						// Handle the case where lblNewLabel.getText() is not a valid integer
						JOptionPane.showMessageDialog(null, "Số lượng phòng không hợp lệ.", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
						return; // Exit the method early
					}

					if (i <= 0) {
						JOptionPane.showMessageDialog(null, "Phòng đã hết.");
					} else {
						i--; // Decrement i by 1
						n9++; // Increment n by 1
						lblNewLabel_16.setText(String.valueOf(i));

						addtable(ids[8], n9, 5, "Phòng VIP 2", 600000, "1 ngày");

						cal();
					}
				}
			}
		});

		add(btnNewButton_8);

		panel_8 = new JPanel();
		panel_8.setLayout(null);
		panel_8.setBounds(390, 555, 180, 48);
		add(panel_8);

		lblNewLabel_16 = new JLabel(soluongs[8] + "");
		lblNewLabel_16.setToolTipText("");
		lblNewLabel_16.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_16.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_16.setBounds(48, 6, 25, 20);
		panel_8.add(lblNewLabel_16);

		lblNewLabel_17 = new JLabel("Còn lại");
		lblNewLabel_17.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		lblNewLabel_17.setBounds(10, 9, 46, 14);
		panel_8.add(lblNewLabel_17);

		lblNewLabel_34 = new JLabel("Tầng 5");
		lblNewLabel_34.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_34.setBounds(77, 6, 59, 20);
		panel_8.add(lblNewLabel_34);

		lblNewLabel_35 = new JLabel("Phòng VIP 2");
		lblNewLabel_35.setForeground(new Color(64, 0, 64));
		lblNewLabel_35.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_35.setBounds(91, 28, 89, 20);
		panel_8.add(lblNewLabel_35);

		panel_9 = new JPanel();
		panel_9.setBounds(580, 11, 415, 586);
		add(panel_9);
		panel_9.setLayout(null);

		lblNewLabel_36 = new JLabel("LK HOTEL");
		lblNewLabel_36.setBounds(147, 0, 114, 35);
		panel_9.add(lblNewLabel_36);
		lblNewLabel_36.setFont(new Font("UTM Amerika Sans", Font.BOLD, 24));

		lblNewLabel_37 = new JLabel("Xin chào quý khách. Cảm ơn bạn đã sử dụng dịch vụ.");
		lblNewLabel_37.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_37.setBounds(49, 37, 332, 14);
		panel_9.add(lblNewLabel_37);

		JLabel lblNewLabel_40 = new JLabel("Số CCCD:");
		lblNewLabel_40.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_40.setBounds(10, 320, 73, 28);
		panel_9.add(lblNewLabel_40);

		tfCCCD = new JTextField();
		tfCCCD.setBounds(117, 324, 173, 23);
		panel_9.add(tfCCCD);
		tfCCCD.setColumns(10);

		lblNewLabel_41 = new JLabel("Ngày đặt phòng:");
		lblNewLabel_41.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_41.setBounds(10, 363, 109, 23);
		panel_9.add(lblNewLabel_41);
		
		LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String date = currentDate.format(formatter);

		JLabel lblNewLabel_41_1 = new JLabel("Ngày trả phòng:");
		lblNewLabel_41_1.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_41_1.setBounds(10, 413, 109, 23);
		panel_9.add(lblNewLabel_41_1);

		panel_10 = new JPanel();
		panel_10.setBounds(10, 64, 399, 245);
		panel_9.add(panel_10);
		panel_10.setLayout(null);

		table = new JTable();
		table.setDefaultEditor(Object.class, null);
		table.setBackground(Color.WHITE);
		table.setToolTipText("");
		table.setModel(new DefaultTableModel(new Object[][] {}, new String[] { "ID", "Số lượng", "S\u1ED1 T\u1EA7ng",
				"Lo\u1EA1i Ph\u00F2ng", "Gi\u00E1", "Th\u1EDDi gian", "T\u1ED5ng c\u1ED9ng" }));
		table.getColumnModel().getColumn(0).setPreferredWidth(25);
		table.getColumnModel().getColumn(1).setPreferredWidth(60);
		table.getColumnModel().getColumn(2).setPreferredWidth(60);
		table.getColumnModel().getColumn(3).setPreferredWidth(100);
		table.getColumnModel().getColumn(4).setPreferredWidth(60);

		table.setBounds(0, 0, 399, 65);
		panel_10.add(table);

		scrollPane = new JScrollPane(table);
		scrollPane.setBounds(0, -1, 399, 246);
		panel_10.add(scrollPane);

		btnDelete = new JButton("Xóa");
		btnDelete.setForeground(new Color(255, 255, 255));
		btnDelete.setBackground(new Color(0, 64, 128));
		btnDelete.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnDelete.setBounds(178, 545, 105, 28);
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DefaultTableModel dt = (DefaultTableModel) table.getModel();

				int r = Integer.parseInt(dt.getValueAt(table.getSelectedRow(), 0).toString());

				int rw = table.getSelectedRow();
				dt.removeRow(rw);

				System.out.println(r);

				if (r == ids[0]) {
					lblNewLabel.setText(soluongs[0] + "");
				} else if (r == ids[1]) {
					lblNewLabel_2.setText(soluongs[1] + "");
				} else if (r == ids[2]) {
					lblNewLabel_4.setText(soluongs[1] + "");
				} else if (r == ids[3]) {
					lblNewLabel_6.setText(soluongs[1] + "");
				} else if (r == ids[4]) {
					lblNewLabel_8.setText(soluongs[1] + "");
				} else if (r == ids[5]) {
					lblNewLabel_10.setText(soluongs[1] + "");
				} else if (r == ids[6]) {
					lblNewLabel_12.setText(soluongs[1] + "");
				} else if (r == ids[7]) {
					lblNewLabel_14.setText(soluongs[1] + "");
				} else if (r == ids[8]) {
					lblNewLabel_16.setText(soluongs[1] + "");
				} else {
					System.out.println("Over");
				}
			}
		});
		panel_9.add(btnDelete);

		total = new JLabel("00");
		total.setHorizontalAlignment(SwingConstants.CENTER);
		total.setFont(new Font("Times New Roman", Font.BOLD, 14));
		total.setBounds(58, 450, 126, 30);
		panel_9.add(total);

		JLabel lblNewLabel_8_1 = new JLabel("Tổng:");
		lblNewLabel_8_1.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNewLabel_8_1.setBounds(10, 449, 58, 30);
		panel_9.add(lblNewLabel_8_1);

		JLabel lblNewLabel_8_2 = new JLabel("Tiền thừa:");
		lblNewLabel_8_2.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNewLabel_8_2.setBounds(203, 449, 98, 30);
		panel_9.add(lblNewLabel_8_2);

		bals = new JLabel("00");
		bals.setBackground(new Color(0, 128, 255));
		bals.setHorizontalAlignment(SwingConstants.CENTER);
		bals.setFont(new Font("Times New Roman", Font.BOLD, 14));
		bals.setBounds(298, 449, 107, 30);
		panel_9.add(bals);

		JLabel lblNewLabel_8_1_1 = new JLabel("Thanh toán:");
		lblNewLabel_8_1_1.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNewLabel_8_1_1.setBounds(10, 494, 110, 30);
		panel_9.add(lblNewLabel_8_1_1);

		pays = new JTextField();
		pays.setColumns(10);
		pays.setBounds(130, 496, 173, 30);
		panel_9.add(pays);


        JButton btnConfirm = new JButton("Xác nhận");
        btnConfirm.setBackground(new Color(0, 64, 128));
        btnConfirm.setForeground(new Color(255, 255, 255));
        btnConfirm.setFont(new Font("Times New Roman", Font.BOLD, 14));
        btnConfirm.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt hàng?", "Xác nhận",
                        JOptionPane.YES_NO_OPTION);

                if (confirmResult == JOptionPane.YES_OPTION) {
                    double tot;
                    double paid;

                    try {
                        tot = Double.valueOf(total.getText());
                        paid = Double.valueOf(pays.getText());
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Vui lòng nhập đúng định dạng số cho tổng tiền và số tiền đã trả!");
                        return;
                    }

                    double balance = 0.0;
                    String CCCD = tfCCCD.getText();
                    // Kiểm tra số CCCD
                    if (CCCD.isEmpty() || !CCCD.matches("\\d{12}")) {
                        JOptionPane.showMessageDialog(null, "Số CCCD phải gồm đúng 12 chữ số!");
                        return;
                    }

                    if (paid >= tot) {
                        balance = paid - tot;
                        DecimalFormat df = new DecimalFormat("0");
                        bals.setText(df.format(balance));

                        saveToDB(CCCD, ngayDatPhong, ngayTraPhong, tot, paid, balance);
                        clearData();
                    } else {
                        JOptionPane.showMessageDialog(null, "Số tiền của bạn không đủ!");
                        bals.setText("0");
                    }
                }
            }
        });
        btnConfirm.setBounds(304, 544, 101, 31);
        panel_9.add(btnConfirm);
        
        dateChooserDat = new JDateChooser();
        dateChooserDat.setDateFormatString("dd/MM/yyyy");
        dateChooserDat.setBounds(117, 363, 190, 23);
        panel_9.add(dateChooserDat);
        
        dateChooserTra = new JDateChooser();
        dateChooserTra.setDateFormatString("dd/MM/yyyy");
        dateChooserTra.setBounds(117, 413, 190, 23);
        panel_9.add(dateChooserTra);
        
        btnThanhtien = new JButton("Thành tiền");
        btnThanhtien.setBounds(308, 490, 93, 36);
        panel_9.add(btnThanhtien);
        btnThanhtien.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
                
                //Xử lý ngày đặt và ngày trả
                java.util.Date dateDat = dateChooserDat.getDate();
                java.util.Date dateTra = dateChooserTra.getDate();
                
                ngayDatPhong = new java.sql.Date(dateDat.getTime());
                ngayTraPhong = new java.sql.Date(dateTra.getTime());
                
                // Lấy ngày hiện tại
                java.util.Date currentDate = new java.util.Date();

                // Kiểm tra nếu ngày đặt phòng lùi lại so với ngày hiện tại
                if (dateDat.before(currentDate)) {
                    JOptionPane.showMessageDialog(null, "Ngày đặt phòng không được lùi lại so với ngày hiện tại!");
                    return;
                }
                
                if (ngayDatPhong.compareTo(ngayTraPhong) > 0) {
                    JOptionPane.showMessageDialog(null, "Vui lòng chọn đúng ngày trả!");
                    return;
                }
                
                if (ngayDatPhong.compareTo(ngayTraPhong) > 0) {
                	JOptionPane.showMessageDialog(null, "Vui lòng chọn đúng ngày trả!");
                	return;
                }
                
                // Tính số ngày giữa hai ngày
                soNgay = ChronoUnit.DAYS.between(ngayDatPhong.toLocalDate(), ngayTraPhong.toLocalDate());
                
				double tot = Double.valueOf(total.getText());
				double soNgaydouble = (double) soNgay;
				System.out.println("So ngay: "+soNgaydouble);
				total.setText(tot*soNgaydouble+"");
			}
		});
    }

	public void addtable(int id, int sophong, int tang, String loaiphong, int gia, String ngay) {
		DefaultTableModel dt = (DefaultTableModel) table.getModel();

		for (int row = 0; row < table.getRowCount(); row++) {
			if (tang == Integer.parseInt(table.getValueAt(row, 2).toString())
					&& loaiphong.equals(table.getValueAt(row, 3).toString())) {
				dt.removeRow(row);
			}
		}

		Vector v = new Vector();
		v.add(id);
		v.add(sophong);
		v.add(tang);
		v.add(loaiphong);
		v.add(gia);
		v.add(ngay);
		v.add(gia * sophong);

		dt.addRow(v);

	}

	public void cal() {
		int numOfRow = table.getRowCount();
		int tot = 0;
		

		for (int i = 0; i < numOfRow; i++) {

			int value = Integer.valueOf(table.getValueAt(i, 6).toString());

			tot += value;
			
		}
	
		DecimalFormat df = new DecimalFormat("0");
		total.setText(df.format(tot));
	}

    private void clearData() {
        tfCCCD.setText("");
        pays.setText("");
        dateChooserDat.setDate(null);
        dateChooserTra.setDate(null);
        total.setText("00");
        bals.setText("00");
        DefaultTableModel df = (DefaultTableModel) table.getModel();
        df.setRowCount(0);
    }

    private void saveToDB(String CCCD, java.sql.Date ngayDatPhong, java.sql.Date ngayTraPhong, double tot, double paid, double balance) {
        String orderID = NhaHang.genRanOrder();

        String sql = "insert into tblOrderPhong (OrderPhongID, Username, Tongcong, NgayDatPhong, NgayTraPhong, CCCD) " +
                     "values (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = ConnectSQL.cnn.prepareStatement(sql)) {
            ps.setString(1, orderID);
            ps.setString(2, Login.userNameLogin);
            ps.setDouble(3, tot);
            ps.setDate(4, ngayDatPhong);
            ps.setDate(5, ngayTraPhong);
            ps.setString(6, CCCD);

            int s = ps.executeUpdate();

            if (s > 0) {
                DefaultTableModel df = (DefaultTableModel) table.getModel();
                for (int i = 0; i < df.getRowCount(); i++) {
                    int phongId = Integer.parseInt(df.getValueAt(i, 0).toString());
                    int soluong = Integer.parseInt(df.getValueAt(i, 1).toString());

                    // Insert data to OrderPhongDetail
                    String sqlDetail = "insert into tblOrderPhongDetail (ID, PhongID, SoLuong) values (?, ?, ?)";
                    try (PreparedStatement psDetail = ConnectSQL.cnn.prepareStatement(sqlDetail)) {
                        psDetail.setString(1, orderID);
                        psDetail.setInt(2, phongId);
                        psDetail.setInt(3, soluong);
                        psDetail.executeUpdate();
                    }

                    // Load SoLuong of this Room from Khachsan
                    int qtyNow = 0;
                    try (PreparedStatement psQty = ConnectSQL.cnn.prepareStatement("select SoLuong from tblKhachsan where ID = ?")) {
                        psQty.setInt(1, phongId);
                        try (ResultSet rs = psQty.executeQuery()) {
                            if (rs.next()) {
                                qtyNow = rs.getInt("SoLuong");
                            }
                        }
                    }

                    qtyNow -= soluong;

                    // Update SoLuong of room now to Khachsan
                    try (PreparedStatement psKhachsan = ConnectSQL.cnn.prepareStatement("update tblKhachsan set SoLuong = ? where ID = ?")) {
                        psKhachsan.setInt(1, qtyNow);
                        psKhachsan.setInt(2, phongId);
                        psKhachsan.executeUpdate();
                    }
                }

                // Hiển thị thông báo thành công
                JOptionPane.showMessageDialog(null, "Đơn hàng đã được xác nhận!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Có lỗi xảy ra khi lưu đơn hàng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }


	public int[] getIDPhong() throws SQLException {
		ps = ConnectSQL.cnn.prepareStatement("select * from tblKhachsan", ResultSet.TYPE_SCROLL_INSENSITIVE,
				ResultSet.CONCUR_READ_ONLY);
		rs = ps.executeQuery();

		rs.last();
		int rowCount = rs.getRow();
		rs.beforeFirst();
		// Initialize the arrays
		int[] ids = new int[rowCount];

		// Populate the arrays
		int index = 0;
		while (rs.next()) {
			ids[index] = rs.getInt("ID");
			index++;
		}

		return ids;
	}

	public int[] getSoluong() throws SQLException {
		ps = ConnectSQL.cnn.prepareStatement("select * from tblKhachsan", ResultSet.TYPE_SCROLL_INSENSITIVE,
				ResultSet.CONCUR_READ_ONLY);
		rs = ps.executeQuery();

		rs.last();
		int rowCount = rs.getRow();
		rs.beforeFirst();
		// Initialize the arrays
		int[] soluongs = new int[rowCount];

		// Populate the arrays
		int index = 0;
		while (rs.next()) {
			soluongs[index] = rs.getInt("SoLuong");
			index++;
		}

		return soluongs;
	}
}
