package baitapsakai;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public abstract class Nguoi {
    protected String hoVaTen;
    protected Date ngaySinh;
    protected String gioiTinh;
    protected int cmnd;

    public Nguoi() {}

    public Nguoi(String hoVaTen, Date ngaySinh, String gioiTinh, int cmnd) {
        this.hoVaTen = hoVaTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.cmnd = cmnd;
    }

    public String getHoVaTen() { return hoVaTen; }
    public void setHoVaTen(String hoVaTen) { this.hoVaTen = hoVaTen; }

    public Date getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(Date ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }

    public int getCmnd() { return cmnd; }
    public void setCmnd(int cmnd) { this.cmnd = cmnd; }

    public void nhapThongTin() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho va ten: ");
        hoVaTen = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
        String ns = sc.nextLine();
        try {
            ngaySinh = new SimpleDateFormat("dd/MM/yyyy").parse(ns);
        } catch (ParseException e) {
            System.out.println("Sai dinh dang ngay, tu dong gan ngay hien tai.");
            ngaySinh = new Date();
        }
        System.out.print("Nhap gioi tinh: ");
        gioiTinh = sc.nextLine();
        System.out.print("Nhap CMND: ");
        cmnd = Integer.parseInt(sc.nextLine());
    }

    public void xuatThongTin() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Ho va ten: " + hoVaTen);
        System.out.println("Ngay sinh: " + sdf.format(ngaySinh));
        System.out.println("Gioi tinh: " + gioiTinh);
        System.out.println("CMND: " + cmnd);
    }

    public void capNhatThongTinBangCmnd(int cmnd) {
        if (this.cmnd == cmnd) {
            System.out.println("Nhap lai thong tin cho nguoi co CMND: " + cmnd);
            nhapThongTin();
        }
    }
    public abstract void traTienDoXe();
}


