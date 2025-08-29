package Home;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.border.EmptyBorder;

public class CauRong extends JPanel{
	public static CauRong caurong = new CauRong();
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CauRong frame = new CauRong();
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
	public CauRong() {
		setBackground(Color.WHITE);
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("CẦU RỒNG");
		lblNewLabel_1.setBounds(411, 0, 172, 49);
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		add(lblNewLabel_1);
		
		JEditorPane dtrpnCuRngc = new JEditorPane();
		dtrpnCuRngc.setText("  Cầu Rồng được khởi công xây dựng ngày 19/7/2009, sau gần 4 năm thi công cầu Rồng được khánh thành đưa vào sử dụng ngày 29/3/2013. Cầu Rồng có chiều dài \n666,5 mét, nặng gần 9.000 tấn, 6 làn xe, 5 nhịp, hai làn đường dành cho người đi bộ với tổng vốn đầu tư 1.739 tỷ đồng. Cầu Rồng bắc qua Sông Hàn tại vị trí rất đắc địa, nối sân bay Đà Nẵng với bãi biển tuyệt đẹp.");
		dtrpnCuRngc.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCuRngc.setEditable(false);
		dtrpnCuRngc.setBounds(10, 47, 974, 57);
		add(dtrpnCuRngc);
		
		JLabel lblNewLabel_2 = new JLabel("New label");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\da-nang-thanh-pho-cua-nhung-cay-cau-07.jpg"));
		lblNewLabel_2.setBounds(10, 126, 291, 200);
		add(lblNewLabel_2);
		
		JEditorPane dtrpnCuRngC = new JEditorPane();
		dtrpnCuRngC.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCuRngC.setText("  Cầu Rồng có kiến trúc độc đáo mô phỏng hình con rồng thời Lý mạnh mẽ vươn ra biển, trở thành điểm nhấn quan \r\ntrọng là biểu tượng kiến trúc của thành phố. Nét đặc trưng của cầu dễ phân biệt đó là mô hình hệ thống kết cấu dầm \r\nthép dưới dạng một con rồng bay qua sông Hàn, hướng ra biển. Đây được cho là thiết kế độc đáo chưa từng có trên \r\nthế giới về kết cấu chịu lực là sự kết hợp giữa dầm thép, vòm thép và dầm bê tông. \r\n\n\n  Điểm nổi bật nữa của cầu Rồng là mọi người có thể chiêm ngưỡng rồng phun lửa, phun nước vào mỗi tối thứ 6, \r\nthứ 7, chủ nhật lúc 21h00. Một cảnh tượng rất đẹp mà du khách không nên bỏ qua.");
		dtrpnCuRngC.setBounds(302, 139, 682, 167);
		add(dtrpnCuRngC);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\Screenshot 2024-05-08 123442.png"));
		lblNewLabel_3.setBounds(563, 337, 400, 200);
		add(lblNewLabel_3);
		
		
		JSeparator separator = new JSeparator();
		separator.setBounds(-1, 115, 985, 2);
		add(separator);
		
		JEditorPane dtrpnaChng = new JEditorPane();
		dtrpnaChng.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnaChng.setText("  Đường Nguyễn Văn Linh, Phước Ninh, Đà Nẵng");
		dtrpnaChng.setBounds(648, 560, 315, 23);
		add(dtrpnaChng);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setBounds(586, 560, 72, 20);
		add(dtrpnaCh);
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\caurong1.jpg"));
		lblNewLabel_4.setBounds(20, 337, 513, 250);
		add(lblNewLabel_4);
	}

}
