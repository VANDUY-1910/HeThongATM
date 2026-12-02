package HeThongATM;

import java.text.NumberFormat;
import java.util.Locale;

public class NganHang {
    private final int[] accounts;
    private final String[] pins;
    private int numTransacts = 0;
    private static final int NTEST = 10; // cu 10 giao dich chuyen tien thi kiem tra tong tien 1 lan
    private static final int THOI_GIAN_XU_LY = 300; // ms, khoang "bi ngat" giua luc nap va luc luu so du

    private final boolean dongBo;
    private long tongTienMongDoi; // chi doi khi rut/nap, chuyen tien noi bo khong lam doi

    private ATMGiaoDien giaoDien;
    private int taiKhoanDangDangNhap = -1;

    public NganHang(int soLuongTK, int soDuBanDau, String pinMacDinh, boolean dongBo) {
        this.dongBo = dongBo;
        accounts = new int[soLuongTK];
        pins = new String[soLuongTK];
        for (int i = 0; i < soLuongTK; i++) {
            accounts[i] = soDuBanDau;
            pins[i] = pinMacDinh;
        }
        tongTienMongDoi = (long) soLuongTK * soDuBanDau;
    }

    public int getSoLuongTaiKhoan() {
        return accounts.length;
    }

    public synchronized void ganGiaoDien(ATMGiaoDien giaoDien, int maTK) {
        this.giaoDien = giaoDien;
        this.taiKhoanDangDangNhap = maTK;
    }

    public synchronized int getSoDu(int maTK) {
        return accounts[maTK];
    }

    public synchronized boolean kiemTraPin(int maTK, String pinNhap) {
        return pins[maTK].equals(pinNhap);
    }

    public synchronized boolean doiMaPin(int maTK, String pinCu, String pinMoi) {
        if (!pins[maTK].equals(pinCu)) {
            System.out.println("[SERVER] [LOI] TK " + maTK + " doi ma PIN that bai: Sai PIN cu.");
            return false;
        }
        pins[maTK] = pinMoi;
        System.out.println("[SERVER] [THANH CONG] TK " + maTK + " da cap nhat ma PIN moi.");
        return true;
    }

    // Bat/tat dong bo bang tham so khi chay chuong trinh de so sanh ket qua truoc va sau khi dung synchronized
    public void transfer(int from, int to, int amount, String nguonGiaoDich) {
        if (dongBo) {
            transferDongBo(from, to, amount, nguonGiaoDich);
        } else {
            chuyenTien(from, to, amount, nguonGiaoDich);
        }
    }

    private synchronized void transferDongBo(int from, int to, int amount, String nguonGiaoDich) {
        chuyenTien(from, to, amount, nguonGiaoDich);
    }

