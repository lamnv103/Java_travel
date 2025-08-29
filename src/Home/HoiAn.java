package Home;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JEditorPane;
import java.awt.Font;
import javax.swing.JSeparator;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.ImageIcon;

public class HoiAn extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					HoiAn frame = new HoiAn();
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
	public HoiAn() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JEditorPane dtrpnCngVinSui_1 = new JEditorPane();
		dtrpnCngVinSui_1.setText("     Phố cổ Hội An ở đâu? Phố cổ Hội An có diện tích khoảng 5km², thuộc địa phận phường Minh An. Phố cổ cách trung tâm thành phố Đà Nẵng khoảng 30km về phía Đông Nam nên du khách có thể dễ dàng kết hợp du lịch phố cổ Hội An - Đà Nẵng.Phố cổ Hội An nằm trên các trục đường chính sát với bờ sông như đường Trần Hưng Đạo, Bạch Đằng, Lê Lợi, Nguyễn Thái Học, Trần Phú, Phan Châu Trinh…\r\n     Khi bạn đã biết Hội An ở đâu và đến với phố cổ này, bạn sẽ dễ dàng bắt gặp nhiều công trình lịch sử với kiến \ntrúc cổ điển, pha trộn nhiều nét văn hóa như Hội quán của người Phúc Kiến, Triều Châu, Quảng Đông; Nhà thờ \ntộc Trần, nhà thờ tộc Trương; Chùa Cầu…\r\n   Hội An là địa điểm du lịch nổi tiếng với vẻ đẹp trầm mặc, cổ kính. Cùng tìm hiểu Hội An ở đâu, có gì chơi và tất tần tật kinh nghiệm khám phá hữu ích trong bài viết sau.");
		dtrpnCngVinSui_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCngVinSui_1.setBounds(320, 170, 657, 167);
		add(dtrpnCngVinSui_1);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 168, 967, 2);
		add(separator);
		
		JEditorPane dtrpnBNL = new JEditorPane();
		dtrpnBNL.setText("         Hội An ở đâu? Thành phố Hội An có diện tích khoảng 61,71 km², trực thuộc tỉnh Quảng Nam. Ngày 21/01/2008, Hội An được thành lập với 13 đơn vị hành chính. "
				+ "Trong đó, có 9 phường là: Thanh Hà, Cẩm Châu, Cẩm An, Cửa Đại, Minh An, Cẩm Nam, Tân An, Sơn Phong, Cẩm Phô và 4 xã: Cẩm Thanh, Cẩm Kim, Cẩm Hà, xã đảo Tân Hiệp – Cù Lao Chàm.\n"
				+ "       Hội An nằm ở vùng hạ lưu ngã 3 sông Thu Bồn, cách thành phố Đà Nẵng 30km về phía Đông Nam và cách thành phố Tam Kỳ 50km về phía Đông Bắc. Hội An là một thành phố có cả biển và đảo nên sở hữu cảnh quan thiên nhiên phong phú, mang đến tiềm năng lớn để phát triển du lịch, kinh tế.");
		dtrpnBNL.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBNL.setEditable(false);
		dtrpnBNL.setBounds(10, 57, 967, 91);
		add(dtrpnBNL);
		
		JLabel lblNewLabel_1 = new JLabel("PHỔ CỔ HỘI AN");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(377, 11, 244, 49);
		add(lblNewLabel_1);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\hoian1.jpg"));
		lblNewLabel.setBounds(10, 168, 300, 155);
		add(lblNewLabel);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 348, 967, 2);
		add(separator_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\hoian2.jpg"));
		lblNewLabel_2.setBounds(10, 375, 435, 222);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\hoian3.jpg"));
		lblNewLabel_3.setBounds(494, 378, 470, 190);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(529, 579, 72, 20);
		add(dtrpnaCh);
		
		JEditorPane dtrpnHighwaygHo = new JEditorPane();
		dtrpnHighwaygHo.setText("Phổ cổ Hội An, Cẩm Châu, Tp. Hội An, Quảng Nam, Việt Nam");
		dtrpnHighwaygHo.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnHighwaygHo.setBounds(597, 579, 367, 23);
		add(dtrpnHighwaygHo);
	}

}
