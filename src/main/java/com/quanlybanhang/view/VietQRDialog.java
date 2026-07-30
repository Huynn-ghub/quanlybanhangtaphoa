package com.quanlybanhang.view;

import com.quanlybanhang.config.VietQRConfig;
import com.quanlybanhang.util.VietQRUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

/**
 * Dialog hiển thị mã QR Động VietQR cho khách hàng quét thanh toán tại quầy.
 */
public class VietQRDialog extends JDialog {

    private String invoiceCode;
    private double finalAmount;
    private boolean confirmed = false;

    private JLabel lblQRImage;
    private JLabel lblBankInfo;
    private JLabel lblAmount;
    private JLabel lblInvoiceCode;
    private JProgressBar progressBar;
    private JButton btnConfirmPaid;
    private JButton btnConfig;

    public VietQRDialog(Window owner, String invoiceCode, double finalAmount) {
        super(owner, "Thanh Toán VietQR Động - Nhanh Chóng & An Toàn", ModalityType.APPLICATION_MODAL);
        this.invoiceCode = invoiceCode;
        this.finalAmount = finalAmount;

        setSize(480, 640);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout(10, 10));
        setResizable(false);

        initComponents();
        loadQRCodeAsync();
    }

    private void initComponents() {
        // --- HEADER ---
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(24, 43, 73));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        JLabel lblTitle = new JLabel("THANH TOÁN MÃ VIETQR (NAPAS247)", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);

        // --- CENTER CONTENT ---
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Số tiền cần thanh toán
        NumberFormat vnFormat = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        String formattedAmount = vnFormat.format(finalAmount);

        lblAmount = new JLabel(formattedAmount, SwingConstants.CENTER);
        lblAmount.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblAmount.setForeground(new Color(217, 4, 41));
        lblAmount.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblInvoiceCode = new JLabel("Mã HĐ: " + invoiceCode, SwingConstants.CENTER);
        lblInvoiceCode.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblInvoiceCode.setForeground(Color.DARK_GRAY);
        lblInvoiceCode.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblBankInfo = new JLabel("", SwingConstants.CENTER);
        lblBankInfo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblBankInfo.setForeground(new Color(41, 128, 185));
        lblBankInfo.setAlignmentX(Component.CENTER_ALIGNMENT);
        updateBankInfoLabel();

        centerPanel.add(lblAmount);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        centerPanel.add(lblInvoiceCode);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        centerPanel.add(lblBankInfo);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Khung hiển thị ảnh QR Code
        JPanel qrPanel = new JPanel(new BorderLayout());
        qrPanel.setPreferredSize(new Dimension(320, 320));
        qrPanel.setMaximumSize(new Dimension(320, 320));
        qrPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 224, 230), 2, true));
        qrPanel.setBackground(Color.WHITE);

        lblQRImage = new JLabel("Đang tạo mã QR VietQR...", SwingConstants.CENTER);
        lblQRImage.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        qrPanel.add(lblQRImage, BorderLayout.CENTER);

        progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        qrPanel.add(progressBar, BorderLayout.SOUTH);

        centerPanel.add(qrPanel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel lblInstruction = new JLabel("<html><center>Mở App Ngân hàng bất kỳ & Quét mã QR trên để chuyển khoản.<br>Số tiền và nội dung chuyển khoản đã được điền tự động.</center></html>", SwingConstants.CENTER);
        lblInstruction.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblInstruction.setForeground(new Color(100, 110, 120));
        lblInstruction.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(lblInstruction);

        add(centerPanel, BorderLayout.CENTER);

        // --- FOOTER BUTTONS ---
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        footerPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(230, 230, 230)));

        btnConfig = new JButton("⚙️ Cấu hình Ngân hàng");
        btnConfig.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnConfig.addActionListener(e -> openConfigDialog());

        btnConfirmPaid = new JButton("✅ Đã Nhận Tiền & Hoàn Tất");
        btnConfirmPaid.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnConfirmPaid.setBackground(new Color(46, 204, 113));
        btnConfirmPaid.setForeground(Color.WHITE);
        btnConfirmPaid.setPreferredSize(new Dimension(210, 38));
        btnConfirmPaid.addActionListener(e -> {
            confirmed = true;
            dispose();
        });

        JButton btnCancel = new JButton("Hủy");
        btnCancel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCancel.setPreferredSize(new Dimension(75, 38));
        btnCancel.addActionListener(e -> {
            confirmed = false;
            dispose();
        });

        footerPanel.add(btnConfig);
        footerPanel.add(btnConfirmPaid);
        footerPanel.add(btnCancel);

        add(footerPanel, BorderLayout.SOUTH);
    }

    private void updateBankInfoLabel() {
        String bankName = VietQRUtil.POPULAR_BANKS.getOrDefault(VietQRConfig.getBankId(), VietQRConfig.getBankId());
        lblBankInfo.setText(String.format("NH: %s | STK: %s | %s",
                VietQRConfig.getBankId(), VietQRConfig.getAccountNo(), VietQRConfig.getAccountName()));
    }

    private void loadQRCodeAsync() {
        lblQRImage.setIcon(null);
        lblQRImage.setText("Đang kết nối VietQR...");
        progressBar.setVisible(true);

        SwingWorker<BufferedImage, Void> worker = new SwingWorker<>() {
            @Override
            protected BufferedImage doInBackground() throws Exception {
                String qrUrl = VietQRUtil.generateQRUrl(
                        VietQRConfig.getBankId(),
                        VietQRConfig.getAccountNo(),
                        VietQRConfig.getAccountName(),
                        finalAmount,
                        invoiceCode,
                        VietQRConfig.getTemplate()
                );
                return VietQRUtil.fetchQRCodeImage(qrUrl);
            }

            @Override
            protected void done() {
                progressBar.setVisible(false);
                try {
                    BufferedImage img = get();
                    if (img != null) {
                        Image scaled = img.getScaledInstance(300, 300, Image.SCALE_SMOOTH);
                        lblQRImage.setIcon(new ImageIcon(scaled));
                        lblQRImage.setText("");
                    } else {
                        lblQRImage.setText("<html><center>Không thể tải mã QR VietQR.<br>Vui lòng kiểm tra kết nối mạng hoặc STK!</center></html>");
                    }
                } catch (Exception e) {
                    lblQRImage.setText("Lỗi kết nối VietQR API!");
                }
            }
        };
        worker.execute();
    }

    private void openConfigDialog() {
        JDialog configDialog = new JDialog(this, "Cấu Hình Tài Khoản Ngân Hàng VietQR", true);
        configDialog.setSize(420, 310);
        configDialog.setLocationRelativeTo(this);
        configDialog.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Chọn Ngân hàng
        gbc.gridx = 0; gbc.gridy = 0;
        configDialog.add(new JLabel("Ngân hàng:"), gbc);

        JComboBox<String> cbBank = new JComboBox<>();
        for (Map.Entry<String, String> entry : VietQRUtil.POPULAR_BANKS.entrySet()) {
            cbBank.addItem(entry.getKey() + " - " + entry.getValue());
            if (entry.getKey().equalsIgnoreCase(VietQRConfig.getBankId())) {
                cbBank.setSelectedItem(entry.getKey() + " - " + entry.getValue());
            }
        }
        gbc.gridx = 1;
        configDialog.add(cbBank, gbc);

        // Số tài khoản
        gbc.gridx = 0; gbc.gridy = 1;
        configDialog.add(new JLabel("Số tài khoản:"), gbc);
        JTextField txtAccountNo = new JTextField(VietQRConfig.getAccountNo(), 15);
        gbc.gridx = 1;
        configDialog.add(txtAccountNo, gbc);

        // Tên chủ tài khoản
        gbc.gridx = 0; gbc.gridy = 2;
        configDialog.add(new JLabel("Chủ tài khoản:"), gbc);
        JTextField txtAccountName = new JTextField(VietQRConfig.getAccountName(), 15);
        gbc.gridx = 1;
        configDialog.add(txtAccountName, gbc);

        // Nút Lưu
        JButton btnSave = new JButton("Lưu cấu hình");
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSave.setBackground(new Color(41, 128, 185));
        btnSave.setForeground(Color.WHITE);

        btnSave.addActionListener(ev -> {
            String selectedBankStr = (String) cbBank.getSelectedItem();
            String bankId = selectedBankStr != null ? selectedBankStr.split(" - ")[0].trim() : "MB";
            String accNo = txtAccountNo.getText().trim();
            String accName = txtAccountName.getText().trim();

            if (accNo.isEmpty() || accName.isEmpty()) {
                JOptionPane.showMessageDialog(configDialog, "Vui lòng nhập đầy đủ Số tài khoản và Tên chủ tài khoản!");
                return;
            }

            boolean saved = VietQRConfig.saveConfig(bankId, accNo, accName, "compact2");
            if (saved) {
                updateBankInfoLabel();
                loadQRCodeAsync();
                configDialog.dispose();
                JOptionPane.showMessageDialog(this, "Đã lưu thông tin tài khoản ngân hàng!");
            } else {
                JOptionPane.showMessageDialog(configDialog, "Không thể lưu cấu hình.");
            }
        });

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 12, 8, 12);
        configDialog.add(btnSave, gbc);

        configDialog.setVisible(true);
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
