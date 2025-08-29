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

public class BaiCoChay extends JPanel {
	public static BaiCoChay baicochay = new BaiCoChay();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BaiCoChay frame = new BaiCoChay();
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
	public BaiCoChay() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("BÃI CỎ CHÁY");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(396, 11, 206, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnBiCChy = new JEditorPane();
		dtrpnBiCChy.setText("     Bãi Cỏ Cháy Đà Nẵng mang đến một không gian hoàn toàn tách biệt với thế giới tấp nập, xô bồ bên ngoài. Du khách đến đây sẽ tận hưởng không gian trong lành giữa cánh đồng cỏ may đung đưa theo làn gió."
				+ "\n\n    Không gian bình yên ở bãi Cỏ Cháy biến nơi đây thành địa điểm chụp ảnh ngoại cảnh đẹp Đà Nẵng. Nhiều nhóm bạn, cặp đôi đến đây để có những góc ảnh mang màu sắc rất riêng mà hiếm nơi nào có được. ");
		dtrpnBiCChy.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBiCChy.setBounds(10, 71, 967, 99);
		add(dtrpnBiCChy);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baichay1.jpg"));
		lblNewLabel.setBounds(20, 181, 325, 161);
		add(lblNewLabel);
		
		JEditorPane dtrpnBaoPhKhp = new JEditorPane();
		dtrpnBaoPhKhp.setText("     Bao phủ khắp bãi Cỏ Cháy là loài hoa cỏ may tràn đầy sức sống. Tuy không rực rỡ như những loài \ncây cỏ khác nhưng loài cỏ này lại có sức sống bền bỉ, mãnh liệt. Dù mùa khô kéo dài nhưng nó vẫn mọc \nthành từng cụm, bao phủ cả một vùng sườn núi tạo thành khung cảnh vô cùng lãng mạn.\n"
				+ "\n     Những bông hoa nhỏ xinh lay nhẹ giữa làn gió không ngờ lại mang lại một vẻ đẹp đơn sơ, giản dị rất \nriêng như vậy. Giữa không gian bao la, hoang vu của trời đất, màu vàng cỏ may tưởng như héo úa nhưng bên trong lại tiềm ẩn sức sống mãnh liệt. "
				+ "\n\n    Hoàng hôn trên biển có thể nói là một trong những cảnh đẹp đáng chiêm ngưỡng nhất, đặc biệt là từ \nbán đảo Sơn Trà. Từ Bãi Cháy Đà Nẵng, bạn có thể ngắm nhìn trọn vẹn khung cảnh của Hồ Xanh và biển Sơn Trà từ xa. ");
		dtrpnBaoPhKhp.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBaoPhKhp.setBounds(355, 170, 609, 193);
		add(dtrpnBaoPhKhp);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baichay2.jpg"));
		lblNewLabel_2.setBounds(20, 391, 425, 206);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baichay3.jpg"));
		lblNewLabel_3.setBounds(487, 393, 425, 170);
		add(lblNewLabel_3);
		
		JEditorPane dtrpngfHongSa = new JEditorPane();
		dtrpngfHongSa.setText("4729+9GF, Hoàng Sa, Thọ Quang, Sơn Trà, Đà Nẵng");
		dtrpngfHongSa.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpngfHongSa.setBounds(567, 574, 342, 23);
		add(dtrpngfHongSa);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(497, 574, 72, 20);
		add(dtrpnaCh);
	}
}
