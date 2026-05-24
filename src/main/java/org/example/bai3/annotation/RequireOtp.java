package org.example.bai3.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom annotation đánh dấu các method yêu cầu xác thực OTP.
 * Aspect sẽ intercept và kiểm tra Header X-OTP trước khi cho phép thực thi.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RequireOtp {
}
