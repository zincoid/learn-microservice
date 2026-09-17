package com.zincoid.es.domain.po;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Data
@Builder
public class MessageDoc {

    private String id;
    private Long mid;
    private Long uid;
    private String name;
    private String content;
    private List<String> images;
    private LocalDateTime time;

    public static MessageDoc temp(long id) {
        return MessageDoc.builder()
                .id(String.valueOf(id))
                .mid(ThreadLocalRandom.current().nextLong(1, 1000000000L))
                .uid(1L)
                .name("Zincoid")
                .content("This is message " + id)
                .images(List.of("image_1_" + id, "image_2_" + id))
                .time(LocalDateTime.now())
                .build();
    }
}
