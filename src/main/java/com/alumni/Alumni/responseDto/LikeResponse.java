package com.alumni.Alumni.responseDto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LikeResponse {

    private Long postId;
    private Boolean liked;
    private int likeCount;

}
