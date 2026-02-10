package com.alumni.Alumni.service;

import com.alumni.Alumni.dto.AlumniProfileDto;

public interface AlumniService {
    
    String updateAlumniProfile(Long userId,AlumniProfileDto alumniProfileDto) throws Exception;
    AlumniProfileDto getAluminiByUserId(Long userId);

}
