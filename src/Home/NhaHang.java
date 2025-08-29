package Home;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;

import Login.Login;
import SQL.ConnectSQL;
import Setting.Setting;

import java.awt.Font;
import java.util.Random;
import java.util.Vector;

import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionEvent;

public class NhaHang extends JPanel {
	
	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int LENGTH = 10;
    private static Random random = new Random();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static JTable table;
	private static JTextField pay;
	public DVNhaHang dvnhahang;
	public Home1 home1;
	public CauRong caurong;
	public Setting setting;

	private JButton btnNewButton;

	private JLabel lblNewLabel;

	private JButton btnNewButton_1;

	private JLabel lblNewLabel_1;

	private JButton btnNewButton_2;

	private JLabel lblNewLabel_2;

	private JButton btnNewButton_3;

	private JLabel lblNewLabel_3;

	private JButton btnNewButton_4;

	private JLabel lblNewLabel_4;

	private JButton btnNewButton_5;

	private JLabel lblNewLabel_5;

	private JButton btnNewButton_6;

	private JLabel lblNewLabel_6;

	private JButton btnNewButton_7;

	private JLabel lblNewLabel_7;

	private JButton btnNewButton_7_1;

	private JLabel lblNewLabel_7_1;

	private static JLabel total;

	private static JLabel bal;

	private JLabel lblNewLabel_8_1;
	
	private ConnectSQL conn;
	PreparedStatement ps;
	ResultSet rs;

	public NhaHang(DVNhaHang dvnh) {
		this.dvnhahang = dvnh;
	}

	public NhaHang(Home1 h1) {
		this.home1 = h1;
	}

