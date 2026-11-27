package HeThongATM;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("        KHOI DONG HE THONG ATM (5 TAI KHOAN: TK 0 -> 4)   ");
        System.out.println("==========================================================");

        NganHang nganHang = new NganHang(5, 2000000, "1234");

        SwingUtilities.invokeLater(() -> {
            DangNhapGiaoDien manHinhDangNhap = new DangNhapGiaoDien(nganHang);
            manHinhDangNhap.setVisible(true);
        });

        System.out.println("[HE THONG] San sang! Moi ban dang nhap va thuc hien giao dich...");
    }
}