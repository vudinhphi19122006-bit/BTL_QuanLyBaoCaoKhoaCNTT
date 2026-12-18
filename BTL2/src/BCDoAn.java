import java.util.Date;
import java.util.List;


public class BCDoAn extends BaoCao{
	private double tiLeDaoVan;
	
	public BCDoAn(String ma, String ten, String link, Date ngay, List<SinhVien>dsSinhViens, String tenGV,  double diem, double daoVan){
		super(ma, ten, link, ngay, dsSinhViens, tenGV, diem);
		this.setTiLeDaoVan(daoVan);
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
