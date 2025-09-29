package com.nathanassis.jobcontainer.services;

import com.nathanassis.jobcontainer.models.Job;
import com.nathanassis.jobcontainer.repositories.JobRepository;
import com.nathanassis.jobcontainer.specifications.JobSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class JobService {
    @Autowired
    private JobRepository jobRepository;

    public List<Job> getAll(
            List<Integer> levels,
            List<Integer> sources,
            Integer minutes
    ) {
        return jobRepository.findAll(JobSpecification.hasLevels(levels)
                .and(JobSpecification.hasSources(sources))
                .and(JobSpecification.createdWithinLastMinutes(minutes))
        );
    }

    public Job getById(Long id) {
        if (id == null || id < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid id");
        }
        return jobRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found")
        );
    }
}
