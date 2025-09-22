package com.nathanassis.jobcontainer.controllers;

import com.nathanassis.jobcontainer.models.Job;
import com.nathanassis.jobcontainer.services.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vagas")
public class JobController {
    @Autowired
    private JobService jobService;

    @GetMapping
    public ResponseEntity<List<Job>> showAll() {
        return ResponseEntity.ok(jobService.getAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<Job> show(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getById(id));
    }
}
