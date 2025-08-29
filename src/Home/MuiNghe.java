package Home;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JEditorPane;
import javax.swing.ImageIcon;
import javax.swing.JSeparator;

public class MuiNghe extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MuiNghe frame = new MuiNghe();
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
	public MuiNghe() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Mũi Nghê");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(396, 11, 172, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnMiNgh = new JEditorPane();
		dtrpnMiNgh.setText("     Mũi Nghê Đà Nẵng là điểm đón bình minh đẹp bậc nhất Đà thành. Cùng bỏ túi bí kíp vui chơi khi ghé đến địa điểm du lịch cực hot này trong bài viết dưới đây nhé!"
				+ "\n     Du lịch Đà Nẵng hội tụ nhiều địa điểm tham quan đẹp hấp dẫn và Mũi Nghê Đà Nẵng là một địa danh thú vị bạn không thể bỏ qua trong hành trình khám phá các \ndanh lam thắng cảnh của thành phố biển xinh đẹp. "
				+ "Ở đây, bạn có thể đắm mình trong khung cảnh lãng mạn và háo hức khi đón bình minh xuất hiện.");
		dtrpnMiNgh.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnMiNgh.setEditable(false);
		dtrpnMiNgh.setBounds(10, 67, 967, 57);
		add(dtrpnMiNgh);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\muighe1.jpg"));
		lblNewLabel.setBounds(36, 148, 260, 170);
		add(lblNewLabel);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(20, 135, 957, 2);
		add(separator);
		
		JEditorPane dtrpnMiNgh_1 = new JEditorPane();
		dtrpnMiNgh_1.setText("     Mũi Nghê Đà Nẵng nổi tiếng là điểm đón bình minh đẹp và lý tưởng nhất du khách không nên bỏ lỡ khi tham quan Đà Nẵng."
				+ " Nơi đây cũng có khung cảnh thiên nhiên rất đẹp nên luôn thu hút đông đảo du khách đến check-in mỗi ngày.\n"
				+ "\n    Trải nghiệm đến Mũi Nghê Thọ Quang Đà Nẵng từ sáng sớm tinh mơ, ngắm nhìn ánh bình minh đầu tiên trên thành phố xuất hiện vô cùng thú vị. "
				+ "Đó là khi một khung cảnh tuyệt diệu với hình ảnh mặt nước biển lấp lánh, biến đổi màu \nsắc linh hoạt theo ánh nắng mặt trời sẽ xuất hiện trong tầm mắt bạn.\n"
				+ "\n     Hồ nước tự nhiên xanh ngắt ở Mũi Nghê cũng là một trong những điều thu hút du khách bậc nhất. Hồ nước tựa \nnhư một hồ bơi thiên nhiên ngay giữa biển, được bao quanh bởi đá. "
				+ "Hồ nước xanh nổi bật giữa khung cảnh thiên nhiên dài rộng của Mũi Nghê, là địa điểm lý tưởng để bạn vui chơi, tắm biển, câu cá cùng bạn bè, người thân.");
		dtrpnMiNgh_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnMiNgh_1.setBounds(295, 135, 682, 203);
		add(dtrpnMiNgh_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\muighe2.jpg"));
		lblNewLabel_2.setBounds(10, 362, 445, 235);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\muighe3.jpg"));
		lblNewLabel_3.setBounds(498, 362, 445, 185);
		add(lblNewLabel_3);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 349, 967, 2);
		add(separator_1);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(508, 556, 62, 20);
		add(dtrpnaCh);
		
		JEditorPane dtrpnThQuangSn = new JEditorPane();
		dtrpnThQuangSn.setText("Thọ Quang, Sơn Trà, Đà Nẵng, Việt Nam");
		dtrpnThQuangSn.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnThQuangSn.setBounds(580, 558, 315, 23);
		add(dtrpnThQuangSn);
	}
}
