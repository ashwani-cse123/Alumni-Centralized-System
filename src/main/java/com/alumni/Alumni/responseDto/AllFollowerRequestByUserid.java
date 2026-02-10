package com.alumni.Alumni.responseDto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AllFollowerRequestByUserid {

    private Long requestId;
    private Long senderId;
    private String senderName;

}
