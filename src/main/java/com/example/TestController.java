package com.example;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    // Trang cần bảo mật
    @GetMapping("/admin")
    public String admin() throws InterruptedException {
        Thread.sleep(500); // Giả vờ xử lý chậm 500ms để test đo giờ
        return " Chúc mừng! Bạn đã vào được trang Admin.";
    }

    // Trang Login (Ai cũng vào được)
    @GetMapping("/login-page")
    public String loginPage() {
        return "Bạn chưa đăng nhập! Hãy vào /do-login để đăng nhập.";
    }

    // Hành động Login giả
    @GetMapping("/do-login")
    public String doLogin(HttpSession session) {
        session.setAttribute("user", "admin"); // Gán session
        return " Đã đăng nhập xong! Giờ hãy thử vào lại /admin xem.";
    }

}
