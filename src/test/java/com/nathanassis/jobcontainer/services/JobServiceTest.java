package com.nathanassis.jobcontainer.services;

import com.nathanassis.jobcontainer.models.Job;
import com.nathanassis.jobcontainer.models.enums.LevelEnum;
import com.nathanassis.jobcontainer.models.enums.SourceEnum;
import com.nathanassis.jobcontainer.repositories.JobRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class JobServiceTest {
    @InjectMocks
    private JobService jobService;

    @Mock
    private JobRepository jobRepository;

    @Test
    public void getById_shouldReturnJob() {
        Long jobId = 1L;
        Job mockJob = new Job(
                "fake title",
                "fake description",
                SourceEnum.LINKEDIN,
                "fake url",
                LevelEnum.INTERN
        );
        when(jobRepository.findById(jobId)).thenReturn(Optional.of(mockJob));

        Job result = jobService.getById(jobId);

        assertNotNull(result);
        assertEquals("fake title", result.getTitle());
        verify(jobRepository, times(1)).findById(jobId);
    }

    @Test
    public void getById_shouldThrowException_whenJobNotFound() {
        Long jobId = 1L;
        when(jobRepository.findById(jobId)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class, () -> jobService.getById(jobId)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        assertEquals("Job not found", exception.getReason());
        verify(jobRepository, times(1)).findById(jobId);
    }

    @Test
    public void getById_shouldThrowException_whenIdIsNull() {
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class, () -> jobService.getById(null)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertEquals("Invalid id", exception.getReason());
        verify(jobRepository, never()).findById(any());
    }

    @Test
    public void getById_shouldThrowException_whenIdIsInvalid() {
        Long invalidId = -1L;

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class, () -> jobService.getById(invalidId)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertEquals("Invalid id", exception.getReason());
        verify(jobRepository, never()).findById(any());
    }
}
