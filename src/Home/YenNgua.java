package Home;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JEditorPane;
import javax.swing.JSeparator;
import javax.swing.ImageIcon;

public class YenNgua extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					YenNgua frame = new YenNgua();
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
	public YenNgua() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("BÃI YÊN NGỰA");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(392, 11, 231, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnBiYnNga = new JEditorPane();
		dtrpnBiYnNga.setText("     Bãi Yên Ngựa Đà Nẵng thuộc phía Tây của bán đảo Sơn Trà, bên cạnh bãi Đa Đen. Đến đây, bạn hãy mon theo đường cầu Thuận Phước, rồi đi theo đường Yết Kiêu, sau đó chạy vào hướng cảng Tiên Sa là đến nơi. Còn đường này khá dốc và là doanh trại bộ đội biên phòng, để đảm bảo an toàn, bạn nên đi xe số. Nếu bạn chưa có cho mình một chiếc, bạn có thể đến các địa điểm thuê xe máy giá rẻ tại Đà Nẵng. Đến đây, bạn có thể gửi xe tại doanh trại, mức phí mỗi chiếc là 10.000 đồng. ");
		dtrpnBiYnNga.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBiYnNga.setBounds(10, 53, 967, 73);
		add(dtrpnBiYnNga);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 137, 967, 2);
		add(separator);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\yenngu1.jpg"));
		lblNewLabel.setBounds(10, 144, 280, 145);
		add(lblNewLabel);
		
		JEditorPane dtrpnNiyS = new JEditorPane();
		dtrpnNiyS.setText("    Nơi đây sở hữu khung cảnh hoang dại, khiến bao nhiêu con tim thương nhớ, say đắm lòng người. Sự kết hợp giữa \nbái đá nhỏ, cùng với bãi cỏ xanh mướt, bãi cát trắng minh và đại dương mênh mông, giúp cho du khách khi đến đây \nđược thư giãn nhẹ nhàng. "
				+ "Với những chiếc view cực chất này, chắc chắn sẽ giúp cho bạn có một album siêu hot, nhớ đời. Hoàng hôn và bình minh là khoảng thời gian đẹp nhất cho bạn có những chiếc view xịn sò."
				+ "\n\n      Nơi đây có những bãi đá có hình dáng độc đáo, tạo cho bạn sự thích thú, tò mò mà ngay lập tức lấy máy ra check in vài bức ảnh để làm kỉ niệm. Bên cạnh đó, nơi đây còn được bố trí những chiếc xích đu để nhỏ, phục vụ du khách.");
		dtrpnNiyS.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnNiyS.setBounds(295, 137, 682, 167);
		add(dtrpnNiyS);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\yenngu2.jpg"));
		lblNewLabel_2.setBounds(21, 342, 460, 245);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\yenngu3.jpg"));
		lblNewLabel_3.setBounds(518, 342, 440, 200);
		add(lblNewLabel_3);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 331, 967, 2);
		add(separator_1);
		
		JEditorPane dtrpnxpThQuang = new JEditorPane();
		dtrpnxpThQuang.setText("46XP+535, Thọ Quang, Sơn Trà, Đà Nẵng, Việt Nam");
		dtrpnxpThQuang.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnxpThQuang.setBounds(613, 553, 315, 23);
		add(dtrpnxpThQuang);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(542, 553, 62, 20);
		add(dtrpnaCh);
		
	}
}
