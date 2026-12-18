import java.util.Date;
import java.util.List;


public class HoiDongBaoVe {
	private List<BCKhoaLuan>dsKhoaLuan;
	private Date ngayDHLamViec;
	private List<ThanhVienHoiDong>dsThanhVien;
	
	public HoiDongBaoVe(List<BCKhoaLuan> dskl, Date ngay, List<ThanhVienHoiDong> dsThanhVien) {
	    this.ngayDHLamViec = ngay;
	    setDsKhoaLuan(dskl);
	    setDsThanhVien(dsThanhVien);
	}
	
	public boolean themThanhVien(ThanhVienHoiDong tv){
		if(tv == null){
			return false;
		}
		
		if(dsThanhVien.size()>=5){
			System.out.println("Đạt giới hạn số lượng thành viên (5người)");
			return false;
		}
		
		for(GiangVien gv :this.dsThanhVien){
			if(gv.getMaGV().equalsIgnoreCase(tv.getMaGV())){
				System.out.println("Đã trong Hội Đồng.");
				return false;
			}
		}
		
		return dsThanhVien.add(tv);
	}
	
	public boolean themKhoaLuan(BCKhoaLuan kl) {
        if (kl == null) {
            return false;
        }
        for (BCKhoaLuan item : this.dsKhoaLuan) {
            if (item.getMaBaoCao().equalsIgnoreCase(kl.getMaBaoCao())) {
                return false;
            }
        }
        this.dsKhoaLuan.add(kl);
        return true;
    }
	
	public boolean kiemTraDKHL(){
		int soLuong = this.dsThanhVien.size();
		if (soLuong < 3 || soLuong > 5){
			return false;
		}
		boolean coChuTich = false;
		boolean coThuKy = false;
		boolean coPhanBien = false;
		
		for(ThanhVienHoiDong tv : this.dsThanhVien){
			VaiTroHoiDong role = tv.getNhiemVu();
			if(role == VaiTroHoiDong.Chu_Tich) coChuTich=true;
			if(role == VaiTroHoiDong.Thu_Ky) coThuKy=true;
			if(role == VaiTroHoiDong.Phan_Bien) coPhanBien=true;
		}
		return coChuTich && coThuKy && coPhanBien;
	}
	

	public List<BCKhoaLuan> getDsKhoaLuan() {
		return dsKhoaLuan;
	}

	public void setDsKhoaLuan(List<BCKhoaLuan> dsKhoaLuan) {
		this.dsKhoaLuan = dsKhoaLuan;
	}

	public List<ThanhVienHoiDong> getDsThanhVien() {
		return dsThanhVien;
	}

	public void setDsThanhVien(List<ThanhVienHoiDong> dsThanhVien) {
		this.dsThanhVien = dsThanhVien;
	}
}
