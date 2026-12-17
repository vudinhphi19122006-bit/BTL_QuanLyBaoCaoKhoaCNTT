
public class SinhVien {
	private String maSV;
	private String ten;
	private String khoaHoc;
	private String gioiTinh;
	private int namSinh;
	private String chuyenNganh;
	
	public SinhVien(String ma, String ten, String khoa, String gioiTinh, int nam, String nganh) {
		this.setMaSV(ma);
		this.setTen(ten);
		this.setKhoaHoc(khoa);
		this.setGioiTinh(gioiTinh);
		this.setNamSinh(nam);
		this.setChuyenNganh(nganh);
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	public String getKhoaHoc() {
		return khoaHoc;
	}

	public void setKhoaHoc(String khoaHoc) {
		this.khoaHoc = khoaHoc;
	}

	public String getMaSV() {
		return maSV;
	}

	public void setMaSV(String maSV) {
		this.maSV = maSV;
	}

	public String getGioiTinh() {
		return gioiTinh;
	}

	public void setGioiTinh(String gioiTinh) {
		this.gioiTinh = gioiTinh;
	}

	public String getChuyenNganh() {
		return chuyenNganh;
	}

	public void setChuyenNganh(String chuyenNganh) {
		this.chuyenNganh = chuyenNganh;
	}

	public int getNamSinh() {
		return namSinh;
	}

	public void setNamSinh(int namSinh) {
		this.namSinh = namSinh;
	}
}
