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

public class DinhBanCo extends JPanel {
	public static DinhBanCo dinhbanco = new DinhBanCo();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DinhBanCo frame = new DinhBanCo();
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
	public DinhBanCo() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("ĐỈNH BÀN CỜ");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(375, 11, 211, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnnhBnC = new JEditorPane();
		dtrpnnhBnC.setText("     Đỉnh Bàn Cờ nổi tiếng với vẻ đẹp gợi chút cảm giác hoài cổ giữa cuộc sống hiện đại. Từ Đỉnh Bàn Cờ, toàn bộ khung cảnh Đà Nẵng như được quy tụ, tạo cảm giác \nnhư lạc vào chốn bồng lai tiên cảnh."
				+ "\n\n     Đỉnh Bàn Cờ là địa điểm du lịch nổi tiếng thu hút rất nhiều bạn trẻ gần xa. Không chỉ bị ấn tượng bởi sự đơn sơ, giản dị, mộc mạc trong văn hoá địa khu mà truyền thuyết lịch sử về nơi đây còn khiến nhiều người thích thú. Cùng khám phá ngay nào!");
		dtrpnnhBnC.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnnhBnC.setBounds(10, 60, 967, 99);
		add(dtrpnnhBnC);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\banco1.jpg"));
		lblNewLabel.setBounds(10, 170, 355, 160);
		add(lblNewLabel);
		
		JEditorPane dtrpnnhBnC_1 = new JEditorPane();
		dtrpnnhBnC_1.setText("     Đỉnh Bàn Cờ là địa điểm du lịch Đà Nẵng thú vị dành cho các bạn trẻ. Sở dĩ nơi đây có tên như vậy là bởi người dân dựa theo truyền thuyết về hai vị tiên giỏi chơi cờ của nhà trời “đấu đá” mà đã đặt một bức tượng Đế Thích đánh cờ ngồi một mình bên bàn cờ tiên chưa tìm ra lời giải. "
				+ "Và kể từ đó về sau, \nngọn núi này được mang tên gọi như vậy cho tới tận bây giờ."
				+ "\n\n     Đỉnh Bàn Cờ tọa lạc trên bán đảo Sơn Trà trứ danh của Đà Nẵng, cách trung tâm thành phố về \nphía Tây khoảng 9km, thuộc phường Thọ Quang, quận Sơn Trà."
				+ "\n\n     Chính bởi vị trí đẹp nên nơi đây nhanh chóng trở thành địa điểm tuyệt vời ngắm trọn vẹn Đà Nẵng và cũng là nơi ngắm hoàng hôn, bình minh đẹp nhất thành phố biển.");
		dtrpnnhBnC_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnnhBnC_1.setBounds(375, 158, 590, 193);
		add(dtrpnnhBnC_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\banco2.jpg"));
		lblNewLabel_2.setBounds(26, 370, 460, 210);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\banco3.jpg"));
		lblNewLabel_3.setBounds(520, 362, 421, 180);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnThQuangSn = new JEditorPane();
		dtrpnThQuangSn.setText("Thọ Quang, Sơn Trà, Đà Nẵng, Việt Nam");
		dtrpnThQuangSn.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnThQuangSn.setBounds(590, 553, 342, 23);
		add(dtrpnThQuangSn);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(520, 553, 72, 20);
		add(dtrpnaCh);
	}

}
