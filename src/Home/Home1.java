
package Home;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.JEditorPane;
import javax.swing.JTextPane;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.ImageIcon;

public class Home1 extends JPanel {
	public static Home1 home1 = new Home1();
	

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static JLabel LBCS;
	public static Home home;
	public static JPanel CS;
	public static NhaHang nhahang;
	public static KhachSan khachsan;
	public CauSongHan songhan;
	public CauRong caurong;
	public CauThuanPhuoc cauthuanphuoc;
	public CauTranThiLy tranthili;
	public CauNguyenVanTroi caunvt;
	public CauTinhYeu cautinhyeu;
	public BienMyKhe bienmykhe;
    public ChuaLinhUng chualinhung;
    public BaiCatVang baicatvang;
    public BaiCoChay baicochay;
    public BaiDaDen baidaden;
    public DinhBanCo dinhbanco;
	public SonTinhVien sontinhvien;
	public GhenhBan ghenhban;
	public YenNgua yenngu;
	public MuiNghe muinghe;
	public NuiThanTai nuithantai;
	public BaNaHills banahills;
	public HoaPhuThanh hoaphuthanh;
	public SuoiHoa suoihoa;
	public LangMe langme;
	public KheRam kheram;
	public HoiAn hoian;
	public CongVienAsia congvienasia;
	


	public Home1(Home1 home1) throws SQLException {
		super();
		this.home1 = home1;
		createUI();
	}

	public Home1(CauRong cr) throws SQLException {
		this.caurong = cr;
		createUI();
	}
	
	public Home1(CauSongHan csh) throws SQLException {
		this.songhan = csh;
		createUI();
	}
	public Home1(CauThuanPhuoc ctp) throws SQLException {
		this.cauthuanphuoc = ctp;
		createUI();
	}
	public Home1(CauTranThiLy ttl) throws SQLException {
		this.tranthili = ttl;
		createUI();
	}
	public Home1(CauNguyenVanTroi nvt) throws SQLException {
		this.caunvt = nvt;
		createUI();
	}
	public Home1(CauTinhYeu ty) throws SQLException {
		this.cautinhyeu = ty;
		createUI();
	}
	
	public Home1(BienMyKhe bmk) throws SQLException {
		this.bienmykhe = bmk;
		createUI();
	}
	
	public Home1(ChuaLinhUng clu) throws SQLException {
		this.chualinhung = clu;
		createUI();
	}
	
	public Home1(BaiCatVang bcv) throws SQLException {
		this.baicatvang = bcv;
		createUI();
	}
	
	public Home1(BaiCoChay bcc) throws SQLException {
		this.baicochay = bcc;
		createUI();
	}
	
	public Home1(BaiDaDen bdd) throws SQLException {
		this.baidaden = bdd;
		createUI();
	}
	
	public Home1(DinhBanCo dbc) throws SQLException {
		this.dinhbanco = dbc;
		createUI();
	}
	
	public Home1(SonTinhVien stv) throws SQLException{
		this.sontinhvien = stv;
		createUI();
	}
	
	public Home1(GhenhBan gb) throws SQLException{
		this.ghenhban = gb;
		createUI();
	}
	
	public Home1 (YenNgua yn) throws  SQLException{
		this.yenngu = yn;
		createUI();
	}
	
	public Home1 (MuiNghe mg) throws SQLException{
		this.muinghe = mg;
		createUI();
	}
	
	public Home1 (NuiThanTai ntt) throws SQLException{
		this.nuithantai = ntt;
		createUI();
	}
	
	public Home1 (BaNaHills bnh) throws SQLException{
		this.banahills = bnh;
		createUI();
	}
	
	public Home1(HoaPhuThanh hoaphuthanh)throws SQLException {
		this.hoaphuthanh = hoaphuthanh;
		createUI();
	}
	
	public Home1 (SuoiHoa suoiho) throws SQLException{
		this.suoihoa = suoiho;
		createUI();
	}
	
		
	public Home1 (LangMe langm) throws SQLException{
		this.langme = langm;
		createUI();
	}
	
	public Home1 (KheRam kheram) throws SQLException{
		this.kheram = kheram;
		createUI();
	}
	
	public Home1 (HoiAn hoian) throws SQLException{
		this.hoian = hoian;
		createUI();
	}
	
