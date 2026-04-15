package org.example.it210_session08.bai3.custom_validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.it210_session08.bai3.custom_validator.MultipleOfTenThousandValidator;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MultipleOfTenThousandValidator.class) // Chỉ định class chứa logic xử lý
@Target({ElementType.FIELD, ElementType.PARAMETER}) // Áp dụng được trên Field của DTO
@Retention(RetentionPolicy.RUNTIME)
public @interface MultipleOfTenThousand {

    String message() default "Số tiền rút phải là bội số của 10.000 VNĐ";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}