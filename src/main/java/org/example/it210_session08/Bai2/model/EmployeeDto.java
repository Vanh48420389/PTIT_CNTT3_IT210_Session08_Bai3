package org.example.it210_session08.Bai2.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeDto {

    @NotNull(message = "Vui lòng nhập tuổi")
    @Min(value = 18, message = "Tuổi nhân viên phải từ 18 trở lên")
    @Max(value = 60, message = "Tuổi nhân viên không được vượt quá 60")
    private Integer age;

    @NotBlank(message = "Vui lòng nhập email")
    @Email(message = "Email không đúng định dạng hợp lệ")
    private String email;

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}