package com.alumni.Alumni.responseDto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostRespone {

    private Long id;
    private String content;
    private LocalDateTime createdAt;
    private String imageUrl;
    
    private LoginResponse user;

    private int likeCount;
    private int commentCount;

}
