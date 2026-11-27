package HeThongATM;

import javax.swing.*;
import java.awt.*;

public class ATMGiaoDien extends JFrame {
    private NganHang nganHang;
    private int maTK;

    private JLabel lblSoDu;
    private JTextField txtThongBao;
    private JTextArea txtLichSu;

    private CardLayout cardLayout;
    private JPanel panelManHinh;

    public ATMGiaoDien(NganHang nganHang, int maTK) {
        this.nganHang = nganHang;
        this.maTK = maTK;

        setTitle("HE THONG MAY RUT TIEN ATM - TAI KHOAN " + maTK);
        setSize(700, 460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. VUNG NORTH: Tieu de & So du
        JPanel panelNorth = new JPanel(new GridLayout(2, 1));
        panelNorth.setBackground(new Color(0, 70, 140));
        panelNorth.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTieuDe = new JLabel("NGAN HANG JAVA - DANG SU DUNG: TAI KHOAN " + maTK, SwingConstants.CENTER);
        lblTieuDe.setForeground(Color.WHITE);
        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 16));

        lblSoDu = new JLabel("So du hien tai: " + NganHang.dinhDangTien(nganHang.getSoDu(maTK)), SwingConstants.CENTER);
        lblSoDu.setForeground(Color.YELLOW);
        lblSoDu.setFont(new Font("Arial", Font.BOLD, 18));

        panelNorth.add(lblTieuDe);
        panelNorth.add(lblSoDu);
        add(panelNorth, BorderLayout.NORTH);

        // 2. VUNG CENTER: CardLayout
        cardLayout = new CardLayout();
        panelManHinh = new JPanel(cardLayout);

        txtLichSu = new JTextArea();
        txtLichSu.setEditable(false);
        txtLichSu.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtLichSu.append("=== LICH SU GIAO DICH (TK " + maTK + ") ===\n");

        panelManHinh.add(taoManHinhMenu(), "MENU");
        panelManHinh.add(taoManHinhRutTien(), "RUT_TIEN");
        panelManHinh.add(taoManHinhNapTien(), "NAP_TIEN");
        panelManHinh.add(taoManHinhChuyenKhoan(), "CHUYEN_KHOAN");
        panelManHinh.add(taoManHinhLichSu(), "LICH_SU");

        add(panelManHinh, BorderLayout.CENTER);

        // 3. VUNG SOUTH: Thanh trang thai
        txtThongBao = new JTextField(" Vui long chon chuc nang ban muon thuc hien.");
        txtThongBao.setEditable(false);
        txtThongBao.setBackground(Color.LIGHT_GRAY);
        txtThongBao.setFont(new Font("Arial", Font.ITALIC, 13));
        add(txtThongBao, BorderLayout.SOUTH);

