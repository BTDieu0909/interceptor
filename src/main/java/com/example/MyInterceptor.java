package com.example;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class MyInterceptor implements HandlerInterceptor {
        // 1. Chạy TRƯỚC khi vào Controller
        @Override
        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
            // A. Bắt đầu bấm giờ
            long startTime = System.currentTimeMillis();
            request.setAttribute("startTime", startTime);

            // B. Kiểm tra đăng nhập (Bài tập yêu cầu)
            HttpSession session = request.getSession();
            if (session.getAttribute("user") == null) {
                System.out.println(" Chưa đăng nhập! Chặn lại.");
                // Nếu chưa login thì đá về trang lỗi hoặc trang login
                response.sendRedirect("/login-page");
                return false; // FALSE = Chặn, không cho đi tiếp
            }

            return true; // TRUE = Cho phép đi tiếp
        }

        // 2. Chạy SAU khi xong việc
        @Override
        public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
            long startTime = (Long) request.getAttribute("startTime");
            long endTime = System.currentTimeMillis();
            System.out.println("⏱️ Thời gian xử lý: " + (endTime - startTime) + "ms");
        }
    }
