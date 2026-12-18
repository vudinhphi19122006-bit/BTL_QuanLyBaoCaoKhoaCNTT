import java.util.Date;
import java.util.List;


public class BCKhoaLuan extends BaoCao{
	private double tiLeDaoVan;
	private String danhGiaGVPB;
	
	public BCKhoaLuan(String ma, String ten, String link, Date ngay, List<SinhVien>dsSinhViens, String tenGV,  double diem, double daoVan,String GVPB){
		super(ma, ten, link, ngay, dsSinhViens, tenGV, diem);
		this.setTiLeDaoVan(daoVan);
		this.danhGiaGVPB=GVPB;
	}

	
	@Override
	public double tinhDiem() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
	public double getTiLeDaoVan() {
		return tiLeDaoVan;
	}

	public void setTiLeDaoVan(double tiLeDaoVan) {
		this.tiLeDaoVan = tiLeDaoVan;
	}
}
