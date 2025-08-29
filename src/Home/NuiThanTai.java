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

public class NuiThanTai extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					NuiThanTai frame = new NuiThanTai();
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
	public NuiThanTai() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("NÚI THẦN TÀI");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(410, 11, 217, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnCngVinSui = new JEditorPane();
		dtrpnCngVinSui.setText("        Công viên suối khoáng nóng Núi Thần Tài tọa lạc tại khu bảo tồn thiên nhiên Bà Nà Núi Chúa. "
				+ "Nguồn suối khoáng nóng tại Núi Thần Tài khởi nguồn từ đỉnh núi Bà Nà. Bao bọc hai bên là núi Thanh Long và Bạch Hổ. "
				+ "Nguồn suối nóng âm ỉ tích khoáng trong lòng đất và và phát lộ tại long huyệt tại thôn Phú Túc, xã Hòa Phú, huyện Hòa Vang, TP Đà Nẵng.");
		dtrpnCngVinSui.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCngVinSui.setEditable(false);
		dtrpnCngVinSui.setBounds(10, 54, 967, 57);
		add(dtrpnCngVinSui);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 122, 967, 2);
		add(separator);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\nuithantai1.jpg"));
		lblNewLabel.setBounds(10, 135, 300, 155);
		add(lblNewLabel);
		
		JEditorPane dtrpnCngVinSui_1 = new JEditorPane();
		dtrpnCngVinSui_1.setText("   Công viên suối khoáng nóng Núi Thần Tài được xây dựng trên quy mô hơn 160ha bao gồm nhiều công trình vui chơi, thư giãn, giải trí… độc đáo và thú vị. "
				+ "Công trình sử dụng chủ yếu là những vật liệu gần gũi với thiên nhiên, \nthân thiện với môi trường và mang đậm bản sắc địa phương. "
				+ "Điển hình nhất là những bồn tắm được làm hoàn toàn bằng khối đá tự nhiên bởi chính tay những nghệ nhân làng đá mỹ nghệ Non Nước hơn 400 tuổi."
				+ "\n\n    Đến với Núi thần tài Đà Nẵng, du khách sẽ có cơ hội được trải nghiệm những dịch vụ nghỉ dưỡng “sang chảnh” như tắm onsen cùng nhiều loại hình tắm độc đáo “có 1 không 2”; "
				+ "lưu trú trong resort chuẩn 4 sao quốc tế với \nnguồn khoáng nóng dẫn vào từng căn hộ; thưởng thức ẩm thực độc đáo hàng trăm món Á - Âu; tham quan những công trình độc đáo lần đầu có mặt tại Đà Nẵng…\r\n"
				+ "\r\n"
				+ "");
		dtrpnCngVinSui_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCngVinSui_1.setBounds(320, 137, 657, 167);
		add(dtrpnCngVinSui_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\nuithantai2.jpg"));
		lblNewLabel_2.setBounds(10, 342, 445, 255);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\nuithantai3.jpg"));
		lblNewLabel_3.setBounds(494, 345, 470, 190);
		add(lblNewLabel_3);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 315, 967, 2);
		add(separator_1);
		
		JEditorPane dtrpnHighwaygHo = new JEditorPane();
		dtrpnHighwaygHo.setText("Highway 14G, Hoà Phú, Hòa Vang, Việt Nam");
		dtrpnHighwaygHo.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnHighwaygHo.setBounds(566, 555, 315, 23);
		add(dtrpnHighwaygHo);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(504, 555, 72, 20);
		add(dtrpnaCh);
	}
}
