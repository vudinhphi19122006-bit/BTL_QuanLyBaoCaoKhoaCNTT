import java.util.Date;
import java.util.List;

import com.sun.org.apache.regexp.internal.recompile;

public abstract class BaoCao {
	private String maBaoCao;
	private String tenBaoCao;
	private String linkTapTin;
	private Date ngayBaoCao;
	private List<SinhVien>dsSinhVien;
	private String tenGiangVienHD;
	private double diemBaoCao;
	
	public BaoCao(String ma, String ten, String link, Date ngay, List<SinhVien>dsSinhViens, String tenGV,  double diem) {
		this.setMaBaoCao(ma);
		this.setTenBaoCao(ten);
		this.setLinkTapTin(link);
		this.setNgayBaoCao(ngay);
		setDsSinhVien(dsSinhViens);
		this.tenGiangVienHD=tenGV;
		this.setDiemBaoCao(diem);
		
	}
	
	public boolean themSinhVien(SinhVien sv){
		if(sv == null){
			return false;
		}
		if(this.dsSinhVien.size()>=2){
			System.out.println("Giới hạn thành viên, tối đa 2 thành viên 1 nhóm.");
			return false;
		}
		
		for(SinhVien s: this.dsSinhVien){
			if(s.getMaSV().equalsIgnoreCase(sv.getMaSV())){
				System.out.println("Đã có trong nhóm>");
				return false;
			}
		}
		
		return this.dsSinhVien.add(sv);
	}
	
	public boolean xoaSinhVien(String maSV){
		for(SinhVien s: this.dsSinhVien){
			if(s.getMaSV().equalsIgnoreCase(maSV)){
				return this.dsSinhVien.remove(s);
			}
		}
		return false;
	}
	
	public abstract double tinhDiem();

	
	
	
	
	
	
	
	
	
	
	public String getTenGiangVienHD() {
		return tenGiangVienHD;
	}

	public void setTenGiangVienHD(String tenGiangVienHD) {
		this.tenGiangVienHD = tenGiangVienHD;
	}

	public List<SinhVien> getDsSinhVien() {
		return dsSinhVien;
	}

	public void setDsSinhVien(List<SinhVien> dsSinhVien) {
		if(dsSinhVien == null || dsSinhVien.size() >2) {
			throw new IllegalArgumentException(
					"Má»—i bÃ¡o cÃ¡o chá»‰ cÃ³ tá»‘i Ä‘a 2 sinh viÃªn!!");
		}
		this.dsSinhVien = dsSinhVien;
	}

	public String getTenBaoCao() {
		return tenBaoCao;
	}

	public void setTenBaoCao(String tenBaoCao) {
		this.tenBaoCao = tenBaoCao;
	}

	public String getMaBaoCao() {
		return maBaoCao;
	}

	public void setMaBaoCao(String maBaoCao) {
		this.maBaoCao = maBaoCao;
	}

	public Date getNgayBaoCao() {
		return ngayBaoCao;
	}

	public void setNgayBaoCao(Date ngayBaoCao) {
		this.ngayBaoCao = ngayBaoCao;
	}

	public String getLinkTapTin() {
		return linkTapTin;
	}

	public void setLinkTapTin(String linkTapTin) {
		this.linkTapTin = linkTapTin;
	}

	public double getDiemBaoCao() {
		return diemBaoCao;
	}

	public void setDiemBaoCao(double diemBaoCao) {
		this.diemBaoCao = diemBaoCao;
	}
}
