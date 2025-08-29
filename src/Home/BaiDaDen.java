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

public class BaiDaDen extends JPanel {
	public static BaiDaDen baidaden = new BaiDaDen();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BaiDaDen frame = new BaiDaDen();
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
	public BaiDaDen() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("BÃI ĐÁ ĐEN");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(403, 11, 184, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnBien = new JEditorPane();
		dtrpnBien.setText("     Bãi Đá Đen gây ấn tượng với du khách bởi dòng nước trong veo và những tảng đá màu đen xếp chồng lên nhau. Đây không chỉ là điểm du lịch biển thú vị mà còn có các hoạt động vui chơi, ăn uống hấp dẫn."
				+ "\n\n     Bên cạnh biển Mỹ Khê, bãi Rạng, bãi Cát Vàng… thì bãi Đá Đen cũng là một trong những địa điểm du lịch Đà Nẵng nổi tiếng. Vùng biển này được mẹ thiên nhiên ưu ái cho vẻ đẹp hoang sơ, bình dị nhưng cũng rất độc đáo với những phiến đá màu đen đặc trưng. Cùng tìm hiểu trọn vẹn kinh nghiệm tham quan bãi Đá Đen dưới đây!");
		dtrpnBien.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBien.setBounds(10, 71, 967, 99);
		add(dtrpnBien);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baidaden1.jpg"));
		lblNewLabel.setBounds(20, 170, 350, 160);
		add(lblNewLabel);
		
		JEditorPane dtrpnnTngu = new JEditorPane();
		dtrpnnTngu.setText("     Ấn tượng đầu tiên của du khách khi đặt chân tới địa điểm du lịch Đà Nẵng này đó chính là những \ntảng đá to, màu đen chồng lên nhau tạo nên một khung cảnh rất đặc trưng."
				+ " Đây cũng chính là lý do \nmà người dân và du khách gọi đây là bãi Đá Đen. "
				+ "\n\n     Ngoài ra, bãi đá này còn có một cái tên khác đó chính là bãi đá Obama. Cái tên khiến cho nhiều du khách không khỏi tò mò vì nó giống với tên của vị tổng thống Mỹ - Barack Obama. "
				+ "Thực tế, tổng \nthống Mỹ chưa từng đặt chân đến đây, chỉ là do trước đây, địa điểm này chưa thật sự thu hút, người \ndân đã lấy tên Obama – người da đen đầu tiên trở thành tổng thống Mỹ để đặt cho bãi đá. Từ đó, nơi \nđây thu hút một lượng lớn khách tham quan, đưa bãi đá đen độc đáo đến gần hơn với mọi người. ");
		dtrpnnTngu.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnnTngu.setBounds(380, 170, 590, 193);
		add(dtrpnnTngu);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baidaden2.jpg"));
		lblNewLabel_2.setBounds(20, 389, 445, 208);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baidaden3.jpg"));
		lblNewLabel_3.setBounds(495, 374, 455, 169);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnThQuangSn = new JEditorPane();
		dtrpnThQuangSn.setText("Thọ Quang, Sơn Trà, Đà Nẵng, Việt Nam");
		dtrpnThQuangSn.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnThQuangSn.setBounds(588, 551, 342, 23);
		add(dtrpnThQuangSn);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(518, 551, 72, 20);
		add(dtrpnaCh);
	}

}
