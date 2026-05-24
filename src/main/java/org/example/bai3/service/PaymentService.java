package org.example.bai3.service;

import org.example.bai3.annotation.RequireManagerApproval;
import org.example.bai3.annotation.RequireOtp;
import org.example.bai3.dto.PaymentRequest;
import org.example.bai3.dto.RefundRequest;
import org.example.bai3.entity.Transaction;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Service xử lý các nghiệp vụ thanh toán.
 *
 * Lưu ý quan trọng: Service này KHÔNG chứa bất kỳ logic kiểm tra OTP
 * hay kiểm tra quyền MANAGER nào. Toàn bộ cross-cutting concern đó
 * được xử lý bởi AOP Aspect thông qua @RequireOtp và @RequireManagerApproval.
 */
@Service
public class PaymentService {

    private final AtomicLong idGenerator = new AtomicLong(1);

    /**
     * Xử lý thanh toán nội địa — không yêu cầu bảo mật cao.
     */
    public Transaction processDomesticPayment(PaymentRequest request) {
        Transaction tx = new Transaction(
                idGenerator.getAndIncrement(),
                "TXN-DOM-" + System.currentTimeMillis(),
                request.getAmount(),
                request.getCurrency(),
                "DOMESTIC"
        );
        System.out.println("[Service] Domestic payment processed: " + tx);
        return tx;
    }

    /**
     * Xử lý thanh toán quốc tế — được bảo vệ bởi @RequireOtp.
     * Aspect sẽ kiểm tra OTP trước khi method này được gọi.
     */
    @RequireOtp
    public Transaction processInternationalPayment(PaymentRequest request) {
        Transaction tx = new Transaction(
                idGenerator.getAndIncrement(),
                "TXN-INT-" + System.currentTimeMillis(),
                request.getAmount(),
                request.getCurrency(),
                "INTERNATIONAL"
        );
        System.out.println("[Service] International payment processed: " + tx);
        return tx;
    }

    /**
     * Xử lý hoàn tiền — được bảo vệ bởi @RequireManagerApproval.
     * Aspect sẽ kiểm tra quyền MANAGER trước khi method này được gọi.
     */
    @RequireManagerApproval
    public Transaction processRefund(RefundRequest request) {
        Transaction tx = new Transaction(
                idGenerator.getAndIncrement(),
                request.getTransactionCode(),
                request.getAmount(),
                "VND",
                "REFUND"
        );
        System.out.println("[Service] Refund processed: " + tx);
        return tx;
    }
}
