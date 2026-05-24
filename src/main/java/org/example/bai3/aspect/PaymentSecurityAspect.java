package org.example.bai3.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.example.bai3.annotation.RequireManagerApproval;
import org.example.bai3.annotation.RequireOtp;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;

/**
 * AOP Aspect xử lý toàn bộ logic bảo mật cho Payment Gateway.
 *
 * Sử dụng @annotation(...) Pointcut thay vì execution(...) để đảm bảo
 * bảo mật không bị vô hiệu hóa khi đổi tên method.
 */
@Aspect
@Component
public class PaymentSecurityAspect {

    // OTP mặc định của hệ thống (thực tế nên lấy từ config/secret store)
    private static final String VALID_OTP = "123456";

    /**
     * Intercept tất cả method được đánh dấu @RequireOtp.
     * Kiểm tra Header X-OTP từ HTTP request hiện tại.
     *
     * Pointcut dùng @annotation — không phụ thuộc tên method.
     */
    @Before("@annotation(requireOtp)")
    public void checkOtp(RequireOtp requireOtp) {
        HttpServletRequest request = getCurrentRequest();

        String otp = request.getHeader("X-OTP");

        if (otp == null || otp.isBlank()) {
            throw new SecurityException("[OTP] Missing X-OTP header. International payment denied.");
        }

        if (!VALID_OTP.equals(otp)) {
            throw new SecurityException("[OTP] Invalid OTP value: '" + otp + "'. International payment denied.");
        }

        System.out.println("[Aspect] OTP verified successfully.");
    }

    /**
     * Intercept tất cả method được đánh dấu @RequireManagerApproval.
     * Kiểm tra Header X-Role từ HTTP request hiện tại.
     *
     * Pointcut dùng @annotation — không phụ thuộc tên method.
     */
    @Before("@annotation(requireManagerApproval)")
    public void checkManagerRole(RequireManagerApproval requireManagerApproval) {
        HttpServletRequest request = getCurrentRequest();

        String role = request.getHeader("X-Role");

        if (role == null || role.isBlank()) {
            throw new SecurityException("[ROLE] Missing X-Role header. Refund operation denied.");
        }

        if (!"MANAGER".equalsIgnoreCase(role)) {
            throw new SecurityException("[ROLE] Access denied. Required role: MANAGER, but got: '" + role + "'.");
        }

        System.out.println("[Aspect] Manager role verified successfully.");
    }

    /**
     * Lấy HttpServletRequest từ RequestContextHolder của Spring.
     */
    private HttpServletRequest getCurrentRequest() {
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        return attributes.getRequest();
    }
}
