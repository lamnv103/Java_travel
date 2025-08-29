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

public class CauSongHan extends JPanel {
	public static CauSongHan songhan = new CauSongHan();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public static CauRong caurong;
		

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CauSongHan frame = new CauSongHan();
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
	public CauSongHan() {
		System.out.println();
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("CẦU SÔNG HÀN");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(384, 0, 238, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnCuSngHn = new JEditorPane();
		dtrpnCuSngHn.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCuSngHn.setText("   Cầu sông Hàn được khởi công vào ngày 2/9/1998, khánh thành vào 29/3/2000. Cầu có chiều dài 487,7 mét, rộng 12,9 mét, bao gồm 11 nhịp, mỗi nhịp dài 33 mét. Đồng \nthời, các dự ứng lực và 2 nhịp dây văng có tổng chiều dài 122,7 mét."
				+ "\n   Cầu sông Hàn quay nhằm mục đích phục vụ cho giao thông đường thủy. Hoạt động này tạo điều kiện thuận lợi cho các tàu thuyền qua lại. Sở dĩ, cầu quay là do phần \ntrục chính có thể di chuyển được góc 90 độ.");
		dtrpnCuSngHn.setBounds(10, 63, 985, 74);
		add(dtrpnCuSngHn);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\songhan1.jpg"));
		lblNewLabel.setBounds(10, 148, 350, 156);
		add(lblNewLabel);
		
		JEditorPane dtrpnQuaNhiuNm = new JEditorPane();
		dtrpnQuaNhiuNm.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnQuaNhiuNm.setText("   Qua nhiều năm, cầu quay sông Hàn đã được điều chỉnh giờ giấc hoạt động. Tuy vẫn quay vào buổi tối \nnhưng thời gian khác nhau cho từng ngày, cụ thể như sau:"
				+ "\n\n   Thứ 2 đến thứ 6: Bắt đầu từ 0h45 phút, các hoạt động giao thông sẽ tạm ngưng. Tầm 1h sáng là thời gian \n"
				+ "cầu sông Hàn quay với nhịp giữa 90 độ để lộ ra 2 con đường cho tàu thủy qua lại. Tùy vào số lượng tàu ít \nhay nhiều, cầu sẽ quay lại vị trí ban đầu vào lúc 2h hoặc 4h sáng."
				+ "\n\n   Thứ 7 và chủ nhật: Vào thời điểm cuối tuần, nhu cầu du lịch Đà Nẵng nói chung và tham quan cầu sông \nHàn nói riêng tăng đột biến. Vì thế, chính quyền địa phương đã đẩy giờ quay cầu sớm hơn mọi khi. Từ 22h45, toàn bộ phương tiện giao thông sẽ ngừng di chuyển, đúng 23h cây cầu bắt đầu di chuyển và sau khoảng 60 \nphút sẽ quay lại vị trí ban đầu.");
		dtrpnQuaNhiuNm.setBounds(370, 132, 632, 198);
		add(dtrpnQuaNhiuNm);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\songhan2.jpg"));
		lblNewLabel_2.setBounds(10, 332, 440, 240);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\songhan3.png"));
		lblNewLabel_3.setBounds(499, 348, 440, 191);
		add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Địa chỉ:");
		lblNewLabel_4.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_4.setBounds(545, 560, 60, 37);
		add(lblNewLabel_4);
		
		JLabel lblNewLabel_4_1 = new JLabel("Cầu Sông Hàn, An Hải, Sơn Trà, Đà Nẵng");
		lblNewLabel_4_1.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		lblNewLabel_4_1.setBounds(608, 560, 331, 37);
		add(lblNewLabel_4_1);
		
		
	}
}
