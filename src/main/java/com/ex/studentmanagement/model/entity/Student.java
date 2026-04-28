package com.ex.studentmanagement.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    @NotBlank(message = "Mã SV ko được để trống")
    @Pattern(regexp = "^SV\\d{4}$", message = "Mã SV phải đúng định dạng (VD: SV1234)")
    private String studentCode;

    @Column(nullable = false)
    @NotBlank(message = "Họ tên ko được để trống")
    @Size(min = 5, max = 100, message = "Họ tên có độ dài từ 5 - 100 ký tự")
    private String fullName;

    @Column(unique = true, nullable = false)
    @NotBlank(message = "Email ko được để trống")
    @Email(message = "Email phải đúng định dạng")
    private String email;

    @Column(nullable = false)
    @NotBlank(message = "Chuyên ngành không được để trống")
    @Pattern(
            regexp = "^(CNTT|Kinh tế|Ngoại ngữ)$",
            message = "Chỉ nhận 1 trong: CNTT, Kinh tế, Ngoại ngữ"
    )
    private String major;

    @Column(nullable = false)
    @NotNull(message = "GPA không được để trống")
    @Min(0)
    @Max(10)
    private Double gpa;
}

