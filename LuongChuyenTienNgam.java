package HeThongATM;

import java.util.Random;

public class LuongChuyenTienNgam extends Thread {
    private NganHang nganHang;
    private int tkGui; // moi luong phuc vu 1 tai khoan, giong vi du trong bai giang
    private String tenLuong;
    private Random random = new Random();

    public LuongChuyenTienNgam(NganHang nganHang, int tkGui) {
        this.nganHang = nganHang;
        this.tkGui = tkGui;
        this.tenLuong = "Luong TK " + tkGui;
        this.setDaemon(true); // Tự tắt khi đóng cửa sổ ATM
    }

    @Override
    public void run() {
        int soTK = nganHang.getSoLuongTaiKhoan();
        while (true) {
            try {
                // Ngủ ngẫu nhiên từ 6 đến 9 giây để Terminal dễ quan sát
                Thread.sleep(6000 + random.nextInt(3000));
            } catch (InterruptedException e) {
                break;
            }

            int from = tkGui;
            int to = random.nextInt(soTK);
            while (to == from) {
                to = random.nextInt(soTK);
            }

            // Chuyển ngẫu nhiên từ 50.000 đến 250.000 VNĐ (bội số của 50k)
            int amount = (1 + random.nextInt(5)) * 50000;
            nganHang.transfer(from, to, amount, tenLuong);
        }
    }
}