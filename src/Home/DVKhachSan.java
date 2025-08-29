package Home;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import javax.swing.BoxLayout;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

import Login.Login;
import SQL.ConnectSQL;

public class DVKhachSan extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private KhachSan khachsan;
	private JTable table;

	private ConnectSQL conn;
	PreparedStatement ps, psDetail, psUpdatePhong, psUpdatePhongKhachsan;
	ResultSet rs, rsDetail, rsUpdatePhong, rsUpdatePhongKhachsan;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DVKhachSan frame = new DVKhachSan();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 * 
	 * @throws SQLException
	 */
	public DVKhachSan() throws SQLException {
		setBackground(new Color(255, 255, 255));
		setBounds(192, 0, 991, 577);
		setLayout(null);

		conn = new ConnectSQL();

		try {
			khachsan = new KhachSan();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		JLabel lblNewLabel = new JLabel("Cảm ơn bạn đã sử dụng dịch vụ");
		lblNewLabel.setForeground(new Color(0, 64, 128));
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 25));
		lblNewLabel.setBounds(316, 11, 349, 49);
		add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("Chúng tôi xin cảm ơn!");
		lblNewLabel_1.setForeground(new Color(0, 64, 128));
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblNewLabel_1.setBounds(372, 54, 243, 31);
		add(lblNewLabel_1);

		JPanel panel = new JPanel();
		panel.setBounds(10, 96, 971, 470);
		add(panel);
		panel.setLayout(null);

		table = new JTable();
		table.setModel(
				new DefaultTableModel(new Object[][] {}, new String[] { "ID", "Ng\u00E0y \u0111\u1EB7t h\u00E0ng",
						"Ng\u00E0y tr\u1EA3 h\u00E0ng", "CCCD", "T\u1ED5ng ti\u1EC1n", "Xem chi ti\u1EBFt" }));
		table.getColumnModel().getColumn(0).setPreferredWidth(20);
		table.getColumnModel().getColumn(1).setPreferredWidth(30);
		table.getColumnModel().getColumn(4).setPreferredWidth(115);
		table.getColumn("Xem chi ti\u1EBFt").setCellRenderer(new ButtonRendererHotel());
		table.getColumn("Xem chi ti\u1EBFt").setCellEditor(new ButtonEditorHotel(new JCheckBox(), table));
		panel.add(table);

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(0, 0, 971, 470);
		panel.add(scrollPane);

		JButton btnNewButton = new JButton("Hủy đặt");
		btnNewButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		    	  int response = JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn hủy đặt?", "Xác nhận", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
			      if (response == JOptionPane.YES_OPTION) {
			        DefaultTableModel dt = (DefaultTableModel) table.getModel();
	
			        String id = dt.getValueAt(table.getSelectedRow(), 0).toString();
	
			        int rw = table.getSelectedRow();
			        dt.removeRow(rw);
			        
			        //Update lại số lượng phòng còn trống
			        try {
			            PreparedStatement psUpdatePhong = ConnectSQL.cnn.prepareStatement(
			                "SELECT tblOrderPhongDetail.Soluong, tblOrderPhongDetail.PhongID " +
			                "FROM tblOrderPhongDetail " +
			                "INNER JOIN tblOrderPhong ON tblOrderPhongDetail.ID = tblOrderPhong.OrderPhongID " +
			                "WHERE tblOrderPhong.OrderPhongID = ?");
			            psUpdatePhong.setString(1, id);
			            ResultSet rsUpdatePhong = psUpdatePhong.executeQuery();
			            
			            while (rsUpdatePhong.next()) {
			                int idPhong = rsUpdatePhong.getInt("PhongID");
			                int soLuong = rsUpdatePhong.getInt("Soluong");
			                
			                PreparedStatement psUpdatePhongKhachsan = ConnectSQL.cnn.prepareStatement(
			                    "UPDATE tblKhachsan " +
			                    "SET SoLuong = SoLuong + ? " +
			                    "WHERE ID = ?");
			                psUpdatePhongKhachsan.setInt(1, soLuong);
			                psUpdatePhongKhachsan.setInt(2, idPhong);
			                psUpdatePhongKhachsan.executeUpdate();
			            }
			        } catch (SQLException e1) {
			            e1.printStackTrace();
			        }
			        
			        // Xóa bản ghi trong bảng tblOrderPhong
			        try {
			            PreparedStatement ps = ConnectSQL.cnn.prepareStatement(
			                "DELETE FROM tblOrderPhong WHERE OrderPhongID = ?");
			            ps.setString(1, id);
			            ps.executeUpdate();
			        } catch (SQLException e1) {
			            e1.printStackTrace();
			        }
			        
			        // Xóa bản ghi trong bảng tblOrderPhongDetail
			        try {
			            PreparedStatement psDetail = ConnectSQL.cnn.prepareStatement(
			                "DELETE FROM tblOrderPhongDetail WHERE ID = ?");
			            psDetail.setString(1, id);
			            psDetail.executeUpdate();
	
			            JOptionPane.showMessageDialog(null, "Đơn hàng đã được hủy!", "Hủy", JOptionPane.INFORMATION_MESSAGE);
			        } catch (SQLException e1) {
			            e1.printStackTrace();
			        }
			      }
		    }
		});
		btnNewButton.setBackground(new Color(0, 64, 128));
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton.setBounds(856, 54, 125, 31);
		add(btnNewButton);


		loadData();
	}

	public void loadData() throws SQLException {
		DefaultTableModel dt = (DefaultTableModel) table.getModel();
		dt.setRowCount(0); // Xóa dữ liệu cũ từ bảng trước khi thêm dữ liệu mới

		ps = ConnectSQL.cnn.prepareStatement("SELECT * FROM tblOrderPhong");
		rs = ps.executeQuery();

		while (rs.next()) {
			if (Login.userNameLogin.equals(rs.getString("Username"))) {
				String id = rs.getString("OrderPhongID");
				String ngaydat = rs.getString("NgayDatPhong");
				String ngaytra = rs.getString("NgayTraPhong");
				String CCCD = rs.getString("CCCD");
				int total = rs.getInt("Tongcong");

				addTable(id, ngaydat, ngaytra, CCCD, total, "Xem chi tiết");
			}
		}
	}

	public void addTable(String id, String ngaydat, String ngaytra, String CCCD, int tongtien, String xem) {
		DefaultTableModel dt = (DefaultTableModel) table.getModel();

		Vector<String> v = new Vector<>();
		v.add(id);
		v.add(ngaydat);
		v.add(ngaytra);
		v.add(CCCD);
		v.add(String.valueOf(tongtien));
		v.add(xem);

		dt.addRow(v);
	}
}

