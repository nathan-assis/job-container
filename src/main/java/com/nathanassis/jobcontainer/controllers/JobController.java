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
    public ResponseEntity<List<Job>> showAll(
            @RequestParam(value = "l", required = false) List<Integer> levels,
            @RequestParam(value = "s", required = false) List<Integer> sources,
            @RequestParam(value = "t", required = false) Integer minutes
    ) {
        return ResponseEntity.ok(jobService.getAll(levels, sources, minutes));
    }

    @GetMapping("{id}")
    public ResponseEntity<Job> show(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getById(id));
    }
}
