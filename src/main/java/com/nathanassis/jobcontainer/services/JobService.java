package com.nathanassis.jobcontainer.services;

import com.nathanassis.jobcontainer.models.Job;
import com.nathanassis.jobcontainer.repositories.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class JobService {
    @Autowired
    private JobRepository jobRepository;

    public Job getById(Long id) {
        return jobRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found")
        );
    }

    public List<Job> getAll() {
        return jobRepository.findAll();
    }
}
