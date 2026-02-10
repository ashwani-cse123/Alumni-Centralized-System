package com.alumni.Alumni.responseDto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AllPostResponse {

    private Long id;
    private String content;
    private String imageUrl;
    private Long userid;
    private String userName;
    private String userEmail;
    private int likeCount;
    private Boolean likeByme;
    private int commentCount;

}