//Custom ButtonRenderer class
class ButtonRendererHotel extends JButton implements TableCellRenderer {
	public ButtonRendererHotel() {
		setOpaque(true);
	}

	@Override
	public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
			int row, int column) {
		setText((value == null) ? "" : value.toString());
		return this;
	}
}

//Custom ButtonEditor class
class ButtonEditorHotel extends DefaultCellEditor {
	protected JButton button;
	private String label;
	private boolean isPushed;
	private JTable table;
	private ConnectSQL conn;
	PreparedStatement ps;
	ResultSet rs;

	public ButtonEditorHotel(JCheckBox checkBox, JTable table) {
		super(checkBox);
		this.table = table;
		conn = new ConnectSQL();
		button = new JButton();
		button.setOpaque(true);
		button.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				fireEditingStopped();
			}
		});
	}

	@Override
	public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
		label = (value == null) ? "" : value.toString();
		button.setText(label);
		isPushed = true;
		return button;
	}

	@Override
	public Object getCellEditorValue() {
		if (isPushed) {
			// Show the order details dialog with details of the selected row
			int row = table.getSelectedRow();
			String orderId = table.getValueAt(row, 0).toString();
			String orderDateDat = table.getValueAt(row, 1).toString();
			String orderDateTra = table.getValueAt(row, 2).toString();
			String orderTotal = table.getValueAt(row, 4).toString();
			try {
				JOptionPane.showMessageDialog(button,
						createOrderDetailsPanel(orderId, orderDateDat, orderDateTra, orderTotal), "Order Details",
						JOptionPane.INFORMATION_MESSAGE);
			} catch (HeadlessException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		isPushed = false;
		return label;
	}

	@Override
	public boolean stopCellEditing() {
		isPushed = false;
		return super.stopCellEditing();
	}

	@Override
	protected void fireEditingStopped() {
		super.fireEditingStopped();
	}

	private JPanel createOrderDetailsPanel(String orderId, String orderDateDat, String orderDateTra, String orderTotal)
			throws SQLException {
		// Example panel with order details, replace with actual details
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.add(new JLabel("Order ID: " + orderId));
		panel.add(new JLabel("Ngày đặt: " + orderDateDat));
		panel.add(new JLabel("Ngày trả: " + orderDateTra));
		panel.add(new JLabel("Tổng cộng: " + orderTotal));

		// Chuẩn bị câu lệnh SQL
		ps = ConnectSQL.cnn.prepareStatement("SELECT LoaiPhong, Tang, Username\r\n" + "FROM tblOrderPhongDetail\r\n"
				+ "inner join tblKhachsan\r\n" + "on tblOrderPhongDetail.PhongID = tblKhachsan.ID\r\n"
				+ "inner join tblOrderPhong\r\n" + "on tblOrderPhongDetail.ID = tblOrderPhong.OrderPhongID"
				+ " where OrderPhongID = '" + orderId + "'");
		rs = ps.executeQuery();

		while (rs.next()) {
			if (Login.userNameLogin.equals(rs.getString("Username"))) {
				String loaiPhong = rs.getString("LoaiPhong");
				String tang = rs.getString("Tang");

				panel.add(new JLabel("Loại phòng: " + loaiPhong + "\t    Tầng: " + tang));
			}
		}

		// Add more details as needed
		return panel;
	}
}
