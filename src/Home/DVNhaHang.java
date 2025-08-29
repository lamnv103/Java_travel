package Home;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.HeadlessException;

import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Component;

import javax.swing.BoxLayout;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;

import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Vector;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.annotations.CategoryTextAnnotation;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.StackedBarRenderer;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.ui.ApplicationFrame;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.RefineryUtilities;

import Login.Login;
import SQL.ConnectSQL;

public class DVNhaHang extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public NhaHang nhahang;
	private JTable table;

	private ConnectSQL conn;
	PreparedStatement ps;
	ResultSet rs;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DVNhaHang frame = new DVNhaHang();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public DVNhaHang(NhaHang nh) {
		this.nhahang = nh;
	}

	public DVNhaHang() throws SQLException {
		setBackground(new Color(255, 255, 255));
		setBounds(192, 0, 991, 577);
		setLayout(null);
		conn = new ConnectSQL();

		try {
			nhahang = new NhaHang();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		JLabel lblNewLabel = new JLabel("Cảm ơn bạn đã sử dụng dịch vụ");
		lblNewLabel.setForeground(new Color(0, 64, 128));
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 25));
		lblNewLabel.setBounds(317, 11, 340, 49);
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
		table.setSurrendersFocusOnKeystroke(true);
		table.setModel(new DefaultTableModel(new Object[][] {}, new String[] { "ID",
				"Ng\u00E0y \u0111\u1EB7t h\u00E0ng", "T\u1ED5ng ti\u1EC1n", "Xem chi ti\u1EBFt" }));
		table.getColumnModel().getColumn(0).setPreferredWidth(20);
		table.getColumnModel().getColumn(1).setPreferredWidth(150);
		table.getColumn("Xem chi ti\u1EBFt").setCellRenderer(new ButtonRendererRestaurant());
		table.getColumn("Xem chi ti\u1EBFt").setCellEditor(new ButtonEditorRestaurant(new JCheckBox(), table));
		panel.add(table);

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(0, 0, 971, 470);
		panel.add(scrollPane);
		
		JButton thongke = new JButton("Thống Kê");
		thongke.setBounds(788, 11, 122, 37);
		add(thongke);

		thongke.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        try {
		            showStatisticsChart();
		        } catch (SQLException ex) {
		            ex.printStackTrace();
		        }
		    }
		});
}
	
	private HashMap<String, Double> getStatisticsData() throws SQLException {
	    HashMap<String, Double> statistics = new HashMap<>();

	    String query = "SELECT FORMAT(o.NgayDat, 'yyyy-MM') AS Thang, SUM(d.Soluong * n.Gia) AS Total " +
	                   "FROM tblOrderMonan o " +
	                   "JOIN tblOrderMonanDetail d ON o.OrderMonanID = d.ID " +
	                   "JOIN tblNhahang n ON d.MonanID = n.ID " +
	                   "GROUP BY FORMAT(o.NgayDat, 'yyyy-MM') " +
	                   "ORDER BY Thang DESC";

	    PreparedStatement ps = ConnectSQL.cnn.prepareStatement(query);
	    ResultSet rs = ps.executeQuery();

	    while (rs.next()) {
	        String month = rs.getString("Thang");
	        double total = rs.getDouble("Total");
	        statistics.put(month, total);
	    }

	    rs.close();
	    ps.close();
	    return statistics;
	}


	public void showStatisticsChart() throws SQLException {
	    HashMap<String, Double> data = getStatisticsData();

	    // Tạo dataset cho biểu đồ cột
	    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
	    for (String month : data.keySet()) {
	        dataset.addValue(data.get(month), "", month);
	    }

	    // Tạo biểu đồ cột
	    JFreeChart barChart = ChartFactory.createBarChart(
	        "Thống kê doanh thu theo tháng", // Tiêu đề
	        "",                         // Nhãn trục x
	        "Doanh Thu",                              // Nhãn trục y
	        dataset
	    );

	    // Xóa logo JFreeChart (nút đỏ)
	    if (barChart.getSubtitleCount() > 0) {
	        barChart.removeSubtitle(barChart.getSubtitle(0));
	    }

	    // Hiển thị biểu đồ
	    ChartPanel chartPanel = new ChartPanel(barChart);
	    JFrame chartFrame = new JFrame("Thống kê doanh thu theo tháng");
	    chartFrame.setSize(800, 500);
	    chartFrame.add(chartPanel);
	    chartFrame.setVisible(true);
	}

	
	private Color getColorForCategory(String category) {
	    switch (category) {
	        case "Khai vị": return Color.BLUE;
	        case "Món chính": return Color.GREEN;
	        case "Tráng miệng": return Color.RED;
	        default: return Color.GRAY; // Màu mặc định cho các loại khác
	    }
	}


	public void loadData() throws SQLException {
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			// Chuẩn bị câu lệnh SQL
			ps = ConnectSQL.cnn.prepareStatement("SELECT * FROM tblOrderMonan");
			rs = ps.executeQuery();

			// Xóa dữ liệu cũ từ mô hình bảng
			DefaultTableModel dt = (DefaultTableModel) table.getModel();
			dt.setRowCount(0);

			while (rs.next()) {
				if (Login.userNameLogin.equals(rs.getString("Username"))) {
					String id = rs.getString("OrderMonanID");
					String date = rs.getString("NgayDat");
					int total = rs.getInt("Tongcong");

					// Thêm dữ liệu vào bảng
					addTable(id, total, date, "Xem chi tiết");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw e;
		} finally {
			// Đóng các kết nối và tài nguyên
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (ps != null) {
				try {
					ps.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}

	// Phương thức thêm dữ liệu vào bảng
	public void addTable(String id, int tongtien, String ngaydathang, String xem) {
		DefaultTableModel dt = (DefaultTableModel) table.getModel();

		Vector<String> v = new Vector<>();
		v.add(id);
		v.add(ngaydathang);
		v.add(String.valueOf(tongtien));
		v.add(xem);

		dt.addRow(v);
	}
}

//Custom ButtonRenderer class
class ButtonRendererRestaurant extends JButton implements TableCellRenderer {
	public ButtonRendererRestaurant() {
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
class ButtonEditorRestaurant extends DefaultCellEditor {
	protected JButton button;
	private String label;
	private boolean isPushed;
	private JTable table;
	private ConnectSQL conn;
	PreparedStatement ps;
	ResultSet rs;


	public ButtonEditorRestaurant(JCheckBox checkBox, JTable table) {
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
	public Component getTableCellEditorComponent(JTable table, Object value,
	        boolean isSelected, int row, int column) {
	    label = (value == null) ? "" : value.toString();
	    button.setText(label);
	    isPushed = true;

	    button.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            if (isPushed) {
	                String orderId = table.getValueAt(row, 0).toString();
	                showOrderDetails(orderId);
	            }
	            fireEditingStopped();
	        }
	    });

	    return button;
	}
	private void showOrderDetails(String orderId) {
	    try {
	        conn = new ConnectSQL();
	        String sql = "SELECT n.TenMon, d.Soluong, n.Gia, (d.Soluong * n.Gia) as ThanhTien "
	                   + "FROM tblOrderMonanDetail d "
	                   + "JOIN tblNhahang n ON d.MonanID = n.ID "
	                   + "WHERE d.ID = ?";
	        ps = conn.cnn.prepareStatement(sql);
	        ps.setString(1, orderId);
	        rs = ps.executeQuery();

	        StringBuilder details = new StringBuilder("Chi tiết đơn hàng " + orderId + ":\n\n");
	        while (rs.next()) {
	            details.append("Món: ").append(rs.getString("TenMon"))
	                   .append(", SL: ").append(rs.getInt("Soluong"))
	                   .append(", Giá: ").append(rs.getDouble("Gia"))
	                   .append(", Thành tiền: ").append(rs.getDouble("ThanhTien"))
	                   .append("\n");
	        }

	        JOptionPane.showMessageDialog(null, details.toString(), "Chi tiết đơn hàng", JOptionPane.INFORMATION_MESSAGE);
	    } catch (SQLException ex) {
	        ex.printStackTrace();
	    }
	}


	@Override
	public Object getCellEditorValue() {
		if (isPushed) {
			// Show the order details dialog with details of the selected row
			int row = table.getSelectedRow();
			String orderId = table.getValueAt(row, 0).toString();
			String orderDate = table.getValueAt(row, 1).toString();
			String orderTotal = table.getValueAt(row, 2).toString();
			try {
				JOptionPane.showMessageDialog(button, createOrderDetailsPanel(orderId, orderDate, orderTotal),
						"Order Details", JOptionPane.INFORMATION_MESSAGE);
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

	private JPanel createOrderDetailsPanel(String orderId, String orderDate, String orderTotal) throws SQLException {
		// Example panel with order details, replace with actual details
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.add(new JLabel("Order ID: " + orderId));
		panel.add(new JLabel("Date: " + orderDate));
		panel.add(new JLabel("Total: " + orderTotal));

		// Chuẩn bị câu lệnh SQL
		ps = ConnectSQL.cnn.prepareStatement("SELECT TenMon, Soluong, Username\r\n"
				+ "FROM tblOrderMonanDetail\r\n"
				+ "inner join tblNhahang\r\n"
				+ "on tblOrderMonanDetail.MonanID = tblNhahang.ID\r\n"
				+ "inner join tblOrderMonan\r\n"
				+ "on tblOrderMonanDetail.ID = tblOrderMonan.OrderMonanID\r\n"
				+ "where OrderMonanID = '"+ orderId +"'");
		rs = ps.executeQuery();
		
		while (rs.next()) {
			if (Login.userNameLogin.equals(rs.getString("Username"))) {
				String tenMon = rs.getString("TenMon");
				int soLuong = rs.getInt("Soluong");
				
				panel.add(new JLabel("Tên món: " + tenMon +"\t    No: " + soLuong));
			}
		}

		// Add more details as needed
		return panel;
	}


}
