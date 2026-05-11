package org.example.project_java_web_n3.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MentoringSessionDTO {


    @NotNull(message = "Vui lòng chọn giảng viên")
    private Long lecturerId;


    @NotNull(message = "Vui lòng chọn ngày học")
    @FutureOrPresent(message = "Ngày đặt không được trong quá khứ")
    private LocalDate sessionDate;

    @NotNull(message = "Vui lòng chọn giờ học")
    private LocalTime startTime;
}