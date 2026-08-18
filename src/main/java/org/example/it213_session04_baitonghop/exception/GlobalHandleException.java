package org.example.it213_session04_baitonghop.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalHandleException {
    private final ChatClient chatClient;

    public GlobalHandleException(ChatClient.Builder chatClient){
        this.chatClient = chatClient.build();
    }


    @ExceptionHandler(ConstraintViolationException.class)
    public String handleConstraintViolation(ConstraintViolationException ex) {
        List<String> errors = new ArrayList<>();
        for (ConstraintViolation<?> violation : ex.getConstraintViolations()){
            errors.add(violation.getMessage());
        }

        String prompt = """
                Dưới đây là thông tin các lỗi người dùng nhập thiếu khi đặt phòng,
                bạn hãy format lại và trả lời khách nhé:
                %s
         
                """.formatted(errors.stream().collect(Collectors.joining("\n")));
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    @ExceptionHandler(Exception.class)
    public String handleException(Exception e){
        String prompt = """
                Dưới đây là thông tin các lỗi người dùng nhập thiếu khi đặt phòng,
                bạn hãy format lại và trả lời khách nhé:
                %s
         
                """.formatted(e.getMessage());
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
