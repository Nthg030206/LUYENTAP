package baitapsakai;
import java.util.Scanner;

public class processor {
    public static void main(String[] args) {
        DanhSachNguoi ds = new DanhSachNguoi();
        Scanner sc = new Scanner(System.in);
        int tiepTuc = 1;

        while (tiepTuc == 1) {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhap thong tin (Sinh vien / Giao vien)");
            System.out.println("2. Sua danh sach");
            System.out.println("3. Xoa danh sach");
            System.out.println("4. Xuat danh sach");
            System.out.print("Chon chuc nang: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhap doi tuong (1-Sinh vien, 2-Giao vien): ");
                    int type = Integer.parseInt(sc.nextLine());
                    if (type == 1) {
                        ds.themDanhSach(new SinhVien());
                    } else if (type == 2) {
                        ds.themDanhSach(new GiaoVien());
                    } else {
                        System.out.println("Lua chon khong hop le.");
                    }
                    break;
                case 2:
                    System.out.print("Nhap CMND can sua: ");
                    int cmndSua = Integer.parseInt(sc.nextLine());
                    ds.capNhatDanhSachBangCmnd(cmndSua);
                    break;
                case 3:
                    System.out.print("Nhap CMND can xoa: ");
                    int cmndXoa = Integer.parseInt(sc.nextLine());
                    ds.xoaDanhSachBangCmnd(cmndXoa);
                    break;
                case 4:
                    ds.xuatDanhSach();
                    break;
                default:
                    System.out.println("Chuc nang khong ton tai.");
            }

            System.out.print("Tiep tuc khong? (1-Co, 0-Khong): ");
            tiepTuc = Integer.parseInt(sc.nextLine());
        }

        System.out.println("Chuong trinh ket thuc.");
    }
}

