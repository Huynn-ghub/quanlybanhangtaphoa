package com.quanlybanhang;

import org.mindrot.jbcrypt.BCrypt;

public class TestBCrypt {
    public static void main(String[] args) {
        String password = "123456";
        String newHash = BCrypt.hashpw(password, BCrypt.gensalt());
        System.out.println("VALID_HASH_FOR_123456: " + newHash);
        System.out.println("Check: " + BCrypt.checkpw("123456", newHash));
    }
}
