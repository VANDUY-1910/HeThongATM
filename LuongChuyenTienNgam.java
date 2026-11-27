package HeThongATM;

import java.util.Random;

public class LuongChuyenTienNgam extends Thread {
    private NganHang nganHang;
    private String tenLuong;
    private Random random = new Random();

    public LuongChuyenTienNgam(NganHang nganHang, String tenLuong) {
        this.nganHang = nganHang;
        this.tenLuong = tenLuong;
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

            int from = random.nextInt(soTK);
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