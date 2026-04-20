package com.employee.model;

import jakarta.validation.constraints.*;

public class Employee {

    @NotBlank(message = "Mã nhân viên không được để trống")
    @Pattern(regexp = "NV\\d{3}", message = "Mã nhân viên phải có dạng NV001, NV002, ...")
    private String id;

    @NotBlank(message = "Họ tên bắt buộc nhập")
    @Size(min = 5, max = 50, message = "Họ tên phải từ 5 đến 50 ký tự")
    private String fullName;

    @NotBlank(message = "Chức vụ không được để trống")
    private String position;

    @NotNull(message = "Lương không được để trống")
    @Positive(message = "Lương phải lớn hơn 0")
    private Double salary;

    private String avatar;

    public Employee() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }

    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
}