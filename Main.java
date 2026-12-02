package HeThongATM;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Chay "java HeThongATM.Main khongdongbo" de xem loi mat tien khi khong dung synchronized
        boolean dongBo = !(args.length > 0 && args[0].equalsIgnoreCase("khongdongbo"));

        System.out.println("==========================================================");
        System.out.println("   KHOI DONG HE THONG ATM (10 TAI KHOAN: TK 0 -> 9)");
        System.out.println("   Che do: " + (dongBo ? "CO DONG BO (synchronized)" : "KHONG DONG BO"));
        System.out.println("==========================================================");

        NganHang nganHang = new NganHang(10, 2000000, "1234", dongBo);

        // 10 luong cho 10 tai khoan, moi luong chuyen tien ngau nhien tu tai khoan cua no
        for (int i = 0; i < nganHang.getSoLuongTaiKhoan(); i++) {
            new LuongChuyenTienNgam(nganHang, i).start();
        }

        SwingUtilities.invokeLater(() -> {
            DangNhapGiaoDien manHinhDangNhap = new DangNhapGiaoDien(nganHang);
            manHinhDangNhap.setVisible(true);
        });

        System.out.println("[HE THONG] San sang! Moi ban dang nhap va thuc hien giao dich...");
    }
}