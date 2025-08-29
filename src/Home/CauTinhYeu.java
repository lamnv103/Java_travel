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

public class CauTinhYeu extends JPanel {
	public static CauTinhYeu cautinhyeu = new CauTinhYeu();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CauTinhYeu frame = new CauTinhYeu();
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
	public CauTinhYeu() {
		setBackground(new Color(255, 255, 255));
//		setBackground(Color.WHITE);
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("CẦU TÌNH YÊU");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(373, 0, 234, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnCuTnhYu = new JEditorPane();
		dtrpnCuTnhYu.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCuTnhYu.setText("   Cầu tình yêu Đà Nẵng nằm ở phía Đông của sông Hàn, đường Trần Hưng Đạo, quận Sơn Trà, thành phố Đà Nẵng. Cây cầu có hình vòng cung, được đi vào hoạt \r\nđộng từ năm 2015. "
				+ "Cầu tình yêu nằm giữa cầu Rồng và cầu sông Hàn, vì vậy đứng từ đây, bạn có thể ngắm nhìn rất nhiều phong cảnh đẹp, nổi tiếng của thành phố. \n"
				+ "\n   Cầu tình yêu ở Đà Nẵng được lấy cảm hứng từ những cây cầu tình yêu nổi tiếng trên thế giới như: Ý, Pháp, Nga, Đức. Đây là nơi minh chứng, ước hẹn cho các đôi lứa, ý nghĩa của ổ khóa tình yêu thể hiện một tình yêu bền chặt, vĩnh cửu. Chính vì vậy, cây cầu là địa điểm du lịch Đà Nẵng phù hợp cho các cặp đôi. ");
		dtrpnCuTnhYu.setBounds(10, 51, 967, 91);
		add(dtrpnCuTnhYu);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\cauty1.jpg"));
		lblNewLabel.setBounds(10, 160, 350, 160);
		add(lblNewLabel);
		
		JEditorPane dtrpnKhaTnhYu = new JEditorPane();
		dtrpnKhaTnhYu.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnKhaTnhYu.setText("   Khóa tình yêu có nguồn gốc từ Ý hoặc Pháp cách đây một thập kỷ, sau đó du nhập đến nhiều \nnước, trong đó có Việt Nam."
				+ " Du khách tới đây có thể tự mang theo ổ khóa hoặc mua tại các điểm bán gần đó.\n"
				+ "\n   Giá ổ khóa cầu tình yêu Đà Nẵng khoảng 70.000 - 250.000 VNĐ/ổ. Mỗi một ổ khóa được đúc \nthành hình trái tim có khắc tên của 2 người, tượng trưng cho tình yêu bền lâu và vĩnh cửu."
				+ " Thông thường, người ta sẽ vứt chìa đi để không ai có thể mở được. "
				+ "\n\n   Đặc biệt, bên cạnh cầu tình yêu có du thuyền Hạnh Phúc - du thuyền lấy cảm hứng từ bộ phim Titanic, bạn có thể thưởng thức những loại đồ uống được chế biến tỉ mỉ và ngắm nhìn vẻ đẹp của cầu sông Hàn, cầu Rồng, cầu Thuận Phước…");
		dtrpnKhaTnhYu.setBounds(361, 145, 568, 193);
		add(dtrpnKhaTnhYu);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\cauty2.jpg"));
		lblNewLabel_2.setBounds(24, 350, 420, 235);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\cauty3.jpg"));
		lblNewLabel_3.setBounds(486, 349, 475, 200);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(517, 562, 72, 20);
		add(dtrpnaCh);
		
		JEditorPane dtrpnTrnHng = new JEditorPane();
		dtrpnTrnHng.setText("Đ. Trần Hưng Đạo, An Hải, Sơn Trà, Đà Nẵng ");
		dtrpnTrnHng.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnTrnHng.setBounds(587, 562, 342, 23);
		add(dtrpnTrnHng);
	}
}
