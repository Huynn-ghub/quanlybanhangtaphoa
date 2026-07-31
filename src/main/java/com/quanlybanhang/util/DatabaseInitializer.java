package com.quanlybanhang.util;

import com.quanlybanhang.config.DatabaseHelper;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.Statement;

/**
 * Công cụ tự động khởi tạo cấu trúc bảng (schema.sql) và chèn dữ liệu mẫu (data.sql).
 */
public class DatabaseInitializer {

    public static boolean initializeDatabase() {
        System.out.println("=== BẮT ĐẦU KHỞI TẠO DỮ LIỆU MẪU CSDL ===");
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement()) {

            // 1. Chạy schema.sql
            System.out.println("1. Tạo cấu trúc bảng (schema.sql)...");
            String schemaSql = loadSqlScript("schema.sql");
            if (schemaSql != null && !schemaSql.isEmpty()) {
                stmt.execute(schemaSql);
                System.out.println("-> Cấu trúc bảng đã được tạo thành công!");
            } else {
                System.err.println("-> Không tìm thấy file schema.sql!");
                return false;
            }

            // 2. Chạy data.sql
            System.out.println("2. Chèn dữ liệu mẫu (data.sql)...");
            String dataSql = loadSqlScript("data.sql");
            if (dataSql != null && !dataSql.isEmpty()) {
                stmt.execute(dataSql);
                System.out.println("-> Dữ liệu mẫu đã được nạp thành công!");
            } else {
                System.err.println("-> Không tìm thấy file data.sql!");
                return false;
            }

            System.out.println("=== KHỞI TẠO HOÀN TẤT THÀNH CÔNG! ===");
            return true;
        } catch (Exception e) {
            System.err.println("Lỗi khi khởi tạo CSDL: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private static String loadSqlScript(String fileName) {
        try (InputStream is = DatabaseInitializer.class.getClassLoader().getResourceAsStream(fileName)) {
            if (is == null) return null;
            BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
            return sb.toString();
        } catch (Exception e) {
            System.err.println("Lỗi đọc file " + fileName + ": " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        initializeDatabase();
    }
}