    private void chuyenTien(int from, int to, int amount, String nguonGiaoDich) {
        boolean laNguoiDung = nguonGiaoDich.equals("Nguoi dung ATM");

        if (laNguoiDung) {
            capNhatTrangThai("Dang xu ly chuyen khoan sang TK " + to + "...");
        }

        if (amount <= 0) {
            String msg = "So tien chuyen phai lon hon 0!";
            if (laNguoiDung) capNhatKetQua(accounts[from], msg, "[LOI] " + msg, true, false);
            return;
        }

        if (accounts[from] < amount) {
            String msg = "TK " + from + " khong du so du!";
            if (laNguoiDung) capNhatKetQua(accounts[from], msg, "[THAT BAI] " + msg, true, false);
            return;
        }

        // Tach accounts[to] += amount thanh 3 buoc nhu bai giang: nap vao thanh ghi, cong, luu lai
        int thanhGhiGui = accounts[from];
        int thanhGhiNhan = accounts[to];
        System.out.println("[" + nguonGiaoDich + "] Chuyen " + dinhDangTien(amount) + " (TK " + from + " -> TK " + to + ")"
                + " | TK " + to + " TRUOC: " + dinhDangTien(thanhGhiNhan));
        thanhGhiGui -= amount;
        thanhGhiNhan += amount;

        try {
            Thread.sleep(THOI_GIAN_XU_LY); // gia lap luong bi ngat giua buoc 2 va buoc 3
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        accounts[from] = thanhGhiGui;
        accounts[to] = thanhGhiNhan;
        numTransacts++;

        System.out.println("[" + nguonGiaoDich + "] Xong        | TK " + to + " SAU:   " + dinhDangTien(accounts[to]));

        if (numTransacts % NTEST == 0) test();

        if (laNguoiDung) {
            String msg = "Chuyen thanh cong " + dinhDangTien(amount) + " sang TK " + to;
            capNhatKetQua(accounts[from], msg, "- " + dinhDangTien(amount) + " (Chuyen sang TK " + to + ")", true, true);
        }
    }

    public synchronized void rutTien(int maTK, int soTien, String nguonGiaoDich) {
        System.out.println("\n[SERVER] >>> " + nguonGiaoDich + " (TK " + maTK + ") yeu cau RUT " + dinhDangTien(soTien));
        capNhatTrangThai("Dang xu ly rut tien...");

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (soTien <= 0) {
            String msg = "So tien rut khong hop le!";
            System.out.println("[SERVER] [LOI] " + msg);
            capNhatKetQua(accounts[maTK], msg, "[LOI] " + msg, true, false);
        } else if (accounts[maTK] >= soTien) {
            accounts[maTK] -= soTien;
            tongTienMongDoi -= soTien;
            numTransacts++;
            String msg = "Rut thanh cong " + dinhDangTien(soTien);
            System.out.println("[SERVER] [THANH CONG] TK " + maTK + " rut " + dinhDangTien(soTien)
                    + " | So du moi: " + dinhDangTien(accounts[maTK]));
            capNhatKetQua(accounts[maTK], msg, "- " + dinhDangTien(soTien) + " (Rut tien mat)", true, true);
        } else {
            String msg = "Khong du so du! (Con: " + dinhDangTien(accounts[maTK]) + ")";
            System.out.println("[SERVER] [THAT BAI] TK " + maTK + " -> " + msg);
            capNhatKetQua(accounts[maTK], msg, "[THAT BAI] Rut " + dinhDangTien(soTien) + " - Thieu tien", true, false);
        }
    }

    public synchronized void napTien(int maTK, int soTien, String nguonGiaoDich) {
        System.out.println("\n[SERVER] >>> " + nguonGiaoDich + " (TK " + maTK + ") yeu cau NAP " + dinhDangTien(soTien));
        capNhatTrangThai("Dang xu ly nap tien...");

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (soTien <= 0) {
            String msg = "So tien nap phai lon hon 0!";
            System.out.println("[SERVER] [LOI] " + msg);
            capNhatKetQua(accounts[maTK], msg, "[LOI] " + msg, true, false);
        } else {
            accounts[maTK] += soTien;
            tongTienMongDoi += soTien;
            numTransacts++;
            String msg = "Nap thanh cong " + dinhDangTien(soTien);
            System.out.println("[SERVER] [THANH CONG] TK " + maTK + " nap " + dinhDangTien(soTien)
                    + " | So du moi: " + dinhDangTien(accounts[maTK]));
            capNhatKetQua(accounts[maTK], msg, "+ " + dinhDangTien(soTien) + " (Nap tien mat)", true, true);
        }
    }

    // Chuyen tien noi bo khong lam thay doi tong tien; chi rut/nap moi lam tong tien thay doi
    public synchronized void test() {
        long sum = 0;
        for (int i = 0; i < accounts.length; i++)
            sum += accounts[i];
        String ketQua = (sum == tongTienMongDoi) ? "DUNG" : "SAI LECH " + dinhDangTien(sum - tongTienMongDoi);
        System.out.println("[KIEM TRA] Giao dich: " + numTransacts + " | Tong so: " + dinhDangTien(sum)
                + " | Mong doi: " + dinhDangTien(tongTienMongDoi) + " -> " + ketQua);
    }

    private void capNhatTrangThai(String trangThai) {
        if (giaoDien != null) {
            giaoDien.hienThiTrangThai(trangThai);
        }
    }

    private void capNhatKetQua(int soDuMoi, String trangThai, String dongLichSu, boolean laNguoiDung, boolean thanhCong) {
        if (giaoDien != null) {
            giaoDien.capNhatSauGiaoDich(soDuMoi, trangThai, dongLichSu, laNguoiDung, thanhCong);
        }
    }

    public static String dinhDangTien(long tien) {
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        return nf.format(tien) + " VND";
    }
}