	public NhaHang() throws SQLException {
		setBackground(new Color(240, 240, 240));
		setBounds(195, 0, 1005, 608);
		setLayout(null);
		
		conn = new ConnectSQL();
		int[] ids = getIDMonan();

		btnNewButton = new JButton("");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int i = Integer.valueOf(lblNewLabel.getText());
				++i;
				lblNewLabel.setText(String.valueOf(i));
				addtable(ids[0], "Phở Bò Huế  	", i, 40000);

				cal();
			}
		});
		btnNewButton.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\phobo.jpg"));
		btnNewButton.setBounds(10, 11, 180, 140);
		add(btnNewButton);

		lblNewLabel = new JLabel("0");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setToolTipText("");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel.setBounds(10, 162, 180, 30);
		add(lblNewLabel);

		btnNewButton_1 = new JButton("");
		btnNewButton_1.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\myquang.jpg"));
		btnNewButton_1.setBounds(200, 11, 180, 140);
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int i = Integer.valueOf(lblNewLabel_1.getText());
				++i;
				lblNewLabel_1.setText(String.valueOf(i));
				addtable(ids[1], "Mỳ Quảng  	", i, 25000);

				cal();
			}
		});
		add(btnNewButton_1);

		lblNewLabel_1 = new JLabel("0");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setLabelFor(this);
		lblNewLabel_1.setBounds(200, 162, 180, 30);
		add(lblNewLabel_1);

		btnNewButton_2 = new JButton("");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int i = Integer.valueOf(lblNewLabel_2.getText());
				++i;
				lblNewLabel_2.setText(String.valueOf(i));
				addtable(ids[2], "Cơm Niêu  	", i, 120000);

				cal();
			}
		});
		btnNewButton_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\Comniu.jpg"));
		btnNewButton_2.setBounds(390, 11, 180, 140);
		add(btnNewButton_2);

		lblNewLabel_2 = new JLabel("0");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_2.setLabelFor(this);
		lblNewLabel_2.setBounds(390, 162, 180, 30);
		add(lblNewLabel_2);

		btnNewButton_3 = new JButton("");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int i = Integer.valueOf(lblNewLabel_3.getText());
				++i;
				lblNewLabel_3.setText(String.valueOf(i));
				addtable(ids[3], "Bánh Xèo  	", i, 30000);

				cal();
			}
		});
		btnNewButton_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\bãnheo.jpg"));
		btnNewButton_3.setBounds(10, 214, 180, 140);
		add(btnNewButton_3);

		lblNewLabel_3 = new JLabel("0");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setBounds(0, 365, 180, 30);
		add(lblNewLabel_3);

		btnNewButton_4 = new JButton("");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int i = Integer.valueOf(lblNewLabel_4.getText());
				++i;
				lblNewLabel_4.setText(String.valueOf(i));
				addtable(ids[4], "Bún Chả Hà Nội  ", i, 60000);

				cal();
			}
		});
		btnNewButton_4.setBackground(new Color(0, 0, 0));
		btnNewButton_4.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\bunHN.jpg"));
		btnNewButton_4.setBounds(200, 214, 180, 140);
		add(btnNewButton_4);

		lblNewLabel_4 = new JLabel("0");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4.setBounds(200, 365, 180, 30);
		add(lblNewLabel_4);

		btnNewButton_5 = new JButton("");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int i = Integer.valueOf(lblNewLabel_5.getText());
				++i;
				lblNewLabel_5.setText(String.valueOf(i));
				addtable(ids[5], "Bánh Ướt  	", i, 35000);

				cal();
			}
		});
		btnNewButton_5.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\banhcuon.jpg"));
		btnNewButton_5.setBounds(390, 214, 180, 140);
		add(btnNewButton_5);

		lblNewLabel_5 = new JLabel("0");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_5.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_5.setBounds(390, 365, 180, 30);
		add(lblNewLabel_5);

		btnNewButton_6 = new JButton("");
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int i = Integer.valueOf(lblNewLabel_6.getText());
				++i;
				lblNewLabel_6.setText(String.valueOf(i));
				addtable(ids[6], "Cháo Lòng  	", i, 40000);
				cal();
			}
		});
		btnNewButton_6.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\chaolong.jpg"));
		btnNewButton_6.setBounds(10, 416, 180, 140);
		add(btnNewButton_6);

		lblNewLabel_6 = new JLabel("0");
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_6.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_6.setBounds(10, 567, 180, 30);
		add(lblNewLabel_6);

		btnNewButton_7 = new JButton("");
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int i = Integer.valueOf(lblNewLabel_7.getText());
				++i;
				lblNewLabel_7.setText(String.valueOf(i));
				addtable(ids[7], "Bánh Trán Cuốn Thịt Heo  ", i, 45000);

				cal();
			}
		});
		btnNewButton_7.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\banhtranthitheo.jpg"));
		btnNewButton_7.setBounds(200, 416, 180, 140);
		add(btnNewButton_7);

		lblNewLabel_7 = new JLabel("0");
		lblNewLabel_7.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_7.setBounds(200, 567, 180, 30);
		add(lblNewLabel_7);

		btnNewButton_7_1 = new JButton("");
		btnNewButton_7_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int i = Integer.valueOf(lblNewLabel_7_1.getText());
				++i;
				lblNewLabel_7_1.setText(String.valueOf(i));
				addtable(ids[8], "Cao Lầu  	", i, 40000);

				cal();
			}
		});
		btnNewButton_7_1.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\caolau.jpg"));
		btnNewButton_7_1.setBounds(390, 416, 180, 140);
		add(btnNewButton_7_1);

		lblNewLabel_7_1 = new JLabel("0");
		lblNewLabel_7_1.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_7_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_7_1.setBounds(390, 567, 180, 30);
		add(lblNewLabel_7_1);

		JPanel panel = new JPanel();
		panel.setBounds(580, 11, 415, 430);
		add(panel);
		panel.setLayout(null);

		// Tạo DefaultTableModel với dữ liệu và tiêu đề cột

		table = new JTable();
		table.setDefaultEditor(Object.class, null);
		table.setBackground(Color.WHITE);
		table.setToolTipText("");
		table.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "ID", "M\u00F3n \u0103n", "S\u1ED1 l\u01B0\u1EE3ng", "Gi\u00E1" }));
		table.getColumnModel().getColumn(0).setPreferredWidth(30);
		table.getColumnModel().getColumn(1).setPreferredWidth(200);
		table.setBounds(0, 0, 415, 427);
		panel.add(table);

		// Để hiển thị bảng với scroll pane (tùy chọn, nhưng nên dùng)
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(0, 0, 413, 431);
		panel.add(scrollPane);

		JButton btnDelete = new JButton("Xóa");
		btnDelete.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnDelete.setForeground(new Color(255, 255, 255));
		btnDelete.setBackground(new Color(0, 64, 128));
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DefaultTableModel dt = (DefaultTableModel) table.getModel();

				String r = dt.getValueAt(table.getSelectedRow(), 0).toString();

				int rw = table.getSelectedRow();
				dt.removeRow(rw);

				System.out.println(r);
				switch (r) {
				case "1":
					lblNewLabel.setText("0");
					break;

				case "2":
					lblNewLabel_1.setText("0");
					break;

				case "3":
					lblNewLabel_2.setText("0");
					break;

				case "4":
					lblNewLabel_3.setText("0");
					break;

				case "5":
					lblNewLabel_4.setText("0");
					break;

				case "6":
					lblNewLabel_5.setText("0");
					break;

				case "7":
					lblNewLabel_6.setText("0");
					break;

				case "8":
					lblNewLabel_7.setText("0");
					break;

				case "9":
					lblNewLabel_7_1.setText("0");
					break;

				default:
					System.out.println("Over");
				}
			}
		});
		btnDelete.setBounds(580, 442, 117, 36);
		add(btnDelete);

		JButton btnCheckout = new JButton("Đặt hàng");
		btnCheckout.setForeground(new Color(255, 255, 255));
		btnCheckout.setBackground(new Color(0, 64, 128));
		btnCheckout.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnCheckout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int confirmResult = JOptionPane.showConfirmDialog(null, "Bạn có chắc muốn đặt hàng?", "Xác nhận",
						JOptionPane.YES_NO_OPTION);
				if (confirmResult == JOptionPane.YES_OPTION) {

					try {
						double tot = Double.valueOf(total.getText());
						double paid = Double.valueOf(pay.getText());
						double balance = 0.0; // Initialize balance
						
						// tính tiền khách thối
						if (paid >= tot) {
							balance = paid - tot;
							DecimalFormat df = new DecimalFormat("0");
							bal.setText(String.valueOf(df.format(balance)));
							
							//Lưu vào cơ sở dữ liệu
							saveToDB();
						} else {
							// Optional: Provide feedback for insufficient payment
							JOptionPane.showMessageDialog(null, "Số Tiền của bạn không đủ!");
							bal.setText("0");
						}
					} catch (NumberFormatException ex) {
						// Handle number format exception if total or pay is not a valid number
						JOptionPane.showMessageDialog(null, "Vui lòng thanh toán hóa đơn");
					}
				}
			}
		});
		btnCheckout.setBounds(707, 442, 117, 36);
		add(btnCheckout);

		JLabel lblNewLabel_8 = new JLabel("Tổng:");
		lblNewLabel_8.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNewLabel_8.setBounds(580, 489, 58, 30);
		add(lblNewLabel_8);

		lblNewLabel_8_1 = new JLabel("Thanh toán:");
		lblNewLabel_8_1.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNewLabel_8_1.setBounds(580, 551, 110, 30);
		add(lblNewLabel_8_1);

		JLabel lblNewLabel_8_2 = new JLabel("Tiền thừa:");
		lblNewLabel_8_2.setFont(new Font("Times New Roman", Font.BOLD, 20));
		lblNewLabel_8_2.setBounds(780, 489, 98, 30);
		add(lblNewLabel_8_2);

		total = new JLabel("00");
		total.setHorizontalAlignment(SwingConstants.CENTER);
		total.setFont(new Font("Times New Roman", Font.BOLD, 14));
		total.setBounds(637, 489, 137, 30);
		add(total);

		bal = new JLabel("00");
		bal.setHorizontalAlignment(SwingConstants.CENTER);
		bal.setFont(new Font("Times New Roman", Font.BOLD, 14));
		bal.setBounds(888, 489, 107, 30);
		add(bal);

		pay = new JTextField();
		pay.setBounds(700, 553, 173, 30);
		add(pay);
		pay.setColumns(10);

		JButton btnBill = new JButton("Hóa Đơn");
		btnBill.setBackground(new Color(0, 64, 128));
		btnBill.setForeground(new Color(255, 255, 255));
		btnBill.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        showOrderDialog();
		       
		        try {
		        	DVNhaHang dvnhahang = new DVNhaHang();
		            dvnhahang.loadData();
		            System.out.println("Data loaded successfully.");
		        } catch (SQLException e1) {
		            e1.printStackTrace();
		            System.out.println("Failed to load data: " + e1.getMessage());
		        }
		    }
		});

		btnBill.setBounds(860, 442, 135, 36);
		add(btnBill);

	}
