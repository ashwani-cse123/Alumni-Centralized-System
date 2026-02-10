package com.alumni.Alumni.dto;

import com.alumni.Alumni.enums.JobType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobPostRequestDto {

    private String title;
    private String image;
    private String description;
    private String company;
    private String location;
    private JobType jobType;
    private String applyLink;

}
