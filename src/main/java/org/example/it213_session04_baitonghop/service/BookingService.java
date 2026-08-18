package org.example.it213_session04_baitonghop.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.it213_session04_baitonghop.dto.BookingRequestDTO;
import org.example.it213_session04_baitonghop.dto.ChatRequest;
import org.example.it213_session04_baitonghop.entity.Booking;
import org.example.it213_session04_baitonghop.repository.BookingRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@Validated
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ChatClient chatClient;
    private final BeanOutputConverter<BookingRequestDTO> beanOutputConverter = new BeanOutputConverter<>(BookingRequestDTO.class);

    public BookingService(BookingRepository bookingRepository, ChatClient.Builder chatClient) {
        this.bookingRepository = bookingRepository;
        this.chatClient = chatClient.build();
    }


    @Transactional
    public String createBooking(ChatRequest chatRequest) {
        String output = chatClient.prompt()
                .system("""
                        Bạn là nhân viên lễ tân. Hôm nay là ngày
                        Bạn hãy trích xuất thông tin đặt phòng từ tin nhắn người dùng gửi lên, nhớ không được bịa ra 
                        và chuyển đổi sang đối tượng BookingRequestDTO, nếu thông tin nào không có thì để null, 
                        lưu ý date dưới dạng yyyy-MM-ddTHH:mm:ss (ví dụ 2026-08-18T09:00:00)
                        rawText : %s
                        format : {%s}
                        """.formatted(LocalDateTime.now().toString(),chatRequest.getMessage(), beanOutputConverter.getFormat()))
                .user(chatRequest.getMessage())
                .options(ChatOptions.builder().temperature(0.3).build())
                .call()
                .content();
        BookingRequestDTO bookingRequestDTO = beanOutputConverter.convert(output);
        return convertAndSaveBooking(bookingRequestDTO);
    }

    private String convertAndSaveBooking(@Valid BookingRequestDTO dto){
        try {
            Booking booking = Booking.builder()
                    .customerName(dto.getCustomerName())
                    .numberOfGuests(dto.getNumberOfGuest())
                    .checkInDate(dto.getCheckInDate())
                    .checkOutDate(dto.getCheckOutDate())
                    .budget(dto.getBudget())
                    .createdAt(LocalDateTime.now())
                    .build();

            bookingRepository.save(booking);
            return "Đặt phòng thành công";
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