	public Home1 (CongVienAsia congvienasia) throws SQLException{
		this.congvienasia = congvienasia;
		createUI();
	}


	
	
	
	public Home1() {
		
	}

	
	public void createUI() throws SQLException {
		setBounds(0, 103, 1183, 673);
		setBorder(new EmptyBorder(5, 5, 5, 5));
		setLayout(null);

		LBCS = new JLabel("");
		LBCS.setBackground(new Color(0, 64, 128));
		LBCS.setOpaque(true);
		LBCS.setBounds(0, 0, 197, 608);
		add(LBCS);

		nhahang = new NhaHang();
		khachsan = new KhachSan();
		
		if (caurong != null) {
			System.out.println("Open Caurong");
			add(caurong); // Thêm `caurong` vào `home` nếu cần
		} else if (songhan != null) {
			add(songhan); // Thêm `caurong` vào `home` nếu cần
		} else if(cauthuanphuoc != null) {
			add(cauthuanphuoc);
		}	else if(tranthili != null) {
			add(tranthili);
		}else if(caunvt != null) {
			add(caunvt);
		}else if(cautinhyeu != null) {
			add(cautinhyeu);
		}else if(bienmykhe != null) {
			add(bienmykhe);
		}else if(chualinhung != null) {
			add(chualinhung);
		}else if(baicatvang != null) {
			add(baicatvang);
		}else if(baicochay != null) {
			add(baicochay);
		}else if(baidaden != null) {
			add(baidaden);
		}else if(dinhbanco != null) {
			add(dinhbanco);
		}else if(sontinhvien != null) {
			add(sontinhvien);
		}else if(ghenhban != null) {
			add(ghenhban);
		}else if(yenngu != null) {
			add(yenngu);
		}else if(muinghe != null) {
			add(muinghe);
		}else if(nuithantai != null) {
			add(nuithantai);
		}else if(banahills != null) {
			add(banahills);
		}else if(hoaphuthanh != null) {
			add(hoaphuthanh);
		}else if(suoihoa != null) {
			add(suoihoa);
		}else if(langme != null) {
			add(langme);
		}else if(kheram != null) {
			add(kheram);
		}else if(hoian != null) {
			add(hoian);
		}else if(congvienasia != null) {
			add(congvienasia);
		}
		
		JPanel panel = new JPanel();
		panel.setBounds(196, 0, 987, 608);
		add(panel);

		JButton btnNewButton = new JButton("Thông tin");
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
		btnNewButton.setBackground(new Color(0, 64, 128));
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBounds(0, 33, 197, 90);
		btnNewButton.setBorderPainted(false);
		btnNewButton.setContentAreaFilled(false);
		btnNewButton.setOpaque(true);
		btnNewButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				nhahang.setVisible(false);
				khachsan.setVisible(false);
				if (caurong != null) {
					System.out.println("Open Caurong");
					add(caurong); // Thêm `caurong` vào `home` nếu cần
					caurong.setVisible(true);
				} else if (songhan != null) {
					System.out.println("Open Songhan");
					add(songhan); // Thêm `caurong` vào `home` nếu cần
					songhan.setVisible(true);
				}else if (cauthuanphuoc != null) {
					System.out.println("Open Thuanphuoc");
					add(cauthuanphuoc); // Thêm `caurong` vào `home` nếu cần
					cauthuanphuoc.setVisible(true);
				}else if (tranthili != null) {
					System.out.println("Open tran thi li");
					add(tranthili); // Thêm `caurong` vào `home` nếu cần
					tranthili.setVisible(true);
				}else if (caunvt != null) {
					System.out.println("Open cau nguyen van troi");
					add(caunvt); // Thêm `caurong` vào `home` nếu cần
					caunvt.setVisible(true);
				}else if (cautinhyeu != null) {
					System.out.println("Open cau tinh yêu");
					add(cautinhyeu); // Thêm `caurong` vào `home` nếu cần
					cautinhyeu.setVisible(true);
				}else if (bienmykhe != null) {
					System.out.println("Open bien my khe");
					add(bienmykhe); // Thêm `caurong` vào `home` nếu cần
					bienmykhe.setVisible(true);
				}else if (chualinhung != null) {
					System.out.println("Open chùa linh ứng");
					add(chualinhung); // Thêm `caurong` vào `home` nếu cần
					chualinhung.setVisible(true);
				}else if (baicatvang != null) {
					System.out.println("Open bãi cát vàng");
					add(baicatvang); // Thêm `caurong` vào `home` nếu cần
					baicatvang.setVisible(true);
				}else if (baicochay != null) {
					System.out.println("Open bãi cỏ cháy");
					add(baicochay); // Thêm `caurong` vào `home` nếu cần
					baicochay.setVisible(true);
				}else if (baidaden != null) {
					System.out.println("Open bãi đá đen");
					add(baidaden); // Thêm `caurong` vào `home` nếu cần
					baidaden.setVisible(true);
				}else if (dinhbanco != null) {
					System.out.println("Open đỉnh bàn cờ");
					add(dinhbanco); // Thêm `caurong` vào `home` nếu cần
					dinhbanco.setVisible(true);
				}else if (sontinhvien != null) {
					System.out.println("Open Sơn tịnh viên");
					add(sontinhvien); // Thêm `caurong` vào `home` nếu cần
					sontinhvien.setVisible(true);
				}else if (ghenhban != null) {
					System.out.println("Open Ghềnh bàn");
					add(ghenhban); // Thêm `caurong` vào `home` nếu cần
					ghenhban.setVisible(true);
				}else if (yenngu != null) {
					System.out.println("Open yen ngựa");
					add(yenngu); 
					yenngu.setVisible(true);
				}else if (muinghe != null) {
					System.out.println("Open yen ngựa");
					add(muinghe); 
					muinghe.setVisible(true);
				}else if (nuithantai != null) {
					System.out.println("Open yen ngựa");
					add(nuithantai); // Thêm `caurong` vào `home` nếu cần
					nuithantai.setVisible(true);
				}else if (banahills != null) {
					System.out.println("Open yen ngựa");
					add(banahills); // Thêm `caurong` vào `home` nếu cần
					banahills.setVisible(true);
				}else if (hoaphuthanh != null) {
					System.out.println("Open yen ngựa");
					add(hoaphuthanh); // Thêm `caurong` vào `home` nếu cần
					hoaphuthanh.setVisible(true);
				}else if (suoihoa != null) {
					System.out.println("Open yen ngựa");
					add(suoihoa); // Thêm `caurong` vào `home` nếu cần
					suoihoa.setVisible(true);
				}else if (langme != null) {
					System.out.println("Open yen ngựa");
					add(langme); // Thêm `caurong` vào `home` nếu cần
					langme.setVisible(true);
				}else if (kheram != null) {
					System.out.println("Open yen ngựa");
					add(kheram); // Thêm `caurong` vào `home` nếu cần
					kheram.setVisible(true);
				}else if (hoian != null) {
					System.out.println("Open yen ngựa");
					add(hoian); // Thêm `caurong` vào `home` nếu cần
					hoian.setVisible(true);
				}else if (congvienasia != null) {
					System.out.println("Open yen ngựa");
					add(congvienasia); // Thêm `caurong` vào `home` nếu cần
					congvienasia.setVisible(true);
				}
			}

		});

		LBCS.add(btnNewButton);

		JButton btnNhHng = new JButton("Nhà hàng");
		btnNhHng.setFont(new Font("Times New Roman", Font.BOLD, 16));
		btnNhHng.setBackground(new Color(0, 64, 128));
		btnNhHng.setForeground(new Color(255, 255, 255));
		btnNhHng.setBounds(0, 134, 197, 90);
		btnNhHng.setBorderPainted(false);
		btnNhHng.setContentAreaFilled(false);
		btnNhHng.setOpaque(true);
		btnNhHng.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				nhahang.setVisible(true);
				khachsan.setVisible(false);
				if (caurong != null) {
					caurong.setVisible(false);
				} else if (songhan != null) {
					songhan.setVisible(false);
				}else if(cauthuanphuoc != null) {
					cauthuanphuoc.setVisible(false);
				}else if(tranthili != null) {
					tranthili.setVisible(false);
				}else if(caunvt != null) {
					caunvt.setVisible(false);
				}else if(cautinhyeu != null) {
					cautinhyeu.setVisible(false);
				}else if(bienmykhe != null) {
					bienmykhe.setVisible(false);
				}else if(chualinhung != null) {
					chualinhung.setVisible(false);
				}else if(baicatvang != null) {
					baicatvang.setVisible(false);
				}else if(baicochay != null) {
					baicochay.setVisible(false);
				}else if(baidaden != null) {
					baidaden.setVisible(false);
				}else if(dinhbanco != null) {
					dinhbanco.setVisible(false);
				}else if(sontinhvien != null) {
					sontinhvien.setVisible(false);
				}else if(ghenhban != null) {
					ghenhban.setVisible(false);
				}else if(yenngu != null) {
					yenngu.setVisible(false);
				}else if(muinghe != null) {
					muinghe.setVisible(false);
				}else if(nuithantai != null) {
					nuithantai.setVisible(false);
				}else if(banahills != null) {
					banahills.setVisible(false);
				}else if(hoaphuthanh != null) {
					hoaphuthanh.setVisible(false);
				}else if(suoihoa != null) {
					suoihoa.setVisible(false);
				}else if(langme != null) {
					langme.setVisible(false);
				}else if(kheram != null) {
					kheram.setVisible(false);
				}else if(hoian != null) {
					hoian.setVisible(false);
				}else if(congvienasia != null) {
					congvienasia.setVisible(false);
				}
				
				add(nhahang);
			}

		});
		LBCS.add(btnNhHng);

		JButton btnKhchSn = new JButton("Khách sạn ");
		btnKhchSn.setFont(new Font("Times New Roman", Font.BOLD, 16));
		btnKhchSn.setBackground(new Color(0, 64, 128));
		btnKhchSn.setForeground(new Color(255, 255, 255));
		btnKhchSn.setBounds(0, 235, 197, 90);
		btnKhchSn.setBorderPainted(false);
		btnKhchSn.setContentAreaFilled(false);
		btnKhchSn.setOpaque(true);
		btnKhchSn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				panel.setVisible(false);
				nhahang.setVisible(false);
				khachsan.setVisible(true);
				if (caurong != null) {
					caurong.setVisible(false);
				} else if (songhan != null) {
					songhan.setVisible(false);
				}else if(cauthuanphuoc != null) {
					cauthuanphuoc.setVisible(false);
				}else if(tranthili != null) {
					tranthili.setVisible(false);
				}else if(caunvt != null) {
					caunvt.setVisible(false);
				}else if(cautinhyeu != null) {
					cautinhyeu.setVisible(false);
				}else if(bienmykhe !=  null) {
					bienmykhe.setVisible(false);
				}else if(chualinhung != null) {
					chualinhung.setVisible(false);
				}else if(baicatvang != null) {
					baicatvang.setVisible(false);
				}else if(baicochay != null) {
					baicochay.setVisible(false);
				}else if(baidaden != null) {
					baidaden.setVisible(false);
				}else if(dinhbanco != null) {
					dinhbanco.setVisible(false);
				}else if(sontinhvien != null) {
					sontinhvien.setVisible(false);
				}else if(ghenhban != null) {
					ghenhban.setVisible(false);
				}else if(yenngu != null) {
					yenngu.setVisible(false);
				}else if(muinghe != null) {
					muinghe.setVisible(false);
				}else if(nuithantai != null) {
					nuithantai.setVisible(false);
				}else if(banahills != null) {
					banahills.setVisible(false);
				}else if(hoaphuthanh != null) {
					hoaphuthanh.setVisible(false);
				}else if(suoihoa != null) {
					suoihoa.setVisible(false);
				}else if(langme != null) {
					langme.setVisible(false);
				}else if(kheram != null) {
					kheram.setVisible(false);
				}else if(hoian != null) {
					hoian.setVisible(false);
				}else if(congvienasia != null) {
					congvienasia.setVisible(false);
				}
				
				
				add(khachsan);

			}

		});
		LBCS.add(btnKhchSn);

//		JButton btnTourDuLch = new JButton("Tour du lịch");
//		btnTourDuLch.setFont(new Font("Times New Roman", Font.BOLD, 16));
//		btnTourDuLch.setBackground(new Color(0, 64, 128));
//		btnTourDuLch.setForeground(new Color(255, 255, 255));
//		btnTourDuLch.setBounds(0, 336, 197, 90);
//		btnTourDuLch.setBorderPainted(false);
//		btnTourDuLch.setContentAreaFilled(false);
//		LBCS.add(btnTourDuLch);

		JLabel lblNewLabel_5 = new JLabel("");
		lblNewLabel_5.setBackground(new Color(0, 64, 128));
		lblNewLabel_5.setOpaque(true);
		lblNewLabel_5.setBounds(0, 610, 1200, 63);
		add(lblNewLabel_5);

	}
}
