package org.example.it210_session08.bai3.model;

import org.example.it210_session08.bai3.custom_validator.MultipleOfTenThousand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class WithdrawDto {

    @NotNull(message = "Số tiền rút không được để trống")

    @Min(value = 50000, message = "Số tiền rút tối thiểu phải là 50.000 VNĐ")

    @MultipleOfTenThousand(message = "Máy ATM chỉ hỗ trợ trả mệnh giá chẵn (bội số của 10.000 VNĐ)")
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}