package org.example.it213_session04_baitonghop.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BookingRequestDTO{

        @NotBlank(message = "Tên khách hàng không được để trống")
        String customerName;

        @NotNull(message = "Số lượng khách không được để trống")
        @Min(value = 1, message = "Số lượng khách phải lớn hơn hoặc bằng 1")
        Integer numberOfGuest;

        @NotNull(message = "Ngày nhận phòng không được để trống")
        @FutureOrPresent(message = "Ngày nhận phòng phải ở thời điểm hiện tại hoặc tương lai")
        LocalDate checkInDate;

        @NotNull(message = "Ngày trả phòng không được để trống")
        @FutureOrPresent(message = "Ngày trả phòng phải ở thời điểm hiện tại hoặc tương lai")
        LocalDate checkOutDate;

        @NotNull(message = "Ngân sách không được để trống")
        @Min(value = 1000000, message = "Ngân sách tối thiểu là 1.000.000")
        BigDecimal budget;
}
