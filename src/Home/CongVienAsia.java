package Home;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JEditorPane;
import java.awt.Font;
import javax.swing.JSeparator;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.ImageIcon;

public class CongVienAsia extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CongVienAsia frame = new CongVienAsia();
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
	public CongVienAsia() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JEditorPane dtrpnCngVinSui_1 = new JEditorPane();
		dtrpnCngVinSui_1.setText("         Công Viên Châu Á Đà Nẵng mở cửa đón khách tất cả các ngày trong tuần từ lúc 15h00 đến 21h00. Tuy \r\nnhiên, vào các ngày cuối tuần bao gồm thứ 6, thứ 7 và chủ nhật, công viên đóng cửa muộn hơn một giờ nghĩa là \r\nvẫn mở cửa lúc 15h00 nhưng đóng cửa lúc 22h00. Tuy nhiên giờ hoạt động cũng có thể thay đổi tùy theo mùa và tình hình thời tiết cụ thể ở đây.\r\n         Du khách đến đây tham quan giải trí nên đi vào khung giờ từ 16h – 18h hằng ngày vì lúc này là buổi chiều \nvà gần tối nên sẽ có không khí mát mẻ dễ chịu, các công trình được thắp sáng lung linh, đem đến cho bạn một không gian vui chơi thú vị hơn bao giờ hết."
				+ "\n      Du khách đến đây tham quan giải trí nên đi vào khung giờ từ 16h – 18h hằng ngày vì lúc này là buổi chiều và gần tối nên sẽ có không khí mát mẻ dễ chịu, các công trình được thắp sáng lung linh, đem đến cho bạn một không gian vui chơi thú vị hơn bao giờ hết.");
		dtrpnCngVinSui_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCngVinSui_1.setBounds(320, 170, 657, 176);
		add(dtrpnCngVinSui_1);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 168, 967, 2);
		add(separator);
		
		JEditorPane dtrpnBNL = new JEditorPane();
		dtrpnBNL.setText("       Công Viên Châu Á – Asia Park được biết đến như một khu vui chơi, giải trí rộng lớn và vô cùng nhộn nhịp tại Việt Nam. Nếu muốn tham quan check in và ăn uống hết những món ngon tại Công Viên Châu Á thì có lẽ một ngày không đi hết được vì ở đây có rất nhiều hoạt động vui chơi giải trí khác nhau. Để chuyến đi Công Viên \r\nChâu Á Đà Nẵng thêm phần tiện lợi, du khách hãy tham khảo ngay những kinh nghiệm dưới đây.\r\n    "
				+ "   Công Viên Châu Á có địa chỉ tại số 1 Phan Đăng Lưu, phường Hòa Cường Bắc, quận Hải Châu, thành phố Đà Nẵng. Công viên nằm ngay trung tâm thành phố Đà \nNẵng nên dù là người địa phương hay những du khách thập phương đều có thể dễ dàng tìm đến. ");
		dtrpnBNL.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnBNL.setEditable(false);
		dtrpnBNL.setBounds(10, 57, 967, 91);
		add(dtrpnBNL);
		
		JLabel lblNewLabel_1 = new JLabel("CÔNG VIÊN CHÂU Á");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(346, 11, 318, 49);
		add(lblNewLabel_1);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\cong vien1.jpg"));
		lblNewLabel.setBounds(10, 168, 300, 155);
		add(lblNewLabel);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 348, 967, 2);
		add(separator_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\cong vien2.jpg"));
		lblNewLabel_2.setBounds(10, 375, 435, 222);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\cong vien3.jpg"));
		lblNewLabel_3.setBounds(494, 378, 470, 190);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(486, 579, 68, 20);
		add(dtrpnaCh);
		
		JEditorPane dtrpnHighwaygHo = new JEditorPane();
		dtrpnHighwaygHo.setText("DA NANG DOWNTOWN, 1 Phan Đăng Lưu, Hoà Cường Bắc, Hải Châu, Đà Nẵng, Việt Nam");
		dtrpnHighwaygHo.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnHighwaygHo.setBounds(552, 579, 425, 23);
		add(dtrpnHighwaygHo);
	}

}
