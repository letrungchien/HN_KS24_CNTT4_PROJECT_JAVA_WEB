package org.example.project_java_web_n3.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AcademicEvaluationDTO {


    @NotNull(message = "Session không được để trống")
    private Long sessionId;


    @NotBlank(message = "Vui lòng nhập nhận xét")
    private String comment;


    @NotNull(message = "Vui lòng nhập điểm")
    @Min(value = 0, message = "Điểm phải >= 0")
    @Max(value = 10, message = "Điểm phải <= 10")
    private Integer score;


    @NotNull(message = "Vui lòng chọn thiết bị")
    private Long equipmentId;


    @NotNull(message = "Vui lòng nhập số lượng")
    @Min(value = 1, message = "Số lượng phải >= 1")
    private Integer quantity;
}