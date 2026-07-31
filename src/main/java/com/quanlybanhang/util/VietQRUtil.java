package com.quanlybanhang.util;

import com.quanlybanhang.config.VietQRConfig;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Utility class hỗ trợ sinh mã VietQR Động dựa trên chuẩn API VietQR.io (Napas247).
 */
public class VietQRUtil {

    // Danh sách các ngân hàng phổ biến tại Việt Nam
    public static final Map<String, String> POPULAR_BANKS = new LinkedHashMap<>();

    static {
        POPULAR_BANKS.put("MB", "MBBank (Ngân hàng Quân Đội)");
        POPULAR_BANKS.put("VCB", "Vietcombank (Ngoại Thương Việt Nam)");
        POPULAR_BANKS.put("TCB", "Techcombank (Kỹ Thương)");
        POPULAR_BANKS.put("BIDV", "BIDV (Đầu tư và Phát triển Việt Nam)");
        POPULAR_BANKS.put("ICB", "VietinBank (Công Thương Việt Nam)");
        POPULAR_BANKS.put("ACB", "ACB (Á Châu)");
        POPULAR_BANKS.put("VPB", "VPBank (Thịnh Vượng)");
        POPULAR_BANKS.put("TPB", "TPBank (Tiên Phong)");
        POPULAR_BANKS.put("STB", "Sacombank (Sài Gòn Thương Tín)");
        POPULAR_BANKS.put("HDB", "HDBank (Phát triển TP.HCM)");
        POPULAR_BANKS.put("VIB", "VIB (Quốc Tế)");
        POPULAR_BANKS.put("MSB", "MSB (Hàng Hải)");
        POPULAR_BANKS.put("OCB", "OCB (Phương Đông)");
        POPULAR_BANKS.put("LPB", "LPBank (Lộc Phát Việt Nam)");
        POPULAR_BANKS.put("SHB", "SHB (Sài Gòn - Hà Nội)");
    }

    /**
     * Sinh URL hình ảnh mã QR VietQR từ các thông tin giao dịch.
     */
    public static String generateQRUrl(String bankId, String accountNo, String accountName, double amount, String description, String template) {
        try {
            long cleanAmount = Math.round(amount);
            String encodedAccountName = URLEncoder.encode(accountName != null ? accountName : "", StandardCharsets.UTF_8.name());
            String encodedDescription = URLEncoder.encode(description != null ? description : "", StandardCharsets.UTF_8.name());

            String bank = (bankId != null && !bankId.isEmpty()) ? bankId : VietQRConfig.getBankId();
            String acc = (accountNo != null && !accountNo.isEmpty()) ? accountNo : VietQRConfig.getAccountNo();
            String tpl = (template != null && !template.isEmpty()) ? template : VietQRConfig.getTemplate();

            return String.format("https://img.vietqr.io/image/%s-%s-%s.png?amount=%d&addInfo=%s&accountName=%s",
                    bank, acc, tpl, cleanAmount, encodedDescription, encodedAccountName);
        } catch (Exception e) {
            System.err.println("Lỗi khi sinh URL VietQR: " + e.getMessage());
            return null;
        }
    }

    /**
     * Tải hình ảnh mã VietQR từ URL qua HTTP/HTTPS.
     * @return BufferedImage hoặc null nếu lỗi kết nối
     */
    public static BufferedImage fetchQRCodeImage(String qrUrl) {
        try {
            URL url = new URL(qrUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");

            if (conn.getResponseCode() == HttpURLConnection.HTTP_OK) {
                try (InputStream is = conn.getInputStream()) {
                    return ImageIO.read(is);
                }
            } else {
                System.err.println("VietQR API trả về mã lỗi: " + conn.getResponseCode());
            }
        } catch (Exception e) {
            System.err.println("Không thể tải hình ảnh mã QR VietQR: " + e.getMessage());
        }
        return null;
    }
}
