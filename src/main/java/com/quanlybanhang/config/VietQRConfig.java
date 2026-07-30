package com.quanlybanhang.config;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/**
 * Lớp lưu trữ và quản lý thông tin tài khoản ngân hàng phục vụ tạo mã VietQR.
 * Thông tin được lưu vào file vietqr.properties để có thể thay đổi linh hoạt tại runtime.
 */
public class VietQRConfig {
    private static final String CONFIG_FILE = "vietqr.properties";

    private static String bankId = "MB"; // Ngân hàng mặc định (MBBank, VCB, TCB, BIDV, ICB...)
    private static String accountNo = "0383123456";
    private static String accountName = "TAP HOA TAP HOA ANH TUAN";
    private static String template = "compact2"; // compact2, compact, qr_only

    static {
        loadConfig();
    }

    public static synchronized void loadConfig() {
        File file = new File(CONFIG_FILE);
        if (file.exists()) {
            Properties props = new Properties();
            try (InputStreamReader isr = new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)) {
                props.load(isr);
                bankId = props.getProperty("vietqr.bankId", bankId);
                accountNo = props.getProperty("vietqr.accountNo", accountNo);
                accountName = props.getProperty("vietqr.accountName", accountName);
                template = props.getProperty("vietqr.template", template);
            } catch (IOException e) {
                System.err.println("Không thể đọc file " + CONFIG_FILE + ": " + e.getMessage());
            }
        }
    }

    public static synchronized boolean saveConfig(String newBankId, String newAccountNo, String newAccountName, String newTemplate) {
        bankId = newBankId != null ? newBankId.trim() : "MB";
        accountNo = newAccountNo != null ? newAccountNo.trim() : "";
        accountName = newAccountName != null ? newAccountName.trim().toUpperCase() : "";
        template = newTemplate != null ? newTemplate.trim() : "compact2";

        Properties props = new Properties();
        props.setProperty("vietqr.bankId", bankId);
        props.setProperty("vietqr.accountNo", accountNo);
        props.setProperty("vietqr.accountName", accountName);
        props.setProperty("vietqr.template", template);

        try (OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(CONFIG_FILE), StandardCharsets.UTF_8)) {
            props.store(osw, "Cấu hình Ngân hàng VietQR cho Cửa hàng Tạp Hóa");
            return true;
        } catch (IOException e) {
            System.err.println("Lỗi khi lưu " + CONFIG_FILE + ": " + e.getMessage());
            return false;
        }
    }

    public static String getBankId() { return bankId; }
    public static String getAccountNo() { return accountNo; }
    public static String getAccountName() { return accountName; }
    public static String getTemplate() { return template; }

    public static void setBankId(String bankId) { VietQRConfig.bankId = bankId; }
    public static void setAccountNo(String accountNo) { VietQRConfig.accountNo = accountNo; }
    public static void setAccountName(String accountName) { VietQRConfig.accountName = accountName; }
    public static void setTemplate(String template) { VietQRConfig.template = template; }
}
