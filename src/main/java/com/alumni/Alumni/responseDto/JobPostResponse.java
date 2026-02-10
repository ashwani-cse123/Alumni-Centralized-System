package com.alumni.Alumni.responseDto;

import java.time.LocalDateTime;

import com.alumni.Alumni.enums.JobType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobPostResponse {

    private Long id;
    private String title;
    private String description;
    private String company;
    private String location;
    private String image;
    private JobType jobType;
    private String applyLink;

    private String alumniName;
    private String alumniEmail;

    private LocalDateTime createdAt;

}
