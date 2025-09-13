package baitapsakai;
import java.util.ArrayList;

public class DanhSachNguoi {
    private ArrayList<Nguoi> danhSach = new ArrayList<>();

    public void themDanhSach(Nguoi nguoi) {
        nguoi.nhapThongTin();
        danhSach.add(nguoi);
    }
    public void capNhatDanhSachBangCmnd(int cmnd) {
        for (Nguoi n : danhSach) {
            if (n.getCmnd() == cmnd) {
                n.capNhatThongTinBangCmnd(cmnd);
                return;
            }
        }
        System.out.println("Khong tim thay nguoi co CMND: " + cmnd);
    }
    public void xoaDanhSachBangCmnd(int cmnd) {
        Nguoi found = null;
        for (Nguoi n : danhSach) {
            if (n.getCmnd() == cmnd) {
                found = n;
                break;
            }
        }
        if (found != null) {
            danhSach.remove(found);
            System.out.println("Da xoa nguoi co CMND: " + cmnd);
        } else {
            System.out.println("Khong tim thay nguoi co CMND: " + cmnd);
        }
    }
    public void xuatDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Nguoi n : danhSach) {
            n.xuatThongTin();
            n.traTienDoXe();
            System.out.println("-----------------");
        }
    }
}
