package com.alumni.Alumni.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alumni.Alumni.dto.JobPostRequestDto;
import com.alumni.Alumni.entity.JobPost;
import com.alumni.Alumni.entity.Users;
import com.alumni.Alumni.repository.AlumniRepository;
import com.alumni.Alumni.repository.JobPostRepository;
import com.alumni.Alumni.repository.UsersRepository;
import com.alumni.Alumni.responseDto.JobPostResponse;
import com.alumni.Alumni.service.JobPostService;

@Service
public class JobPostServiceImpl implements JobPostService {

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private JobPostRepository jobPostRepository;

    @Autowired
    private AlumniRepository alumniRepository;

    @Override
    public String createJobPost(Long userId, JobPostRequestDto dto) {
        if (userId == null) {
            return "id is null plese verify..";
        }
        Users alumniUser = usersRepository.findById(userId).get();
        if (alumniUser.getAlumini() == null) {
            return "plese complete your profile first then use all the features..";
        }
        JobPost post = new JobPost();
        post.setTitle(dto.getTitle());
        post.setImage(dto.getImage());
        post.setDescription(dto.getDescription());
        post.setCompany(dto.getCompany());
        post.setLocation(dto.getLocation());
        post.setJobType(dto.getJobType());
        post.setApplyLink(dto.getApplyLink());
        post.setCreatedAt(LocalDateTime.now());
        post.setCreatedBy(alumniUser);

        jobPostRepository.save(post);

        return "Job / Internship post created successfully";
    }

    @Override
    public List<JobPostResponse> getAllJobPosts() {

        return jobPostRepository.findAll().stream().map(post -> {
            JobPostResponse dto = new JobPostResponse();
            dto.setId(post.getId());
            dto.setTitle(post.getTitle());
            dto.setDescription(post.getDescription());
            dto.setCompany(post.getCompany());
            dto.setLocation(post.getLocation());
            dto.setImage(post.getImage());
            dto.setJobType(post.getJobType());
            dto.setApplyLink(post.getApplyLink());
            dto.setCreatedAt(post.getCreatedAt());

            dto.setAlumniName(post.getCreatedBy().getName());
            dto.setAlumniEmail(post.getCreatedBy().getEmail());

            return dto;
        }).toList();

    }

    @Override
    public String deleteJobById(Long jobId) {
        JobPost existJob = jobPostRepository.findById(jobId).get();
        if (existJob == null) {
            return "no job is here...";
        }
        jobPostRepository.deleteById(jobId);
        return "job delete successfully...";
    }

    @Override
    public List<JobPost> getJobByUserId(Long userId) {
        Users users = usersRepository.findById(userId).get();
        return jobPostRepository.findByCreatedBy(users);
    }

    @Override
    public JobPostResponse getJobByJobId(Long jobId) {
        JobPost post = jobPostRepository.findById(jobId).orElseThrow(()-> new RuntimeException("error"));
        JobPostResponse dto = new JobPostResponse();
             dto.setId(post.getId());
            dto.setTitle(post.getTitle());
            dto.setDescription(post.getDescription());
            dto.setCompany(post.getCompany());
            dto.setLocation(post.getLocation());
            dto.setImage(post.getImage());
            dto.setJobType(post.getJobType());
            dto.setApplyLink(post.getApplyLink());
            dto.setCreatedAt(post.getCreatedAt());

            dto.setAlumniName(post.getCreatedBy().getName());
            dto.setAlumniEmail(post.getCreatedBy().getEmail());
        return dto;
    }

}
