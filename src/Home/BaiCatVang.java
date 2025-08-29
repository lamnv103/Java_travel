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

public class BaiCatVang extends JPanel {
	public static BaiCatVang baicatvang = new BaiCatVang();
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BaiCatVang frame = new BaiCatVang();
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
	public BaiCatVang() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("BÃI CÁT VÀNG");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(391, 11, 231, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnBiCtVng = new JEditorPane();
		dtrpnBiCtVng.setText("     Bãi Cát Vàng là khu du lịch sinh thái hoang sơ, hấp dẫn của thành phố Đà Nẵng. Nơi đây được thiên nhiên ưu ái bởi những đường bờ biển tuyệt đẹp, những dải cát \ntrắng mịn màng cùng những hàng cây xanh cuốn hút du khách."
				+ "\n\n     Đúng với tên gọi Bãi Cát Vàng, khu du lịch có những dải cát trải dài 200m dọc theo đường bờ biển. Bài viết dưới đây sẽ “mách nhỏ” những tip tham quan Bãi Cát \nVàng để thuận tiện hơn cho chuyến du lịch Đà Nẵng của bạn và người thân. ");
		dtrpnBiCtVng.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBiCtVng.setBounds(10, 64, 967, 99);
		add(dtrpnBiCtVng);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baicatvang1.jpg"));
		lblNewLabel.setBounds(10, 162, 340, 177);
		add(lblNewLabel);
		
		JEditorPane dtrpnBiCtVng_1 = new JEditorPane();
		dtrpnBiCtVng_1.setText("     Bãi Cát Vàng thuộc địa phận bán đảo Sơn Trà với địa thế một bên là núi cao, một bên là biển rộng. Khu du lịch nằm cách trung tâm thành phố Đà Nẵng khoảng 16km. "
				+ "Với diện tích hơn 10.000m2, nơi \nđây không chỉ có nhiều phong cảnh đẹp mà còn là nơi sinh sống của rất nhiều loài động vật quý hiếm.\n"
				+ "\n    Vì vị trí nằm tách biệt hẳn với nhịp sống xô bồ của thành thị nên khu du lịch sẽ là điểm nghỉ dưỡng \ntuyệt vời vào mỗi dịp cuối tuần dành cho bạn và người thân."
				+ " Bạn có thể lắng nghe tiếng sóng vỗ rì rào, đi dạo quanh trên những bãi biển hoang sơ hay đắm mình trong không gian trong lành của thiên nhiên."
				+ " Bãi Cát Vàng chính là một trong những địa điểm du lịch Đà Nẵng hấp dẫn dành cho những du khách \nyêu thích sự yên bình, tĩnh lặng. ");
		dtrpnBiCtVng_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBiCtVng_1.setBounds(366, 164, 590, 193);
		add(dtrpnBiCtVng_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baicatvang2.jpg"));
		lblNewLabel_2.setBounds(20, 379, 435, 218);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baicatvang3.jpg"));
		lblNewLabel_3.setBounds(486, 368, 450, 165);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnBiCtVng_2 = new JEditorPane();
		dtrpnBiCtVng_2.setText("Bãi Cát Vàng, Thọ Quang, Sơn Trà, Đà Nẵng, Việt Nam");
		dtrpnBiCtVng_2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBiCtVng_2.setBounds(566, 549, 342, 23);
		add(dtrpnBiCtVng_2);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(496, 549, 72, 20);
		add(dtrpnaCh);
		
	}

}
