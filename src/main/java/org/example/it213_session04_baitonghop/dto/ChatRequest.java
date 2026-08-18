package org.example.it213_session04_baitonghop.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ChatRequest{
        @NotBlank(message = "Nội dung câu nhắn của khách hàng không được để trống")
        String message;

}
