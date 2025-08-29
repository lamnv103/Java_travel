package Home;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JEditorPane;
import javax.swing.ImageIcon;

public class BienMyKhe extends JPanel {
	public static BienMyKhe bienmykhe = new BienMyKhe();
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BienMyKhe frame = new BienMyKhe();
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
	public BienMyKhe() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("BIỂN MỸ KHÊ");
		lblNewLabel_1.setBounds(390, 5, 207, 40);
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		add(lblNewLabel_1);
		
		JEditorPane dtrpnBiBinM = new JEditorPane();
		dtrpnBiBinM.setText("      Bãi biển Mỹ Khê Đà Nẵng được đánh giá là một trong những bãi biển quyến rũ nhất hành tinh, là địa điểm du lịch ai cũng nên đến ít nhất 1 lần trong đời. "
				+ "Cùng tham khảo kinh nghiệm đi bãi biển Mỹ Khê Đà Nẵng chi tiết, đầy đủ nhất trong bài viết.\n"
				+ "\n     Bãi biển Mỹ Khê Đà Nẵng với những bãi cát mịn, trắng trải dài, nước biển trong xanh, sóng êm đềm và nước ấm quanh năm là địa chỉ “xê dịch” bạn tuyệt đối không nên bỏ qua. "
				+ "Biển Mỹ Khê nằm ngay thành phố Đà Nẵng, thành phố du lịch hiện đại, phát triển nên việc du lịch vô cùng thuận tiện, dễ dàng.");
		dtrpnBiBinM.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBiBinM.setBounds(10, 58, 967, 99);
		add(dtrpnBiBinM);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\mykhe1.jpg"));
		lblNewLabel.setBounds(10, 168, 346, 189);
		add(lblNewLabel);
		
		JEditorPane dtrpnBiBinM_1 = new JEditorPane();
		dtrpnBiBinM_1.setText("    Bãi biển Mỹ Khê Đà Nẵng không chỉ được các tín đồ “xê dịch” trong nước yêu mến, còn được các trang báo nước ngoài như tờ Forbes của Mỹ, Sunday Herald Sun của Australia… bình chọn là một \ntrong những bãi biển đẹp, quyến rũ nhất hành tinh. "
				+ "\n   Đó là bởi vì:\r\n"
				+ ""
				+ "    Bãi biển Mỹ Khê nằm rất gần trung tâm thành phố Đà Nẵng nên vô cùng thuận tiện đi lại.\r\n"
				+ "    Bãi biển Đà Nẵng này mở cửa đón khách miễn phí.\r\n"
				+ "    Biển Mỹ Khê có đủ điều kiện về ánh nắng, cát trắng, sóng… phát triển các hoạt động ngoài trời.\r\n"
				+ "    Du lịch biển Mỹ Khê vô cùng phát triển, có đội ngũ nhân viên bảo hộ, đảm bảo an toàn cho người tắm.\r\n"
				+ "    Là địa điểm du lịch phát triển, bãi biển Mỹ Khê Đà Nẵng có các khu biệt thự, khách sạn cao cấp, sang \ntrọng… phục vụ du khách được nghỉ ngơi thư giãn hiệu quả nhất.\r\n"
				+ "    Hình ảnh bãi biển Mỹ Khê càng được yêu mến khi nước biển ở đây được đánh giá an toàn, độ mặn 60%, không ô nhiễm, rất thích hợp để tắm biển.");
		dtrpnBiBinM_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBiBinM_1.setBounds(356, 164, 621, 215);
		add(dtrpnBiBinM_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\mykhe2.jpg"));
		lblNewLabel_2.setBounds(35, 393, 440, 205);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\mykhe3.png"));
		lblNewLabel_3.setBounds(522, 393, 425, 165);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnVitNam = new JEditorPane();
		dtrpnVitNam.setText("Bãi biển Mỹ Khê, Việt Nam");
		dtrpnVitNam.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnVitNam.setBounds(602, 575, 342, 23);
		add(dtrpnVitNam);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(532, 575, 72, 20);
		add(dtrpnaCh);
	}
}
