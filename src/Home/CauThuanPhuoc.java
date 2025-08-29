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

public class CauThuanPhuoc extends JPanel {
	public static CauThuanPhuoc cauthuanphuoc = new CauThuanPhuoc();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CauThuanPhuoc frame = new CauThuanPhuoc();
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
	public CauThuanPhuoc() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("CẦU THUẬN PHƯỚC");
		lblNewLabel_1.setBounds(325, 11, 310, 40);
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		add(lblNewLabel_1);
		
		JEditorPane dtrpnCuThunPhc = new JEditorPane();
		dtrpnCuThunPhc.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCuThunPhc.setText("   Cầu Thuận Phước là điểm đến hấp dẫn khiến bao du khách xao xuyến với vẻ đẹp say lòng. Không chỉ sở hữu cho mình nét đẹp hiền hòa như một dải lụa bắc ngang \n"
				+ "sông Hàn, đây còn là điểm check-in quen thuộc của nhiều người dân bản địa, khách du lịch mỗi khi có dịp tới Đà Nẵng."
				+ "\n   Mỗi thời điểm trong ngày, cầu Thuận Phước lại khoác lên cho mình một chiếc áo mới. Sau hoàng hôn, khi thành phố lên đèn cũng là thời điểm cây cầu bắt đầu “bữa \ntiệc ánh sáng muôn màu” với hàng trăm chiếc bóng đèn LED lung linh, ngả bóng xuống dòng sông yên ả đầy huyền ảo.");
		dtrpnCuThunPhc.setBounds(10, 59, 967, 74);
		add(dtrpnCuThunPhc);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\thuanphuoc.jpg"));
		lblNewLabel.setBounds(32, 154, 340, 160);
		add(lblNewLabel);
		
		JEditorPane dtrpnHongHn = new JEditorPane();
		dtrpnHongHn.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnHongHn.setText("   Hoàng hôn ở cầu Thuận Phước gói gọn trong 2 cụm từ “trữ tình và lãng mạn”. Đây cũng chính là \nlúc biển trời nhuộm một sắc vàng cam ấn tượng, mặt trời dần xuống núi, khung cảnh khiến bao du \n"
				+ "khách cảm thấy bồi hồi, chút bâng khuâng khó lòng nào diễn tả được. Nhiều du khách, bạn trẻ, cặp đôi đã chọn tới đây vào khoảng thời gian này để chụp những bức hình siêu độc đáo làm kỷ niệm.\n"
				+ "\n   Check-in Đà Nẵng mà không ghé cây cầu Thuận Phước sẽ là một điều rất tiếc nuối, bởi trên \ncây cầu này có rất nhiều vị trí chụp ảnh siêu xinh dành cho bạn. Đứng từ trên cầu, bạn không chỉ \nđược "
				+ "chiêm ngưỡng một thành phố Đà Nẵng năng động, mà còn được ngắm nhìn khung cảnh biển \ncả mênh mông, núi trời quyến rũ, hứa hẹn mang tới cho bạn một background chụp hình cực ấn \ntượng.");
		dtrpnHongHn.setBounds(382, 144, 578, 193);
		add(dtrpnHongHn);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\thuanphuoc1.jpg"));
		lblNewLabel_2.setBounds(32, 348, 410, 200);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\thuanphuoc2.png"));
		lblNewLabel_3.setBounds(490, 348, 440, 180);
		add(lblNewLabel_3);
		
		JLabel lblNewLabel_4_1 = new JLabel("Thuận Phước, Hải Châu, Đà Nẵng");
		lblNewLabel_4_1.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_4_1.setBounds(599, 539, 331, 37);
		add(lblNewLabel_4_1);
		
		JLabel lblNewLabel_4 = new JLabel("Địa chỉ:");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_4.setBounds(536, 539, 60, 37);
		add(lblNewLabel_4);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	}

}
