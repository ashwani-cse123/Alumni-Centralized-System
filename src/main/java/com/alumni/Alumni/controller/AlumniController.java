package com.alumni.Alumni.controller;

import org.springframework.web.bind.annotation.RestController;

import com.alumni.Alumni.dto.AlumniProfileDto;
import com.alumni.Alumni.dto.JobPostRequestDto;
import com.alumni.Alumni.service.AlumniService;
import com.alumni.Alumni.service.JobPostService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/api/v1/alumni")
@CrossOrigin("*")
public class AlumniController {

    @Autowired
    private AlumniService alumniService;

    @Autowired
    private JobPostService jobPostService;

    @PutMapping("/updateProfile/{userId}")
    public String putMethodName(@PathVariable Long userId, @RequestBody AlumniProfileDto dto) throws Exception {
        String response = alumniService.updateAlumniProfile(userId, dto);
        return response;
    }

    @GetMapping("/getAlumni/{userId}")
    public ResponseEntity<?> getMethodName(@PathVariable Long userId) {
        AlumniProfileDto response = alumniService.getAluminiByUserId(userId);
        return ResponseEntity.ok(response);

    }

    @PostMapping("/postJob/{userId}")
    public String postMethodName(@PathVariable Long userId, @RequestBody JobPostRequestDto jobPostRequestDto) {
        String response = jobPostService.createJobPost(userId, jobPostRequestDto);
        return response;
    }

    @GetMapping("/getAllJobs")
    public ResponseEntity<?> getMethodName() {
        return ResponseEntity.ok(jobPostService.getAllJobPosts());
    }

    @DeleteMapping("/deleteJob/{jobId}")
    public String deleteJob(@PathVariable Long jobId) {
        String response = jobPostService.deleteJobById(jobId);
        return response;
    }

    @GetMapping("/getAllJobs/{userId}")
    public ResponseEntity<?> getAllJobById(@PathVariable Long userId) {
        return ResponseEntity.ok(jobPostService.getJobByUserId(userId));
    }

    @GetMapping("/getAllJobsByJobId/{jobId}")
    public ResponseEntity<?> getAllJobByJobId(@PathVariable Long jobId) {
        return ResponseEntity.ok(jobPostService.getJobByJobId(jobId));
    }
    

}
