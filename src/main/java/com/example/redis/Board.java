package com.example.redis;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Entity
@Table(name = "boards")
public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String content;

    /*
      데이터베이스에 저장될 때 필드의 값을 관리하고,
      JSON 데이터로 변환할 때 일관된 형식으로 처리되도록 설정
     */
    @CreatedDate
    // 직렬화/역직렬화 시 해당 필드를 지정된 형식으로 처리
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    // 직렬화할 때 LocalDateTimeSerializer 를 사용
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    // 역직렬화할 때 LocalDateTimeDeserializer 를 사용
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}

