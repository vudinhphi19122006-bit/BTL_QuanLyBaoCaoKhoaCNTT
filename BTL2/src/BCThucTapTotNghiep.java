import java.util.Date;
import java.util.List;


public class BCThucTapTotNghiep extends BaoCao{
	private String danhGiaTTTN;
	
	public BCThucTapTotNghiep(String ma, String ten, String link, Date ngay, List<SinhVien>dsSinhViens, String tenGV,  double diem, String danhGia){
		super(ma, ten, link, ngay, dsSinhViens, tenGV, diem);
		this.setDanhGiaTTTN(danhGia);  
	}
	
	@Override
	public double tinhDiem() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	public String getDanhGiaTTTN() {
		return danhGiaTTTN;
	}
	public void setDanhGiaTTTN(String danhGiaTTTN) {
		this.danhGiaTTTN = danhGiaTTTN;
	}
}
