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

public class HoaPhuThanh extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					HoaPhuThanh frame = new HoaPhuThanh();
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
	public HoaPhuThanh() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("HÒA PHÚ THÀNH");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(362, 11, 280, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnKhuDuLch = new JEditorPane();
		dtrpnKhuDuLch.setText("         Khu du lịch Hòa Phú Thành có địa chỉ tại QL14G, xã Hòa Phú, huyện Hoà Vang, thành phố Đà Nẵng. "
				+ " Sở hữu cho mình nhiều trò chơi cảm giác mạnh dưới nước siêu hấp dẫn nên từ lâu khu du lịch Hoà Phú Thành đã trở thành điểm đến cho rất nhiều du khách gần xa, đặc biệt là các bạn trẻ. "
				+ "Ghé thăm nơi đây, bạn sẽ được thả ga \ntrải nghiệm nhiều trò chơi, hoạt động hấp dẫn như trượt thác, chèo thuyền, tắm suối, massage cá,...");
		dtrpnKhuDuLch.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnKhuDuLch.setEditable(false);
		dtrpnKhuDuLch.setBounds(10, 62, 967, 57);
		add(dtrpnKhuDuLch);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\Hoaphuthanh1.jpg"));
		lblNewLabel.setBounds(10, 133, 300, 155);
		add(lblNewLabel);
		
		JEditorPane dtrpnCngVinSui_1 = new JEditorPane();
		dtrpnCngVinSui_1.setText("       Là khu du lịch với những trò chơi dưới nước mạo hiểm, ghé thăm khu du lịch Hòa Phú Thành vào thời điểm mùa hè để tránh nóng chắc chắn là rất tuyệt vời. "
				+ "Thực tế thời gian đẹp lý tưởng nhất để vui chơi tại đây cũng là \nvào mùa hè, cụ thể là từ tháng 6 đến tháng 9 trong năm. Lúc này thời tiết miền Trung có nắng ráo, trời trong xanh ít mưa nên rất thuận lợi để vui chơi.\n\n"
				+ "    Trò chơi hấp dẫn nhất tại khu du lịch Hòa Phú Thành chắc chắn là Trượt thác bằng xuồng cao su. Hoà Phú \nThành cũng là khu du lịch đầu tiên tại Việt Nam có trò chơi hấp dẫn này đó nha."
				+ " Mỗi xuồng cao su sẽ có sức \nchứa 2 người lớn cùng nhiều loại đồ bảo hộ.");
		dtrpnCngVinSui_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCngVinSui_1.setBounds(320, 132, 657, 167);
		add(dtrpnCngVinSui_1);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 310, 967, 2);
		add(separator_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\Hoaphuthanh2.jpg"));
		lblNewLabel_2.setBounds(10, 337, 445, 255);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\Hoaphuthanh3.jpg"));
		lblNewLabel_3.setBounds(494, 340, 470, 190);
		add(lblNewLabel_3);
		
		JEditorPane dtrpnHighwaygHo = new JEditorPane();
		dtrpnHighwaygHo.setText("Highway 14G, Hoà Phú, Hòa Vang, Việt Nam");
		dtrpnHighwaygHo.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnHighwaygHo.setBounds(566, 550, 315, 23);
		add(dtrpnHighwaygHo);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(504, 550, 72, 20);
		add(dtrpnaCh);
		
		JSeparator separator_1_1 = new JSeparator();
		separator_1_1.setBounds(10, 130, 967, 2);
		add(separator_1_1);
	}

}
