package Home;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JEditorPane;
import javax.swing.ImageIcon;

public class CauNguyenVanTroi extends JPanel {
	public static CauNguyenVanTroi caunvt = new CauNguyenVanTroi();
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CauNguyenVanTroi frame = new CauNguyenVanTroi();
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
	public CauNguyenVanTroi() {
		setBackground(new Color(255, 255, 255));
//		setBackground(Color.WHITE);
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("CẦU NGUYỄN VĂN TRỖI");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(299, 0, 363, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnCuNguynVn = new JEditorPane();
		dtrpnCuNguynVn.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCuNguynVn.setText("   Cầu Nguyễn Văn Trỗi cũ mang tên Jean de Lattre de Tassigny - một vị tướng người Pháp. Tới sau năm 1975, cầu mới được đặt theo tên người anh hùng trong cuộc \nkháng chiến chống Mỹ cứu nước của dân tộc - Nguyễn Văn Trỗi."
				+ "\n   Là cây cầu lâu đời nhất bắc qua sông Hàn, cầu Nguyễn Văn Trỗi ở Đà Nẵng gắn liền với những thăng trầm lịch sử và công cuộc đổi mới vươn lên của thành phố. Cây cầu đã chứng kiến nhịp sống mưu sinh của bao thế hệ người dân Đà Nẵng sau ngày thống nhất đất nước cũng như quá trình Đà Nẵng vươn lên trở thành điểm đến du"
				+ " \nlịch năng động hiện đại hàng đầu cả nước, dang tay chào đón du khách trong nước và bạn bè quốc tế.");
		dtrpnCuNguynVn.setBounds(10, 52, 967, 99);
		add(dtrpnCuNguynVn);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\nvt1.jpg"));
		lblNewLabel.setBounds(20, 162, 342, 165);
		add(lblNewLabel);
		
		JEditorPane dtrpnTheoThiGian = new JEditorPane();
		dtrpnTheoThiGian.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnTheoThiGian.setText("      Theo thời gian và cùng với sự xuất hiện của những cây cầu hiện đại hơn bắc ngang sông Hàn, cầu \nNguyễn Văn Trỗi Đà Nẵng không còn phục vụ cho quá trình giao thông vận tải, thương mại, dịch vụ \ncủa thành phố."
				+ " Ngày 29/3/2013, cầu Nguyễn Văn Trỗi Đà Nẵng chính thức ngừng lưu thông xe cộ và chuyển sang làm cầu đi bộ. \n"
				+ "\n   Ngày nay, cầu Nguyễn Văn Trỗi đã trở thành địa điểm du lịch Đà Nẵng thu hút nhiều bạn trẻ, khách du lịch, nhiếp ảnh gia lên cầu ngắm cảnh và chụp những bức ảnh vô cùng lãng mạn."
				+ "\n\n   Du lịch Đà Nẵng, du khách không chỉ được hòa mình vào không gian tuyệt đẹp của các bãi biển đã làm nên “thương hiệu” của thành phố biển năng động mà còn có thể chiêm ngưỡng những cây cầu nối đôi bờ sông Hàn nhộn nhịp, trong đó có cầu Nguyễn Văn Trỗi Đà Nẵng.");
		dtrpnTheoThiGian.setBounds(365, 152, 590, 193);
		add(dtrpnTheoThiGian);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\nvt2.jpg"));
		lblNewLabel_2.setBounds(20, 356, 426, 225);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\nvt3.png"));
		lblNewLabel_3.setBounds(508, 356, 432, 193);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(518, 557, 72, 20);
		add(dtrpnaCh);
		
		JEditorPane dtrpnNguynVnTri = new JEditorPane();
		dtrpnNguynVnTri.setText("Nguyễn Văn Trỗi Bridge, Bắc Mỹ Phú, Sơn Trà, Đà Nẵng");
		dtrpnNguynVnTri.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnNguynVnTri.setBounds(588, 557, 342, 23);
		add(dtrpnNguynVnTri);
	}
}
