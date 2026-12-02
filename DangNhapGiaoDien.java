package HeThongATM;

import javax.swing.*;
import java.awt.*;

public class DangNhapGiaoDien extends JFrame {
    private NganHang nganHang;
    private JComboBox<String> cboTaiKhoan;
    private JPasswordField txtPin;
    private JLabel lblThongBao;
    private JButton btnDangNhap;
    private int soLanSai = 0;

    public DangNhapGiaoDien(NganHang nganHang) {
        this.nganHang = nganHang;

        setTitle("DANG NHAP ATM");
        setSize(400, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelNorth = new JPanel();
        panelNorth.setBackground(new Color(0, 70, 140));
        JLabel lblTitle = new JLabel("CHON TAI KHOAN & NHAP MA PIN");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 15));
        panelNorth.add(lblTitle);
        add(panelNorth, BorderLayout.NORTH);

        JPanel panelCenter = new JPanel(new GridLayout(3, 1, 8, 8));
        panelCenter.setBorder(BorderFactory.createEmptyBorder(10, 30, 5, 30));

        JPanel panelTK = new JPanel(new BorderLayout(10, 0));
        panelTK.add(new JLabel("Tai khoan:"), BorderLayout.WEST);
        cboTaiKhoan = new JComboBox<>();
        for (int i = 0; i < nganHang.getSoLuongTaiKhoan(); i++) {
            cboTaiKhoan.addItem("Tai khoan " + i + " (TK " + i + ")");
        }
        panelTK.add(cboTaiKhoan, BorderLayout.CENTER);

        JPanel panelPin = new JPanel(new BorderLayout(10, 0));
        panelPin.add(new JLabel("Ma PIN:   "), BorderLayout.WEST);
        txtPin = new JPasswordField();
        txtPin.setFont(new Font("Arial", Font.BOLD, 16));
        txtPin.setHorizontalAlignment(JTextField.CENTER);
        panelPin.add(txtPin, BorderLayout.CENTER);

        lblThongBao = new JLabel("Ma PIN mac dinh cho ca " + nganHang.getSoLuongTaiKhoan() + " tai khoan: 1234", SwingConstants.CENTER);
        lblThongBao.setForeground(Color.DARK_GRAY);

        panelCenter.add(panelTK);
        panelCenter.add(panelPin);
        panelCenter.add(lblThongBao);
        add(panelCenter, BorderLayout.CENTER);

        JPanel panelSouth = new JPanel();
        panelSouth.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        btnDangNhap = new JButton("Dang nhap");
        btnDangNhap.setFont(new Font("Arial", Font.BOLD, 14));
        panelSouth.add(btnDangNhap);
        add(panelSouth, BorderLayout.SOUTH);

        btnDangNhap.addActionListener(e -> xuLyDangNhap());
        txtPin.addActionListener(e -> xuLyDangNhap());
    }

    private void xuLyDangNhap() {
        int maTK = cboTaiKhoan.getSelectedIndex();
        String pinNhap = new String(txtPin.getPassword()).trim();

        if (nganHang.kiemTraPin(maTK, pinNhap)) {
            System.out.println("[SERVER] Dang nhap thanh cong vao TK " + maTK);
            dispose();

            ATMGiaoDien atm = new ATMGiaoDien(nganHang, maTK);
            nganHang.ganGiaoDien(atm, maTK);
            atm.setVisible(true);
        } else {
            soLanSai++;
            txtPin.setText("");
            System.out.println("[SERVER] TK " + maTK + " nhap sai ma PIN lan " + soLanSai + "/3.");

            if (soLanSai >= 3) {
                lblThongBao.setForeground(Color.RED);
                lblThongBao.setText("The da bi khoa do nhap sai qua 3 lan!");
                txtPin.setEditable(false);
                cboTaiKhoan.setEnabled(false);
                btnDangNhap.setEnabled(false);
            } else {
                lblThongBao.setForeground(Color.RED);
                lblThongBao.setText("Sai ma PIN! Con " + (3 - soLanSai) + " lan thu.");
            }
        }
    }
}