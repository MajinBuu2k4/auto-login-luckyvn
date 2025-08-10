package com.vanphuc.autologin;

// Class này sẽ quản lý việc lưu và đọc mật khẩu
public class AutoLoginConfig {
    // Mật khẩu mặc định, sẽ được thay đổi thông qua Mod Menu
    private static String password = "password";

    public static String getPassword() {
        return password;
    }

    public static void setPassword(String newPassword) {
        password = newPassword;
        // Sau này bạn có thể thêm logic để lưu mật khẩu vào file cấu hình
    }
}