package com.alumni.Alumni.responseDto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentResponse {

    private Long id;
    private String commentText;
    private LocalDateTime createdAt;

    private LoginResponse user;

}
