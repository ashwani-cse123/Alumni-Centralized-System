package com.alumni.Alumni.service;

import java.util.List;

import com.alumni.Alumni.dto.JobPostRequestDto;
import com.alumni.Alumni.entity.JobPost;
import com.alumni.Alumni.responseDto.JobPostResponse;

public interface JobPostService {

    String createJobPost(Long userId, JobPostRequestDto dto);

    List<JobPostResponse> getAllJobPosts();

    String deleteJobById(Long jobId);

    List<JobPost> getJobByUserId(Long userId);

    JobPostResponse getJobByJobId(Long jobId);

}
