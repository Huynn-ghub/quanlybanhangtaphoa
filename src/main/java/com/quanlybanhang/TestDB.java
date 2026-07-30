package com.quanlybanhang;

import com.quanlybanhang.dao.UserDAO;
import com.quanlybanhang.model.User;

public class TestDB {
    public static void main(String[] args) {
        UserDAO dao = new UserDAO();
        User admin = dao.login("admin", "admin123");
        System.out.println("Admin Login Test: " + (admin != null ? "SUCCESS (" + admin.getFullName() + ")" : "FAILED"));

        User nv = dao.login("nv01", "123456");
        System.out.println("NV01 Login Test: " + (nv != null ? "SUCCESS (" + nv.getFullName() + ")" : "FAILED"));
    }
}
