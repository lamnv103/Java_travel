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

public class SuoiHoa extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SuoiHoa frame = new SuoiHoa();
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
	public SuoiHoa() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("SUỐI HOA");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(420, 11, 161, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnTmRiXa = new JEditorPane();
		dtrpnTmRiXa.setText("    Sở dĩ khu du lịch có cái tên mỹ miều này là nơi đây quanh năm có muôn hoa khoe sắc, tựa như một bức tranh tuyệt đẹp. Suối Hoa nằm sâu giữa đại ngàn, quanh năm được cây cối xanh tươi bạt ngàn bao bọc. Tất cả mang lại cho Suối Hoa một sắc thái du lịch khác biệt và rất đáng để khám phá. Không khí trong lành, mát mẻ nơi đây sẽ đưa du khách “chạy trốn” khỏi nơi thành thị xô bồ, bon chen và đông đúc.");
		dtrpnTmRiXa.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnTmRiXa.setEditable(false);
		dtrpnTmRiXa.setBounds(10, 72, 967, 67);
		add(dtrpnTmRiXa);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\suoihoa1.jpg"));
		lblNewLabel.setBounds(10, 149, 300, 155);
		add(lblNewLabel);
		
		JEditorPane dtrpnCngVinSui_1 = new JEditorPane();
		dtrpnCngVinSui_1.setText("       Suối Hoa quanh năm mát mẻ, không khí trong lành. Thời điểm thích hợp nhất để đến Suối Hoa là vào khoảng tháng 3 đến tháng 8. Bởi lúc này ở Đà Nẵng đang là mùa khô, thời tiết đẹp, nhiều nắng và gần như không có mưa nên rất thích hợp cho mọi hoạt động khám phá và trải nghiệm.\n"
				+ "\n     Thác Rù Rì và Thác Hạ: Là hai thác nước đẹp nhất ở khu sinh thái. Dòng nước chảy từ trên cao tung bọt trắng xóa tựa như một dải lụa mềm mại. Xung quanh thác nước còn có những ghềnh đá giúp du khách có thể đứng \ntham quan và chụp hình sống ảo.");
		dtrpnCngVinSui_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCngVinSui_1.setBounds(320, 150, 657, 147);
		add(dtrpnCngVinSui_1);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 315, 967, 2);
		add(separator_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\suoihoa2.jpg"));
		lblNewLabel_2.setBounds(10, 342, 445, 255);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\suoihoa3.jpg"));
		lblNewLabel_3.setBounds(494, 345, 470, 190);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnHighwaygHo = new JEditorPane();
		dtrpnHighwaygHo.setText("4XCX+97, Hoà Bắc, Hòa Vang, Đà Nẵng, Việt Nam");
		dtrpnHighwaygHo.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnHighwaygHo.setBounds(566, 558, 315, 23);
		add(dtrpnHighwaygHo);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(494, 558, 72, 20);
		add(dtrpnaCh);
		
		JSeparator separator_1_1 = new JSeparator();
		separator_1_1.setBounds(10, 147, 967, 2);
		add(separator_1_1);
	}

}
