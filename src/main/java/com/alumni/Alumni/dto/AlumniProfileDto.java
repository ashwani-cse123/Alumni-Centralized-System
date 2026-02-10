package com.alumni.Alumni.dto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AlumniProfileDto {
    
    private Long usersId;
    private String name;
    private String batch;
    private String branch;
    private String company;
    private String designation;
    private String linkedinUrl;
    private String imageUrl;

}
