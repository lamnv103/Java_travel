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

public class ChuaLinhUng extends JPanel {
	public static ChuaLinhUng chualinhung = new ChuaLinhUng();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ChuaLinhUng frame = new ChuaLinhUng();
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
	public ChuaLinhUng() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("CHÙA LINH ỨNG");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(358, 11, 261, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnChaLinhng = new JEditorPane();
		dtrpnChaLinhng.setText("     Chùa Linh Ứng Đà Nẵng được xem là chốn linh thiêng bậc nhất tại đây, là nơi mọi người có thể đến và cầu nguyện cho một cuộc sống yên bình, hạnh phúc."
				+ "	Ba ngôi chùa Linh Ứng Đà Nẵng cụ thể có tên gọi như sau: \r\n"
				+ ""
				+ "	+ Chùa Linh Ứng Bãi Bụt Đà Nẵng hay còn được gọi là chùa Linh Ứng Sơn Trà\r\n"
				+ "	+ Chùa Linh Ứng Ngũ Hành Sơn Đà Nẵng hay còn được gọi là chùa Linh Ứng Non Nước/ chùa Ngoài\r\n"
				+ "	+ Chùa Linh Ứng Bà Nà - Núi Chúa");
		dtrpnChaLinhng.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnChaLinhng.setBounds(10, 71, 967, 91);
		add(dtrpnChaLinhng);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\chualinhung1.jpg"));
		lblNewLabel_2.setBounds(10, 165, 385, 180);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\chualinhung3.jpg"));
		lblNewLabel.setBounds(10, 367, 450, 210);
		add(lblNewLabel);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\chualinhung4.jpg"));
		lblNewLabel_3.setBounds(497, 370, 420, 180);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnXutPhtT = new JEditorPane();
		dtrpnXutPhtT.setText("     Xuất phát từ bến xe Đà Nẵng: Từ đây, bạn rẽ trái vào quốc lộ 1A, đi thẳng theo đường Tô Hiệu, sau đó rẽ trái và đi thẳng đường Phùng Hưng, tiếp tục rẽ trái và di chuyển đến đường Nguyễn Tất \nThành. "
				+ "Lúc này, du khách có thể di chuyển theo hướng của cầu Thuận Phước. Sau khi qua cầu, di \nchuyển theo tuyến đường Lê Đức Thọ, khi gặp đoạn giao với đường Hoàng Sa, bạn có thể rẽ trái. \nSau đó đi thẳng có thể đến chùa Linh Ứng Đà Nẵng tại bán đảo Sơn Trà. "
				+ "\n\n    Xuất phát từ Cầu Rồng – Đà Nẵng: Du khách có thể tìm kiếm địa chỉ chùa Linh Ứng Đà Nẵng \ntrên Google Maps để định vị vị trí và xác định đường đi gần nhất. Từ đây, bạn có thể đi theo đường Võ Văn Kiệt dẫn tới bờ biển. "
				+ "Lúc này, bạn rẽ trái đi theo đường Võ Nguyên Giáp, đi thẳng đường \nHoàng Sa là đến chùa");
		dtrpnXutPhtT.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnXutPhtT.setBounds(398, 165, 579, 193);
		add(dtrpnXutPhtT);
		
		JEditorPane dtrpnhVnLm = new JEditorPane();
		dtrpnhVnLm.setText("472H+435 Vườn Lâm Tỳ Ni, Hoàng Sa, Thọ Quang, Sơn Trà, Đà Nẵng");
		dtrpnhVnLm.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnhVnLm.setBounds(541, 561, 436, 23);
		add(dtrpnhVnLm);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(470, 561, 72, 20);
		add(dtrpnaCh);
		
	}
}