// lưu dữ liệu vsafo CSDL
    private void saveToDB() {
        String orderID = genRanOrder();
        LocalDate currentDate = LocalDate.now();

        String sql = "INSERT INTO tblOrderMonan (OrderMonanID, Username, Tongcong, NgayDat) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = ConnectSQL.cnn.prepareStatement(sql)) {
            ps.setString(1, orderID);
            ps.setString(2, Login.userNameLogin);
            ps.setString(3, total.getText());
            ps.setDate(4, java.sql.Date.valueOf(currentDate));

            int s = ps.executeUpdate();

            if (s > 0) {
                DefaultTableModel df = (DefaultTableModel) table.getModel();
                for (int i = 0; i < df.getRowCount(); i++) {
                    int monanId = Integer.parseInt(df.getValueAt(i, 0).toString());
                    int soluong = Integer.parseInt(df.getValueAt(i, 2).toString());

                    String sqlDetail = "INSERT INTO tblOrderMonanDetail (ID, MonanID, SoLuong) VALUES (?, ?, ?)";
                    try (PreparedStatement psDetail = ConnectSQL.cnn.prepareStatement(sqlDetail)) {
                        psDetail.setString(1, orderID);
                        psDetail.setInt(2, monanId);
                        psDetail.setInt(3, soluong);
                        psDetail.executeUpdate();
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

	public void addtable(int masp, String ten, int soluong, int gia) {
		DefaultTableModel dt = (DefaultTableModel) table.getModel();

		DecimalFormat df = new DecimalFormat("0");
		float totPrice = gia * Float.valueOf(soluong);

		String TotalPrice = df.format(totPrice);

		for (int row = 0; row < table.getRowCount(); row++) {
			if (ten == table.getValueAt(row, 1)) {

				dt.removeRow(table.convertRowIndexToModel(row));
			}
		}

		Vector v = new Vector();
		v.add(masp);
		v.add(ten);
		v.add(soluong);
		v.add(TotalPrice);

		dt.addRow(v);

	}
// hàm tính tổng tiền
	public void cal() {
		int numOfRow = table.getRowCount();
		float tot = 0.0f;

		for (int i = 0; i < numOfRow; i++) {

			float value = Float.valueOf(table.getValueAt(i, 3).toString());

			tot += value;
		}
		DecimalFormat df = new DecimalFormat("0");
		total.setText(df.format(tot));
	}
	
	private static void showOrderDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Hóa Đơn");

        JTextArea Bill = new JTextArea();
		Bill.setWrapStyleWord(true);
		Bill.setBounds(102, 11, 451, 555);
		
		try {
			Bill.setText("	Địa Chỉ\n");
			Bill.setText(Bill.getText() + "	Trường Đại Học CNTT và TT Việt Hàn \n ");
			Bill.setText(Bill.getText() + "	Ngũ Hành Sơn, Đà Nẳng \n ");
			Bill.setText(Bill.getText() + "	0837580615, \n ");
			Bill.setText(Bill.getText()
					+ "	--------------------------------------------------------------------------------- \n ");
			Bill.setText(Bill.getText() + "	Tên \t\t Số lượng \t Giá " + "\n");
			Bill.setText(Bill.getText()
					+ "	--------------------------------------------------------------------------------- \n ");

			DefaultTableModel df = (DefaultTableModel) table.getModel();

			for (int i = 0; i < table.getRowCount(); i++) {

				String ten = df.getValueAt(i, 1).toString();
				String soluong = df.getValueAt(i, 2).toString();
				String gia = df.getValueAt(i, 3).toString();

				Bill
						.setText(Bill.getText() + "\t" + ten + "\t" + soluong + "\t" + gia + "\n");

			}
			Bill.setText(Bill.getText()
					+ "	--------------------------------------------------------------------------------- \n ");
			Bill.setText(Bill.getText() + "	Tổng tiền  : " + total.getText() + "\n");
			Bill.setText(Bill.getText() + "	Thanh toán : " + pay.getText() + "\n");
			Bill.setText(Bill.getText() + "	Tiền thừa  : " + bal.getText() + "\n");
			Bill.setText(Bill.getText()
					+ "	--------------------------------------------------------------------------------- \n ");
			Bill.setText(Bill.getText() + "	Cảm ơn quý khách ...!" + "\n");
			Bill.setText(Bill.getText()
					+ "	--------------------------------------------------------------------------------- \n ");
			Bill.setText(Bill.getText() + "	Hẹn gặp lại quý khách vào lần sau...!" + "\n");

		} catch (Exception e2) {

		}
        
        // Tạo các thành phần của hóa đơn, ví dụ:
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(Bill);

        JButton closeButton = new JButton("Đóng");
        JButton printButton = new JButton("In");

        // Đảm bảo các nút có kích thước bằng nhau
        Dimension buttonSize = new Dimension(100, 30);
        closeButton.setPreferredSize(buttonSize);
        printButton.setPreferredSize(buttonSize);

        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });
        
        printButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Bill.print();
                } catch (PrinterException e1) {
                    e1.printStackTrace();
                }
            }
        });
        panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        panel.add(closeButton);
        panel.add(printButton);
        
        dialog.setPreferredSize(new Dimension(530, 500));
        
     // Đặt cửa sổ modal
        dialog.setModal(true);


        dialog.getContentPane().add(panel);
        dialog.pack();
        dialog.setLocationRelativeTo(null); // Hiển thị dialog ở giữa màn hình
        dialog.setVisible(true);
    }
	
	public int[] getIDMonan() throws SQLException {
		ps = ConnectSQL.cnn.prepareStatement("select * from tblNhahang", ResultSet.TYPE_SCROLL_INSENSITIVE,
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
	
	public static String genRanOrder() {
		StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = 0; i < LENGTH; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }
        return sb.toString();
    }
}
