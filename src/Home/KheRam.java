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

public class KheRam extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					KheRam frame = new KheRam();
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
	public KheRam() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JEditorPane dtrpnCngVinSui_1 = new JEditorPane();
		dtrpnCngVinSui_1.setText("     Khe Răm mang một vẻ đẹp tự nhiên hiếm có. Đến đây, bạn sẽ bị hút hồn khung cảnh nước non hữu tình, hùng vĩ hiện ngay trước mắt bởi xung quanh được bao bọc bởi núi non xanh tốt và những dòng suối có nước trong vắt. Những ánh nắng phản chiếu xuống dòng suốt lấp lánh sẽ khiến không gian đẹp hơn bao giờ hết.\r\n\r\n  "
				+ "  Không chỉ vậy, đến với Khe Răm Đà Nẵng, du khách còn được tìm hiểu và biết đến các hoạt động văn hóa \nnghệ thuật của đồng bào dân tộc Cơ tu ở 2 thôn Giàn Bí và Tà Lang. Ngoài ra, bạn cũng được khám phá du lịch \nsinh thái, thoải mái ngắm cảnh, tận hưởng không khí trong lành, câu cá, vui chơi, tắm suối… ở nơi đây.");
		dtrpnCngVinSui_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCngVinSui_1.setBounds(320, 170, 657, 167);
		add(dtrpnCngVinSui_1);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 168, 967, 2);
		add(separator);
		
		JEditorPane dtrpnBNL = new JEditorPane();
		dtrpnBNL.setText("     Nhắc tới Khe Răm, không ít người sẽ thấy cái tên nghe thật mới lạ, không biết địa điểm này ở đâu. "
				+ "Nhưng đối với dân phượt – những người thích được khám phá, trải nghiệm, đây lại là địa điểm du lịch Đà Nẵng khá quen thuộc. "
				+ "Nó còn được coi là điểm đến lý tưởng, bất kỳ dân phượt cũng muốn một lần được đặt chân đến bởi nó vẫn còn giữ được vẻ đẹp hoang sơ, tự nhiên vốn có.\r\n     Khe Răm một điểm nhấn quan trọng trong Khu du lịch Hòa Bắc. "
				+ "Đây là thung lũng giữa Vườn quốc gia Bạch Mã và Khu bảo tồn thiên nhiên Bà Nà – Núi Chúa. "
				+ "Vẻ \nđẹp của Khe Răm được hình thành từ các dãy núi có độ cao trung bình 200m so với mực nước biển kết hợp với những con sông, con suối đã tạo ra cảnh quan tuyệt đẹp và những khu rừng nguyên sinh trong lành.");
		dtrpnBNL.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBNL.setEditable(false);
		dtrpnBNL.setBounds(10, 59, 967, 108);
		add(dtrpnBNL);
		
		JLabel lblNewLabel_1 = new JLabel("KHE RĂM");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(414, 11, 157, 49);
		add(lblNewLabel_1);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\kheram1.jpg"));
		lblNewLabel.setBounds(10, 168, 300, 155);
		add(lblNewLabel);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 348, 967, 2);
		add(separator_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\kheram2.jpg"));
		lblNewLabel_2.setBounds(10, 375, 435, 222);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\kheram3.jpg"));
		lblNewLabel_3.setBounds(494, 378, 470, 190);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(529, 579, 72, 20);
		add(dtrpnaCh);
		
		JEditorPane dtrpnHighwaygHo = new JEditorPane();
		dtrpnHighwaygHo.setText("Khe Ram, Hòa Bắc, Đà Nẵng, Việt Nam");
		dtrpnHighwaygHo.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnHighwaygHo.setBounds(611, 579, 353, 23);
		add(dtrpnHighwaygHo);
	}

}
