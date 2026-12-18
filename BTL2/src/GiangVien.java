

public class GiangVien {
	private String maGV;
	private String hoTenGV;
	private String hocHam;
	private String hocVi;
	private VaiTroHoiDong nhiemVu;
	
	public GiangVien(String ten, String hH, String hV, VaiTroHoiDong nVu){
		this.hoTenGV=ten;
		this.hocHam=hH;
		this.hocVi=hV;
		this.setNhiemVu(nVu);
	}

	public VaiTroHoiDong getNhiemVu() {
		return nhiemVu;
	}

	public void setNhiemVu(VaiTroHoiDong nhiemVu) {
		this.nhiemVu = nhiemVu;
	}

	public String getMaGV() {
		return maGV;
	}

	public void setMaGV(String maGV) {
		this.maGV = maGV;
	}
}
