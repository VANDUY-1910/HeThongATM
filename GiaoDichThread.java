package HeThongATM;

public class GiaoDichThread extends Thread {
    private NganHang nganHang;
    private String loaiGiaoDich; // "RUT", "NAP", "CHUYEN"
    private int maTK;
    private int maTKNhan;
    private int soTien;

    public GiaoDichThread(NganHang nganHang, String loaiGiaoDich, int maTK, int soTien) {
        this.nganHang = nganHang;
        this.loaiGiaoDich = loaiGiaoDich;
        this.maTK = maTK;
        this.soTien = soTien;
    }

    public GiaoDichThread(NganHang nganHang, int maTKGui, int maTKNhan, int soTien) {
        this.nganHang = nganHang;
        this.loaiGiaoDich = "CHUYEN";
        this.maTK = maTKGui;
        this.maTKNhan = maTKNhan;
        this.soTien = soTien;
    }

    @Override
    public void run() {
        switch (loaiGiaoDich) {
            case "RUT":
                nganHang.rutTien(maTK, soTien, "Nguoi dung ATM");
                break;
            case "NAP":
                nganHang.napTien(maTK, soTien, "Nguoi dung ATM");
                break;
            case "CHUYEN":
                nganHang.transfer(maTK, maTKNhan, soTien, "Nguoi dung ATM");
                break;
        }
    }
}