        cardLayout.show(panelManHinh, "MENU");
    }

    // MAN HINH 1: MENU CHINH
    private JPanel taoManHinhMenu() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));

        JLabel lblChon = new JLabel("MOI BAN CHON GIAO DICH", SwingConstants.CENTER);
        lblChon.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(lblChon, BorderLayout.NORTH);

        JPanel panelNut = new JPanel(new GridLayout(4, 2, 20, 12));
        JButton btnRutTien = new JButton("Rut tien");
        JButton btnNapTien = new JButton("Nap tien");
        JButton btnChuyenKhoan = new JButton("Chuyen khoan");
        JButton btnLichSu = new JButton("Xem lich su giao dich");
        JButton btnKiemTra = new JButton("Kiem tra so du");
        JButton btnDoiPin = new JButton("Doi ma PIN");
        JButton btnDangXuat = new JButton("Dang xuat");

        Font fontNut = new Font("Arial", Font.BOLD, 14);
        JButton[] buttons = {btnRutTien, btnNapTien, btnChuyenKhoan, btnLichSu, btnKiemTra, btnDoiPin, btnDangXuat};
        for (JButton b : buttons) {
            b.setFont(fontNut);
            panelNut.add(b);
        }

        panel.add(panelNut, BorderLayout.CENTER);

        btnRutTien.addActionListener(e -> {
            cardLayout.show(panelManHinh, "RUT_TIEN");
            hienThiTrangThai("Chon muc tien nhanh 2 ben hoac nhap so tien muon rut o giua.");
        });

        btnNapTien.addActionListener(e -> {
            cardLayout.show(panelManHinh, "NAP_TIEN");
            hienThiTrangThai("Nhap so tien ban muon nap vao tai khoan.");
        });

        btnChuyenKhoan.addActionListener(e -> {
            cardLayout.show(panelManHinh, "CHUYEN_KHOAN");
            hienThiTrangThai("Chon tai khoan nhan va nhap so tien muon chuyen.");
        });

        btnLichSu.addActionListener(e -> {
            cardLayout.show(panelManHinh, "LICH_SU");
            hienThiTrangThai("Dang xem lich su giao dich cua TK " + maTK + ".");
        });

        btnKiemTra.addActionListener(e -> {
            String msg = "So du kha dung TK " + maTK + ": " + NganHang.dinhDangTien(nganHang.getSoDu(maTK));
            hienThiTrangThai(msg);
            System.out.println("[SERVER] Nguoi dung kiem tra so du -> " + msg);
            JOptionPane.showMessageDialog(this, msg, "Thong tin so du", JOptionPane.INFORMATION_MESSAGE);
        });

        btnDoiPin.addActionListener(e -> moHopThoaiDoiPin());

        btnDangXuat.addActionListener(e -> {
            System.out.println("[SERVER] TK " + maTK + " da dang xuat khoi ATM.");
            nganHang.ganGiaoDien(null, -1);
            dispose();
            new DangNhapGiaoDien(nganHang).setVisible(true);
        });

        return panel;
    }

    // MAN HINH 2: RUT TIEN
    private JPanel taoManHinhRutTien() {
        JPanel panel = new JPanel(new BorderLayout(15, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitle = new JLabel("CHON MENH GIA HOAC NHAP SO TIEN MUON RUT", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(lblTitle, BorderLayout.NORTH);

        JPanel panelTrai = new JPanel(new GridLayout(3, 1, 5, 15));
        JButton btn500 = new JButton("500.000 VND");
        JButton btn200 = new JButton("200.000 VND");
        JButton btn100 = new JButton("100.000 VND");
        panelTrai.add(btn500);
        panelTrai.add(btn200);
        panelTrai.add(btn100);
        panel.add(panelTrai, BorderLayout.WEST);

        JPanel panelPhai = new JPanel(new GridLayout(3, 1, 5, 15));
        JButton btn50 = new JButton("50.000 VND");
        JButton btn20 = new JButton("20.000 VND");
        JButton btn10 = new JButton("10.000 VND");
        panelPhai.add(btn50);
        panelPhai.add(btn20);
        panelPhai.add(btn10);
        panel.add(panelPhai, BorderLayout.EAST);

        JPanel panelGiua = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JLabel lblNhap = new JLabel("Hoac nhap so tien khac (VND):", SwingConstants.CENTER);
        JTextField txtSoTienRut = new JTextField(15);
        txtSoTienRut.setFont(new Font("Arial", Font.BOLD, 16));
        txtSoTienRut.setHorizontalAlignment(JTextField.CENTER);

        JButton btnXacNhanRut = new JButton("Xac nhan rut tien");
        btnXacNhanRut.setBackground(new Color(0, 120, 215));
        btnXacNhanRut.setForeground(Color.WHITE);

        JButton btnQuayLai = new JButton("<< Quay lai Menu");

        gbc.gridy = 0; panelGiua.add(lblNhap, gbc);
        gbc.gridy = 1; panelGiua.add(txtSoTienRut, gbc);
        gbc.gridy = 2; panelGiua.add(btnXacNhanRut, gbc);
        gbc.gridy = 3; panelGiua.add(btnQuayLai, gbc);
        panel.add(panelGiua, BorderLayout.CENTER);

        btn500.addActionListener(e -> new GiaoDichThread(nganHang, "RUT", maTK, 500000).start());
        btn200.addActionListener(e -> new GiaoDichThread(nganHang, "RUT", maTK, 200000).start());
        btn100.addActionListener(e -> new GiaoDichThread(nganHang, "RUT", maTK, 100000).start());
        btn50.addActionListener(e -> new GiaoDichThread(nganHang, "RUT", maTK, 50000).start());
        btn20.addActionListener(e -> new GiaoDichThread(nganHang, "RUT", maTK, 20000).start());
        btn10.addActionListener(e -> new GiaoDichThread(nganHang, "RUT", maTK, 10000).start());

        btnXacNhanRut.addActionListener(e -> {
            try {
                int soTien = Integer.parseInt(txtSoTienRut.getText().trim());
                new GiaoDichThread(nganHang, "RUT", maTK, soTien).start();
                txtSoTienRut.setText("");
            } catch (NumberFormatException ex) {
                hienThiTrangThai("Loi: Vui long nhap so nguyen hop le!");
            }
        });

        btnQuayLai.addActionListener(e -> {
            txtSoTienRut.setText("");
            cardLayout.show(panelManHinh, "MENU");
            hienThiTrangThai("Vui long chon chuc nang ban muon thuc hien.");
        });

        return panel;
    }

    // MAN HINH 3: NAP TIEN
    private JPanel taoManHinhNapTien() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JLabel lblTitle = new JLabel("NAP TIEN VAO TAI KHOAN " + maTK, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(lblTitle, BorderLayout.NORTH);

        JPanel panelGiua = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JLabel lblNhap = new JLabel("Nhap so tien muon nap (VND):", SwingConstants.CENTER);
        JTextField txtSoTienNap = new JTextField(18);
        txtSoTienNap.setFont(new Font("Arial", Font.BOLD, 16));
        txtSoTienNap.setHorizontalAlignment(JTextField.CENTER);

        JButton btnXacNhanNap = new JButton("Xac nhan nap tien");
        btnXacNhanNap.setBackground(new Color(0, 150, 70));
        btnXacNhanNap.setForeground(Color.WHITE);

        JButton btnQuayLai = new JButton("<< Quay lai Menu");

        gbc.gridy = 0; panelGiua.add(lblNhap, gbc);
        gbc.gridy = 1; panelGiua.add(txtSoTienNap, gbc);
        gbc.gridy = 2; panelGiua.add(btnXacNhanNap, gbc);
        gbc.gridy = 3; panelGiua.add(btnQuayLai, gbc);
        panel.add(panelGiua, BorderLayout.CENTER);

        btnXacNhanNap.addActionListener(e -> {
            try {
                int soTien = Integer.parseInt(txtSoTienNap.getText().trim());
                new GiaoDichThread(nganHang, "NAP", maTK, soTien).start();
                txtSoTienNap.setText("");
            } catch (NumberFormatException ex) {
                hienThiTrangThai("Loi: Vui long nhap so nguyen hop le!");
            }
        });

        btnQuayLai.addActionListener(e -> {
            txtSoTienNap.setText("");
            cardLayout.show(panelManHinh, "MENU");
            hienThiTrangThai("Vui long chon chuc nang ban muon thuc hien.");
        });

        return panel;
    }

    // MAN HINH 4: CHUYEN KHOAN
    private JPanel taoManHinhChuyenKhoan() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JLabel lblTitle = new JLabel("CHUYEN KHOAN NOI BO", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(lblTitle, BorderLayout.NORTH);

        JPanel panelGiua = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JLabel lblChonTK = new JLabel("Chon tai khoan nhan:", SwingConstants.CENTER);
        JComboBox<Integer> cboTKNhan = new JComboBox<>();
        for (int i = 0; i < nganHang.getSoLuongTaiKhoan(); i++) {
            if (i != maTK) {
                cboTKNhan.addItem(i);
            }
        }
        cboTKNhan.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value != null) setText("Tai khoan " + value + " (TK " + value + ")");
                return this;
            }
        });

        JLabel lblNhapTien = new JLabel("Nhap so tien muon chuyen (VND):", SwingConstants.CENTER);
        JTextField txtSoTienChuyen = new JTextField(18);
        txtSoTienChuyen.setFont(new Font("Arial", Font.BOLD, 16));
        txtSoTienChuyen.setHorizontalAlignment(JTextField.CENTER);

        JButton btnXacNhanChuyen = new JButton("Xac nhan chuyen khoan");
        btnXacNhanChuyen.setBackground(new Color(180, 100, 0));
        btnXacNhanChuyen.setForeground(Color.WHITE);

        JButton btnQuayLai = new JButton("<< Quay lai Menu");

        gbc.gridy = 0; panelGiua.add(lblChonTK, gbc);
        gbc.gridy = 1; panelGiua.add(cboTKNhan, gbc);
        gbc.gridy = 2; panelGiua.add(lblNhapTien, gbc);
        gbc.gridy = 3; panelGiua.add(txtSoTienChuyen, gbc);
        gbc.gridy = 4; panelGiua.add(btnXacNhanChuyen, gbc);
        gbc.gridy = 5; panelGiua.add(btnQuayLai, gbc);
        panel.add(panelGiua, BorderLayout.CENTER);

        btnXacNhanChuyen.addActionListener(e -> {
            try {
                int tkNhan = (Integer) cboTKNhan.getSelectedItem();
                int soTien = Integer.parseInt(txtSoTienChuyen.getText().trim());

                int tkSongSong = 3;
                if (tkSongSong == maTK || tkSongSong == tkNhan) {
                    for (int i = 0; i < nganHang.getSoLuongTaiKhoan(); i++) {
                        if (i != maTK && i != tkNhan) {
                            tkSongSong = i;
                            break;
                        }
                    }
                }
                final int tkTuDong = tkSongSong;

                System.out.println("\n==========================================================");
                System.out.println("PHAT HIEN 2 LUONG CUNG CHUYEN TIEN VAO TK " + tkNhan + "!");
                System.out.println("==========================================================");

                GiaoDichThread luong1 = new GiaoDichThread(nganHang, maTK, tkNhan, soTien);
                Thread luong2 = new Thread(() -> {
                    nganHang.transfer(tkTuDong, tkNhan, 500000, "Luong tu dong TK " + tkTuDong);
                });

                luong1.start();
                luong2.start();

                txtSoTienChuyen.setText("");
            } catch (NumberFormatException ex) {
                hienThiTrangThai("Loi: Vui long nhap so nguyen hop le!");
            }
        });

        btnQuayLai.addActionListener(e -> {
            txtSoTienChuyen.setText("");
            cardLayout.show(panelManHinh, "MENU");
            hienThiTrangThai("Vui long chon chuc nang ban muon thuc hien.");
        });

        return panel;
    }

    // MAN HINH 5: LICH SU GIAO DICH
    private JPanel taoManHinhLichSu() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JScrollPane scrollPane = new JScrollPane(txtLichSu);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton btnQuayLai = new JButton("<< Quay lai Menu");
        btnQuayLai.addActionListener(e -> {
            cardLayout.show(panelManHinh, "MENU");
            hienThiTrangThai("Vui long chon chuc nang ban muon thuc hien.");
        });
        panel.add(btnQuayLai, BorderLayout.SOUTH);

        return panel;
    }

    // HOP THOAI DOI MA PIN
    private void moHopThoaiDoiPin() {
        JPasswordField txtPinCu = new JPasswordField();
        JPasswordField txtPinMoi = new JPasswordField();
        JPasswordField txtXacNhan = new JPasswordField();

        Object[] form = {
                "Ma PIN hien tai:", txtPinCu,
                "Ma PIN moi (4 chu so):", txtPinMoi,
                "Nhap lai ma PIN moi:", txtXacNhan
        };

        int luaChon = JOptionPane.showConfirmDialog(
                this, form, "Doi ma PIN (TK " + maTK + ")", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );

        if (luaChon == JOptionPane.OK_OPTION) {
            String pinCu = new String(txtPinCu.getPassword()).trim();
            String pinMoi = new String(txtPinMoi.getPassword()).trim();
            String xacNhan = new String(txtXacNhan.getPassword()).trim();

            if (!pinMoi.matches("\\d{4}")) {
                JOptionPane.showMessageDialog(this, "Ma PIN moi phai gom dung 4 chu so!", "Loi", JOptionPane.ERROR_MESSAGE);
            } else if (!pinMoi.equals(xacNhan)) {
                JOptionPane.showMessageDialog(this, "Xac nhan ma PIN moi khong khop!", "Loi", JOptionPane.ERROR_MESSAGE);
            } else if (nganHang.doiMaPin(maTK, pinCu, pinMoi)) {
                JOptionPane.showMessageDialog(this, "Doi ma PIN thanh cong!", "Thong bao", JOptionPane.INFORMATION_MESSAGE);
                hienThiTrangThai("Da doi ma PIN thanh cong.");
                txtLichSu.append("[HE THONG] Da thay doi ma PIN.\n");
            } else {
                JOptionPane.showMessageDialog(this, "Ma PIN hien tai khong dung!", "Loi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void hienThiTrangThai(String trangThai) {
        SwingUtilities.invokeLater(() -> txtThongBao.setText(" " + trangThai));
    }

    public void capNhatSauGiaoDich(int soDuMoi, String trangThai, String dongLichSu, boolean laNguoiDung, boolean thanhCong) {
        SwingUtilities.invokeLater(() -> {
            lblSoDu.setText("So du hien tai: " + NganHang.dinhDangTien(soDuMoi));
            txtThongBao.setText(" " + trangThai);
            txtLichSu.append(dongLichSu + "\n");

            if (laNguoiDung) {
                if (thanhCong) {
                    JOptionPane.showMessageDialog(
                            this,
                            trangThai + "\nSo du hien tai: " + NganHang.dinhDangTien(soDuMoi),
                            "Giao dich thanh cong",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    cardLayout.show(panelManHinh, "MENU");
                    txtThongBao.setText(" Vui long chon chuc nang ban muon thuc hien.");
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            trangThai,
                            "Giao dich that bai",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    }
}