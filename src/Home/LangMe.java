package Home;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JEditorPane;
import java.awt.Font;
import javax.swing.JSeparator;
import java.awt.Color;
import javax.swing.ImageIcon;

public class LangMe extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LangMe frame = new LangMe();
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
	public LangMe() {
		setBackground(new Color(255, 255, 255));
		setBounds(196, 0, 987, 608);
		setLayout(null);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\langme3.jpg"));
		lblNewLabel_3.setBounds(494, 345, 470, 190);
		add(lblNewLabel_3);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\langme2.jpg"));
		lblNewLabel_2.setBounds(10, 342, 445, 255);
		add(lblNewLabel_2);
		
		JEditorPane dtrpnHighwaygHo = new JEditorPane();
		dtrpnHighwaygHo.setText("Làng Mê, Ven sông, Bầu Bàng, cu đê, Đà Nẵng 50810, Việt Nam");
		dtrpnHighwaygHo.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnHighwaygHo.setBounds(566, 558, 380, 23);
		add(dtrpnHighwaygHo);
		
		JEditorPane dtrpnCngVinSui_1 = new JEditorPane();
		dtrpnCngVinSui_1.setText("   Du khách đến với Làng Mê thực sự hòa mình trong không gian xanh mát của cây cỏ, bầu không khí trong lành. "
				+ "Làng Mê tách biệt khỏi khu dân cư nên không ồn ào, không có tiếng xe cộ, không khói bụi. "
				+ "Đến Làng Mê các \nngày trong tuần du khách hoàn toàn được thư giãn. Tận hưởng không gian xanh, yên tĩnh, trầm lắng là đặc trưng của Làng Mê.\n"
				+ "\n  Sử dụng lều với sức chứa từ 4 -5 người, 2 lớp chống mưa gió và côn trùng. Trang bị đầy đủ chăn gối sạch sẽ để du khách có trải nghiệm thoải mái nhất.");
		dtrpnCngVinSui_1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnCngVinSui_1.setBounds(320, 150, 657, 147);
		add(dtrpnCngVinSui_1);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\langme1.jpg"));
		lblNewLabel.setBounds(10, 149, 300, 155);
		add(lblNewLabel);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 315, 967, 2);
		add(separator_1);
		
		JSeparator separator_1_1 = new JSeparator();
		separator_1_1.setBounds(10, 147, 967, 2);
		add(separator_1_1);
		
		JEditorPane dtrpnTmRiXa = new JEditorPane();
		dtrpnTmRiXa.setText("    Sở dĩ khu du lịch có cái tên mỹ miều này là nơi đây quanh năm có muôn hoa khoe sắc, tựa như một bức tranh tuyệt đẹp. Suối Hoa nằm sâu giữa đại ngàn, quanh năm được cây cối xanh tươi bạt ngàn bao bọc. Tất cả mang lại cho Suối Hoa một sắc thái du lịch khác biệt và rất đáng để khám phá. Không khí trong lành, mát mẻ nơi đây sẽ đưa du khách “chạy trốn” khỏi nơi thành thị xô bồ, bon chen và đông đúc.");
		dtrpnTmRiXa.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		dtrpnTmRiXa.setEditable(false);
		dtrpnTmRiXa.setBounds(10, 72, 967, 67);
		add(dtrpnTmRiXa);
		
		JLabel lblNewLabel_1 = new JLabel("LÀNG MÊ");
		lblNewLabel_1.setForeground(new Color(0, 0, 128));
		lblNewLabel_1.setFont(new Font("UTM Ambrose", Font.BOLD, 30));
		lblNewLabel_1.setBounds(420, 11, 161, 49);
		add(lblNewLabel_1);
		
		JEditorPane dtrpnaCh = new JEditorPane();
		dtrpnaCh.setText("Địa chỉ: ");
		dtrpnaCh.setFont(new Font("Times New Roman", Font.BOLD, 15));
		dtrpnaCh.setBounds(494, 558, 72, 20);
		add(dtrpnaCh);
	}

}
