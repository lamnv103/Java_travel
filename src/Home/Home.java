package Home;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;

import Chat_sever.Chat_server;
import Chat_sever.chat_Travel;
import Setting.Setting;
import weather.UI_APP;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Panel;
import java.awt.Window;
import java.awt.Color;
import java.awt.BorderLayout;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JSeparator;

public class Home extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    public static JFrame frame;
    public static Setting setting;
    private JLabel lblNewLabel_title;
	public JButton ncaurong;
	public JButton nsonghan;
	public JButton ncauthuanphuoc;
	public JButton ntranthili;
	public JButton ncaunvt;
	private JButton ncautinhyeu;
	private JButton nbienmykhe;
	private JButton nchualinhung;
	private JButton nbaicatvang;
	private JButton nbaicochay;
	private JButton nbaideden;
	private JButton ndinhbanco;
	private JButton nSTvien;
	private JButton nhoaphuthanh;
	private JButton nghenhban;
	private JButton nyenngu;
	private JButton nmuinghe;
	private JButton nthantai;
	private JButton nbanahill;
	private JButton nsuoihoa;
	private JButton nlangme;
	private JButton ncongvien;
	private JButton nhoian;
	private JButton nkheram;


	
    public static Home1 home1;
    public static DVNhaHang dvnhahang;
    public static CauRong caurong;
    public static CauSongHan songhan;
    public static CauThuanPhuoc cauthuanphuoc;
    public static CauTranThiLy tranthili;
    public static CauNguyenVanTroi caunvt;
    public static CauTinhYeu cautinhyeu;
    public static BienMyKhe bienmykhe;
    public static ChuaLinhUng chualinhung;
    public static BaiCatVang baicatvang;
    public static BaiCoChay baicochay;
    public static BaiDaDen baidaden;
    public static DinhBanCo dinhbanco;
    public static SonTinhVien sontinvien;
    public static GhenhBan ghenhban;
    public static YenNgua yenngu;
    public static MuiNghe muinghe;
    public static NuiThanTai nuithantai;
    public static BaNaHills banahills;
    public static HoaPhuThanh hoaphuthanh;
    public static SuoiHoa suoihoa;
    public static LangMe langme;
    public static KheRam kheram;
    public static HoiAn hoian;
    public static CongVienAsia congvienasia;
    public static Chat_server chatserver;
    public static chat_Travel chattravel;
    public static UI_APP uiapp;
    
    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Home window = new Home();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     * @throws SQLException 
     */
    
    public Home() throws SQLException {
    	frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setBounds(100, 100, 1199, 815);
		frame.getContentPane().setLayout(null);
		home1 = new Home1(caurong);
		
		uiapp = new UI_APP();
		chattravel = new chat_Travel();
		setting = new Setting();
		dvnhahang = new DVNhaHang();
		caurong = new CauRong(); 
		songhan = new CauSongHan();
		cauthuanphuoc = new CauThuanPhuoc();
		tranthili = new CauTranThiLy();
		caunvt = new CauNguyenVanTroi();
		cautinhyeu = new CauTinhYeu();
		bienmykhe = new BienMyKhe();
		chualinhung = new ChuaLinhUng();
		baicatvang = new BaiCatVang();
		baicochay = new BaiCoChay();
		baidaden = new BaiDaDen();
		dinhbanco = new DinhBanCo();
		sontinvien = new SonTinhVien();
		ghenhban = new GhenhBan();
		yenngu = new YenNgua();
		muinghe = new MuiNghe();
		nuithantai = new NuiThanTai();
		banahills = new BaNaHills();
		hoaphuthanh = new HoaPhuThanh();
		suoihoa = new SuoiHoa();
		langme = new LangMe();
		kheram = new KheRam();
		hoian = new HoiAn();
		congvienasia = new CongVienAsia();

		
        // Tạo JPanel contentPane và đặt nó làm nội dung chính của JFrame
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null); // Sử dụng bố cục tự do
		frame.setContentPane(contentPane);
		
        JPanel panel = new JPanel();
        panel.setBounds(0, 103, 1183, 673);
        contentPane.add(panel);
        panel.setLayout(null);
		
        // Tạo JLabel với văn bản và định dạng
        JLabel lblNewLabel = new JLabel("Travel Within Reach");
        lblNewLabel.setFont(new Font("UTM A&S Graceland", Font.BOLD, 44));
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setBounds(411, 0, 383, 52); // Đặt vị trí và kích thước của JLabel
        contentPane.add(lblNewLabel);

        
        JSeparator separator = new JSeparator();
        separator.setBackground(new Color(255, 255, 255));
        separator.setBounds(0, 101, 1191, 2);
        contentPane.add(separator);
        
       
        JButton btnNewButton = new JButton("Trang chủ");
        btnNewButton.setForeground(new Color(255, 255, 255));
        btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 21));
        btnNewButton.setBackground(new Color(0, 64, 128));
        btnNewButton.setBounds(88, 64, 125, 35);
        btnNewButton.setBorderPainted(false);  // Bỏ viền của nút
        btnNewButton.setOpaque(true);
        btnNewButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(true);
				setting.setVisible(false);
				home1.setVisible(false);
				chattravel.setVisible(false);
				uiapp.setVisible(false);
				frame.getContentPane().add(panel);
				
			}
		});
        frame.getContentPane().add(btnNewButton);

        JButton btnNewButton_1 = new JButton("Thời tiết");
        btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 21));
        btnNewButton_1.setForeground(new Color(255, 255, 255));
        btnNewButton_1.setBackground(new Color(0, 64, 128));
        btnNewButton_1.setBounds(385, 63, 125, 35);
        btnNewButton_1.setBorderPainted(false);  // Bỏ viền của nút
        btnNewButton_1.setOpaque(true);
        btnNewButton_1.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				setting.setVisible(false);
				uiapp.setVisible(true);
				home1.setVisible(false);
				chattravel.setVisible(false);
				frame.getContentPane().add(uiapp);
				
			}
		});
        contentPane.add(btnNewButton_1);


        JButton btnNewButton_2 = new JButton("Trò chuyện");
        btnNewButton_2.setForeground(new Color(255, 255, 255));
        btnNewButton_2.setFont(new Font("Times New Roman", Font.BOLD, 21));
        btnNewButton_2.setBackground(new Color(0, 64, 128));
        btnNewButton_2.setBounds(675, 63, 135, 35);
        btnNewButton_2.setBorderPainted(false);
        btnNewButton_2.setOpaque(true);
        btnNewButton_2.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				chattravel.setVisible(true);
				home1.setVisible(false);
				setting.setVisible(false);
				uiapp.setVisible(false);
				frame.getContentPane().add(chattravel);
				
			}
		});
        contentPane.add(btnNewButton_2);
        
        
        JButton btnNewButton_3 = new JButton("Cài đặt");
        btnNewButton_3.setFont(new Font("Times New Roman", Font.BOLD, 21));
        btnNewButton_3.setForeground(new Color(255, 255, 255));
        btnNewButton_3.setBackground(new Color(0, 64, 128));
        btnNewButton_3.setBounds(963, 64, 125, 35);
        btnNewButton_3.setBorderPainted(false);  // Bỏ viền của nút
        btnNewButton_3.setOpaque(true);
        btnNewButton_3.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				setting.setVisible(true);
				dvnhahang.setVisible(true);
				home1.setVisible(false);
				chattravel.setVisible(false);
				uiapp.setVisible(false);
				frame.getContentPane().add(setting);
				
			}
		});
        frame.getContentPane().add(btnNewButton_3);

        // Tạo JLabel với màu nền khác và kích thước
        lblNewLabel_title = new JLabel();
        lblNewLabel_title.setForeground(new Color(255, 255, 255));
        lblNewLabel_title.setBackground(new Color(0, 64, 128));
        lblNewLabel_title.setOpaque(true); // Đặt JLabel có màu nền
        lblNewLabel_title.setBounds(0, 0, 1191, 103); // Đặt kích thước của JLabel
        contentPane.add(lblNewLabel_title);
        
        // Cầu rồng
        ncaurong = new JButton("");
        ncaurong.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\caurong.jpg"));
        ncaurong.setBounds(10, 11, 185, 155);
	    ncaurong.setOpaque(true);
	    ncaurong.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	    		try {
					home1 = new Home1(caurong);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(ncaurong);
        
        // sông hàn
        nsonghan = new JButton("");
        nsonghan.setBackground(new Color(0, 0, 0));
        nsonghan.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\causonghan.jpg"));
        nsonghan.setBounds(205, 11, 185, 155);
        nsonghan.setOpaque(true);
        nsonghan.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(songhan);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nsonghan);
        //cau thuan phuoc
        ncauthuanphuoc = new JButton("");
        ncauthuanphuoc.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\cauthuanphuoc.jpg"));
        ncauthuanphuoc.setBounds(400, 11, 185, 155);
        ncauthuanphuoc.setOpaque(true);
        ncauthuanphuoc.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(cauthuanphuoc);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(ncauthuanphuoc);
        // cau tran thi li
        ntranthili = new JButton("");
        ntranthili.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\tranthili.jpg"));
        ntranthili.setBounds(595, 11, 185, 155);
        ntranthili.setOpaque(true);
        ntranthili.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(tranthili);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(ntranthili);
        // cau nvt
        ncaunvt = new JButton("");
        ncaunvt.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\Nguyenvantroi.jpg"));
        ncaunvt.setBounds(790, 11, 185, 155);
        ncaunvt.setOpaque(true);
        ncaunvt.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(caunvt);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(ncaunvt);
        // cau tinh yeu
        ncautinhyeu = new JButton("");
        ncautinhyeu.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\cautinhyeu.jpg"));
        ncautinhyeu.setBounds(985, 11, 185, 155);
        ncautinhyeu.setOpaque(true);
        ncautinhyeu.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(cautinhyeu);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(ncautinhyeu);
        
        // bien Mỹ khê
        nbienmykhe = new JButton("");
        nbienmykhe.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\mykhe.jpg"));
        nbienmykhe.setOpaque(true);
        nbienmykhe.setBounds(10, 177, 185, 155);
        nbienmykhe.setOpaque(true);
        nbienmykhe.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(bienmykhe);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nbienmykhe);
        

        
        //chùa linh ứng
        nchualinhung = new JButton("");
        nchualinhung.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\chualinhung.jpg"));
        nchualinhung.setOpaque(true);
        nchualinhung.setBounds(205, 177, 185, 155);
        nchualinhung.setOpaque(true);
        nchualinhung.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(chualinhung);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nchualinhung);
        
        // Bai cát vàng
        nbaicatvang = new JButton("");
        nbaicatvang.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baicatvang.jpg"));
        nbaicatvang.setOpaque(true);
        nbaicatvang.setBounds(400, 177, 185, 155);
        nbaicatvang.setOpaque(true);
        nbaicatvang.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(baicatvang);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nbaicatvang);
        
        // dai cỏ cháy
        nbaicochay = new JButton("");
        nbaicochay.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baichay.jpg"));
        nbaicochay.setOpaque(true);
        nbaicochay.setBounds(595, 177, 185, 155);
        nbaicochay.setOpaque(true);
        nbaicochay.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(baicochay);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nbaicochay);
        
        nbaideden = new JButton("");
        nbaideden.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\baidaden.jpg"));
        nbaideden.setOpaque(true);
        nbaideden.setBounds(790, 177, 185, 155);
        nbaideden.setOpaque(true);
        nbaideden.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(baidaden);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nbaideden);
        
        // dỉnh bàn cờ
        ndinhbanco = new JButton("");
        ndinhbanco.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\banco.jpg"));
        ndinhbanco.setOpaque(true);
        ndinhbanco.setBounds(985, 177, 185, 155);
        ndinhbanco.setOpaque(true);
        ndinhbanco.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(dinhbanco);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(ndinhbanco);
        
        // Sơn tịnh viên 
        nSTvien = new JButton("");
        nSTvien.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\STtinhvien.jpg"));
        nSTvien.setOpaque(true);
        nSTvien.setBounds(10, 343, 185, 155);
        nSTvien.setOpaque(true);
        nSTvien.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(sontinvien);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nSTvien);
        

        // Ghềnh bàn 
        nghenhban = new JButton("");
        nghenhban.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\ghenhban.jpg"));
        nghenhban.setOpaque(true);
        nghenhban.setBounds(205, 343, 185, 155);
        nghenhban.setOpaque(true);
        nghenhban.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(ghenhban);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nghenhban);
        
        nyenngu = new JButton("");
        nyenngu.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\yenngu.jpg"));
        nyenngu.setOpaque(true);
        nyenngu.setBounds(400, 343, 185, 155);
        nyenngu.setOpaque(true);
        nyenngu.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(yenngu);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nyenngu);
        
        nmuinghe = new JButton("");
        nmuinghe.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\muighe.jpg"));
        nmuinghe.setOpaque(true);
        nmuinghe.setBounds(595, 343, 185, 155);
        nmuinghe.setOpaque(true);
        nmuinghe.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(muinghe);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nmuinghe);
        
        nthantai = new JButton("");
        nthantai.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\nuithantai.jpg"));
        nthantai.setOpaque(true);
        nthantai.setBounds(790, 343, 185, 155);
        nthantai.setOpaque(true);
        nthantai.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(nuithantai);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nthantai);
        
        nbanahill = new JButton("");
        nbanahill.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\bân.jpg"));
        nbanahill.setOpaque(true);
        nbanahill.setBounds(985, 343, 185, 155);
        nbanahill.setOpaque(true);
        nbanahill.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(banahills);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nbanahill);
        
        // hòa phú thành
        nhoaphuthanh = new JButton("");
        nhoaphuthanh.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\Hoaphuthanh.jpg"));
        nhoaphuthanh.setOpaque(true);
        nhoaphuthanh.setOpaque(true);
        nhoaphuthanh.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(hoaphuthanh);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        nhoaphuthanh.setBounds(10, 509, 185, 155);

        panel.add(nhoaphuthanh);
        
        nsuoihoa = new JButton("");
        nsuoihoa.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\suoihoa.jpg"));
        nsuoihoa.setOpaque(true);
        nsuoihoa.setBounds(205, 509, 185, 155);
        nsuoihoa.setOpaque(true);
        nsuoihoa.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(suoihoa);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nsuoihoa);
        
        nlangme = new JButton("");
        nlangme.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\langme.jpg"));
        nlangme.setOpaque(true);
        nlangme.setBounds(400, 509, 185, 155);
        nlangme.setOpaque(true);
        nlangme.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(langme);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nlangme);
        
        nkheram = new JButton("");
        nkheram.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\kheram.jpg"));
        nkheram.setOpaque(true);
        nkheram.setBounds(595, 509, 185, 155);
        nkheram.setOpaque(true);
        nkheram.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(kheram);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nkheram);
        
        nhoian = new JButton("");
        nhoian.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\hoian.jpg"));
        nhoian.setOpaque(true);
        nhoian.setBounds(790, 509, 185, 155);
        nhoian.setOpaque(true);
        nhoian.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(hoian);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(nhoian);
        
        ncongvien = new JButton("");
        ncongvien.setIcon(new ImageIcon("D:\\Ki2Nam1\\DACS1\\DACS_1\\src\\icon\\cong vien.jpg"));
        ncongvien.setOpaque(true);
        ncongvien.setBounds(985, 509, 185, 155);
        ncongvien.setOpaque(true);
        ncongvien.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            panel.setVisible(false);
	            try {
					home1 = new Home1(congvienasia);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	            home1.setVisible(true);
	            frame.getContentPane().add(home1);
	        }
	    });
        panel.add(ncongvien);
         
        frame.setLocationRelativeTo(null);
    }
   
}