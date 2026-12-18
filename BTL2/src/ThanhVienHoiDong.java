
public class ThanhVienHoiDong extends GiangVien{
	private GiangVien gv;
	
	public ThanhVienHoiDong(String ten, String hH, String hV, VaiTroHoiDong nVu, GiangVien gv){
		super(ten, hH, hV, nVu);
		this.gv=gv;
	}
}
