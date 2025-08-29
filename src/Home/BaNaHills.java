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

public class BaNaHills extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BaNaHills frame = new BaNaHills();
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
	public BaNaHills() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("BÀ NÀ HILLS");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(387, 11, 217, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnBNL = new JEditorPane();
		dtrpnBNL.setText("         Bà Nà là khu bảo tồn thiên nhiên đồng thời là quần thể du lịch nghỉ dưỡng toạ lạc tại khu vực thuộc dãy Trường Sơn nằm ở xã Hoà Ninh, Huyện Hòa Vang, cách \ntrung tâm Đà Nẵng khoảng 25km về phía Tây Nam. "
				+ "Toàn bộ quần thể du lịch nghỉ dưỡng nằm trên đỉnh Núi Chúa có độ cao 1487 m so với mực nước biển \n"
				+ "\n     Bà Nà Hill, một địa điểm du lịch Đà Nẵng nổi tiếng không thể bỏ qua khi ghé thăm thành phố biển xinh đẹp này."
				+ " Cái tên Bà Nà Hill được xuất phát từ người Pháp, khi đặt chân đến nơi đây thấy có nhiều cây chuối nên đặt tên là Banane sau này người Việt đọc chệch thành Bà Nà do đó có tên gọi là Bà Nà Hill cho đến bây giờ.");
		dtrpnBNL.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBNL.setEditable(false);
		dtrpnBNL.setBounds(10, 57, 967, 91);
		add(dtrpnBNL);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 168, 967, 2);
		add(separator);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\bana1.jpg"));
		lblNewLabel.setBounds(10, 168, 300, 155);
		add(lblNewLabel);
		
		JEditorPane dtrpnCngVinSui_1 = new JEditorPane();
		dtrpnCngVinSui_1.setText("     Khi tham quan du lịch Bà Nà Hill du khách sẽ có hai sự lựa chọn, đi theo tour hoặc đi tự túc. Đối với hình thức tham quan theo tour sẽ có những lợi ích như: \r\n"
				+ "       + Các tour thường mang đến sự thuận tiện về lịch trình và di chuyển, du khách không cần phải tìm hiểu nhiều thông tin.\r\n"
				+ "       + Được hướng dẫn viên chuyên nghiệp có thể cung cấp thông tin sâu sắc về lịch sử, văn hóa và những điểm đặc sắc tại Bà Nà Hill.\r"
				+ "\n     Vậy nên, nếu bạn vẫn còn lo lắng liệu mình có thể tự tham quan tại Bà Nà Hill hay không, thì đừng lo lắng nhé. Phần tiếp theo của bài viết này sẽ giúp bạn có những kinh nghiệm hay để du lịch Bà Nà tự túc cực vui và dễ dàng đấy!");
		dtrpnCngVinSui_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCngVinSui_1.setBounds(320, 170, 657, 167);
		add(dtrpnCngVinSui_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\bana2.jpg"));
		lblNewLabel_2.setBounds(10, 375, 435, 222);
		add(lblNewLabel_2);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 348, 967, 2);
		add(separator_1);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\Bana3.jpg"));
		lblNewLabel_3.setBounds(494, 378, 470, 190);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnHighwaygHo = new JEditorPane();
		dtrpnHighwaygHo.setText("Bà Nà Hills, Thôn An Sơn, Hòa Vang, Đà Nẵng, Việt Nam");
		dtrpnHighwaygHo.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnHighwaygHo.setBounds(611, 579, 353, 23);
		add(dtrpnHighwaygHo);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(529, 579, 72, 20);
		add(dtrpnaCh);
	}

}
