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

public class GhenhBan extends JPanel {
	public static GhenhBan ghenhban = new GhenhBan();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GhenhBan frame = new GhenhBan();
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
	public GhenhBan() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("GHỀNH BÀNG ");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(387, 11, 220, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnTrongThiGian = new JEditorPane();
		dtrpnTrongThiGian.setText("     Trong thời gian gần đây, Ghềnh Bàng đã trở thành địa điểm check-in được nhiều bạn trẻ yêu thích bởi khung cảnh thiên nhiên hoang sơ tuyệt đẹp, lên hình “xịn” tựa \ntrời Tây."
				+ "\n     Không chỉ là một thành phố biển xinh đẹp mà Đà Nẵng còn hấp dẫn du khách xa gần bởi các địa điểm du lịch Đà Nẵng như: cầu Rồng, chùa Linh Ứng… "
				+ "Ngoài ra, \nnơi đây vẫn còn một “viên ngọc xanh” mang nét đẹp hoang sơ hiếm có - đó chính là Ghềnh Bàng. Hãy cùng Vinpearl khám phá xem nơi đây có gì thú vị nhé!");
		dtrpnTrongThiGian.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnTrongThiGian.setEditable(false);
		dtrpnTrongThiGian.setBounds(10, 58, 967, 74);
		add(dtrpnTrongThiGian);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\ghenhban1.jpg"));
		lblNewLabel.setBounds(10, 143, 315, 180);
		add(lblNewLabel);
		
		JEditorPane dtrpnGhnhBngHay = new JEditorPane();
		dtrpnGhnhBngHay.setText("      Ghềnh Bàng, hay còn được gọi là Ghềnh Bàng Sơn Trà, tọa lạc tại Bãi Bụt, Bãi Chẹ thuộc bán đảo Sơn Trà, thành phố Đà Nẵng. Địa điểm này cách trung tâm thành phố khoảng 20km. Nếu thích trải nghiệm “phượt”, bạn có thể thuê xe máy để di chuyển. "
				+ "Còn nếu muốn tiết kiệm thời gian hoặc đi theo nhóm đông người thì thuê taxi \nsẽ thuận tiện hơn rất nhiều."
				+ "\n\n     Do Ghềnh Bàng không sử dụng cho mục đích khai thác du lịch Đà Nẵng nên bạn có thể ghé đây bất cứ lúc nào mà không mất phí tham quan. Tuy nhiên, bạn cần phải chuẩn bị các vật dụng cần thiết, đồ ăn, thức uống do Ghềnh Bàng không có hàng quán phục vụ. "
				+ "Ngoài ra, bạn nên giữ gìn vệ sinh chung, không xả rác bừa bãi để \nbảo vệ cảnh quan thiên nhiên.");
		dtrpnGhnhBngHay.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnGhnhBngHay.setBounds(333, 145, 644, 167);
		add(dtrpnGhnhBngHay);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\ghenhban2.jpg"));
		lblNewLabel_2.setBounds(27, 352, 470, 245);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\ghenhban4.jpg"));
		lblNewLabel_3.setBounds(507, 352, 470, 195);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(517, 558, 57, 20);
		add(dtrpnaCh);
		
		JEditorPane dtrpnGhnhBngHong = new JEditorPane();
		dtrpnGhnhBngHong.setText("Ghềnh Bàng, Hoàng Sa, Thọ Quang, Sơn Trà, Đà Nẵng, Việt Nam");
		dtrpnGhnhBngHong.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnGhnhBngHong.setBounds(579, 558, 398, 23);
		add(dtrpnGhnhBngHong);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(-8, 339, 985, 2);
		add(separator);
	}

}
