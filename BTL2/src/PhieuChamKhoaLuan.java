
public class PhieuChamKhoaLuan {
	private GiangVien thanhVienCham;
	private BCKhoaLuan khoaLuan;
	private String nhanXet;
	private double diem;
	
	public PhieuChamKhoaLuan(GiangVien tvc, BCKhoaLuan kl, String nxet, double diem){
		this.thanhVienCham=tvc;
		this.khoaLuan=kl;
		this.setNhanXet(nxet);
		this.setDiem(diem);
	}

	public double getDiem() {
		return diem;
	}

	public void setDiem(double diem) {
		this.diem = diem;
	}

	public String getNhanXet() {
		return nhanXet;
	}

	public void setNhanXet(String nhanXet) {
		this.nhanXet = nhanXet;
	}
}
