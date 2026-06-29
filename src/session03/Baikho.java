package session03;
import java.util.Scanner;

public class Baikho {

    // Khai báo field ở cấp class (không được đặt trong main)
    static double[] danhSachDiem = new double[1000];
    static int soHocVien = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int luaChon;

        do {
            hienThiMenu();
            System.out.print("Lựa chọn của bạn: ");
            luaChon = scanner.nextInt();

            switch (luaChon) {
                case 1:
                    nhapDiem(scanner);
                    break;
                case 2:
                    hienThiThongKe();
                    break;
                case 3:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        } while (luaChon != 3);

        scanner.close();
    }

    static void hienThiMenu() {
        System.out.println("\n====== MENU ======");
        System.out.println("1. Nhập điểm học viên");
        System.out.println("2. Hiển thị thống kê");
        System.out.println("3. Thoát");
    }

    static void nhapDiem(Scanner scanner) {
        System.out.println("--- Nhập điểm học viên (nhập -1 để dừng) ---");

        while (true) {
            System.out.print("Nhập điểm: ");
            double diem = scanner.nextDouble();

            if (diem == -1) break;

            if (diem < 0 || diem > 10) {
                System.out.println("Điểm không hợp lệ. Nhập lại.");
                continue;
            }

            danhSachDiem[soHocVien++] = diem;
            System.out.println("Học lực: " + xepLoaiHocLuc(diem));
        }
    }

    static String xepLoaiHocLuc(double diem) {
        if (diem <= 5) return "Yếu";
        if (diem <= 7) return "Trung Bình";
        if (diem <= 8) return "Khá";
        if (diem <= 9) return "Giỏi";
        return "Xuất sắc";
    }

    static void hienThiThongKe() {
        if (soHocVien == 0) {
            System.out.println("Chưa có dữ liệu");
            return;
        }

        double tongDiem = 0;
        double diemCaoNhat = danhSachDiem[0];
        double diemThapNhat = danhSachDiem[0];

        for (int i = 0; i < soHocVien; i++) {
            tongDiem += danhSachDiem[i];
            if (danhSachDiem[i] > diemCaoNhat) diemCaoNhat = danhSachDiem[i];
            if (danhSachDiem[i] < diemThapNhat) diemThapNhat = danhSachDiem[i];
        }

        System.out.println("--- KẾT QUẢ ---");
        System.out.println("Số học viên đã nhập: " + soHocVien);
        System.out.printf("Điểm trung bình: %.2f%n", tongDiem / soHocVien);
        System.out.printf("Điểm cao nhất:   %.2f%n", diemCaoNhat);
        System.out.printf("Điểm thấp nhất:  %.2f%n", diemThapNhat);
    }
}