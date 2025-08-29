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

public class SonTinhVien extends JPanel {
	public static SonTinhVien sontinhvien = new SonTinhVien();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SonTinhVien frame = new SonTinhVien();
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
	public SonTinhVien() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Sơn Trà Tịnh Viên ");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(351, 11, 313, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnSnTrTnh = new JEditorPane();
		dtrpnSnTrTnh.setText("     Sơn Trà Tịnh Viên Đà Nẵng là một trong những điểm đến vô cùng đẹp và thanh tịnh ở bán đảo Sơn Trà. Đến đây, du khách sẽ có cơ hội khám phá “bảo tàng” tre \ntrúc lớn nhất Đà thành."
				+ "\n    Du lịch Đà Nẵng hấp dẫn với những điểm đến tuyệt đẹp khiến du khách không thể bỏ qua và Sơn Trà Tịnh Viên Đà Nẵng là một trong số đó. Nơi đây sở hữu hơn 100 loài tre trúc quý hiếm, cho bạn đắm chìm trong thiên nhiên xanh tươi, trong lành. ");
		dtrpnSnTrTnh.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnSnTrTnh.setEditable(false);
		dtrpnSnTrTnh.setBounds(10, 57, 967, 74);
		add(dtrpnSnTrTnh);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\STtinhvien1.jpg"));
		lblNewLabel.setBounds(10, 156, 345, 155);
		add(lblNewLabel);
		
		JEditorPane dtrpnnViSn = new JEditorPane();
		dtrpnnViSn.setText("     Đến với Sơn Trà Tịnh Viên Đà Nẵng, bạn sẽ như bước vào thế giới của ký ức - nơi lưu giữ hình ảnh \nquê hương thân thuộc của mình. Khung cảnh nơi đây khoác lên mình tấm áo xanh tươi mát - màu thuần \ntúy của lá tre, màu xanh bát ngát của bầu trời, cũng như những sắc xanh mơn mởn của những loại cây cối khác khiến bất cứ ai khi bước vào đều cảm thấy nhẹ lòng, an yên và thoải mái cực kỳ."
				+ "\n\n    Sơn Trà Tịnh Viên còn có tên gọi khác là Khu bảo tồn tre Đà Nẵng, nằm sâu trong tiểu khu 64, thuộc \nkhu bảo tồn thiên nhiên Bán đảo Sơn Trà. Nơi đây trồng rất nhiều giống tre, trúc quý hiếm, tạo nên không gian xanh, mát mẻ quanh năm. Bên cạnh đó còn có những con suối nhỏ chảy róc rách, chim ca líu lo, gió thổi rì rào tạo thành bức tranh phong cảnh nên thơ và yên bình.");
		dtrpnnViSn.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnnViSn.setBounds(365, 156, 612, 167);
		add(dtrpnnViSn);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\STtinhvien2.jpg"));
		lblNewLabel_2.setBounds(10, 352, 435, 245);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\STtinhvien4.jpg"));
		lblNewLabel_3.setBounds(471, 344, 485, 195);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(505, 550, 72, 20);
		add(dtrpnaCh);
		
		JEditorPane dtrpnLngHuKhnh = new JEditorPane();
		dtrpnLngHuKhnh.setText("Lương Hữu Khánh, Thọ Quang, Sơn Trà, Đà Nẵng, Việt Nam");
		dtrpnLngHuKhnh.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnLngHuKhnh.setBounds(577, 550, 365, 23);
		add(dtrpnLngHuKhnh);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(-8, 143, 985, 2);
		add(separator);
	}
}
