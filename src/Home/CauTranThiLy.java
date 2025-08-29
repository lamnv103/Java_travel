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

public class CauTranThiLy extends JPanel {
	public static CauTranThiLy tranthili = new CauTranThiLy();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CauTranThiLy frame = new CauTranThiLy();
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
	public CauTranThiLy() {
		setBackground(Color.WHITE);
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("CẦU TRẦN THỊ LÝ");
		lblNewLabel_1.setBounds(358, 5, 270, 40);
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		add(lblNewLabel_1);
		
		JEditorPane dtrpnCuTrnTh = new JEditorPane();
		dtrpnCuTrnTh.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCuTrnTh.setText("   Cầu Trần Thị Lý ở Đà Nẵng vốn là cầu đường sắt được người Pháp xây dựng vào năm 1950 với tên ban đầu là De Lattre de Tassigny. "
				+ "Đến năm 1955, tất cả các \nđường phố mang tên Pháp ở Đà Nẵng đều được đổi thành tên thuần Việt. Vì vậy, cây cầu duy nhất bắc qua sông Hàn Đà Nẵng này cũng được đổi tên thành cầu Trịnh \nMinh Thế.\n"
				+ "   Vào tháng 4/2019, Đà Nẵng đã khởi công xây dựng lại cầu tại vị trí song song với cầu Nguyễn Văn Trỗi huyền thoại và đặt theo tên nhà hoạt động cách mạng kiên \ncường Trần Thị Lý."
				+ " Cầu được khánh thành vào ngày 29/3/2013 với nhiệm vụ thông thương, nối liền hai bờ sông Hàn.  ");
		dtrpnCuTrnTh.setBounds(10, 56, 967, 108);
		add(dtrpnCuTrnTh);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\cautranthili.jpg"));
		lblNewLabel.setBounds(10, 179, 330, 160);
		add(lblNewLabel);
		
		JEditorPane dtrpnCyCuTrn = new JEditorPane();
		dtrpnCyCuTrn.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCyCuTrn.setText("   Cây cầu Trần Thị Lý Đà Nẵng có thiết kế mang âm hưởng của phong cách châu Âu, tạo nên một nét chấm phá ngay giữa lòng Đà Nẵng nhộn nhịp. Chính vì vậy, trong danh sách các địa điểm du lịch Đà Nẵng nên \nghé thăm không thể thiếu địa danh này."
				+ "\n\n   Cầu Trần Thị Lý được đánh giá là cây cầu dây văng độc đáo nhất Việt Nam với hệ thống dây văng 3 chiều đi cùng những trụ nghiêng tạo nên dáng cầu lạ mắt. Kết hợp với đó là trụ tháp cao 145m, nghiêng 12 độ về \nphía Tây."
				+ " Kết cấu này giúp cây cầu trông như một cánh buồm căng gió đang vươn ra biển lớn mang theo \nkhát vọng phát triển của người Đà Nẵng.");
		dtrpnCyCuTrn.setBounds(358, 179, 627, 160);
		add(dtrpnCyCuTrn);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\tranthili2.jpg"));
		lblNewLabel_2.setBounds(20, 350, 435, 236);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\tranthili3.png"));
		lblNewLabel_3.setBounds(507, 351, 435, 193);
		add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Địa chỉ:");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_4.setBounds(487, 560, 490, 37);
		add(lblNewLabel_4);
		
		JLabel lblNewLabel_4_1 = new JLabel("Nằm bắc qua sông Hàn về phía thượng lưu. Trên đường Trần Thị Lý");
		lblNewLabel_4_1.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_4_1.setBounds(550, 560, 427, 37);
		add(lblNewLabel_4_1);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
	}

}
