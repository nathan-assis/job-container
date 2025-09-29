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
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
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

    private List<Job> getAll_setUp() {
        Job mockJob1 = new Job(
                "fake title1",
                "fake description1",
                SourceEnum.LINKEDIN,
                "fake url1",
                LevelEnum.INTERN
        );
        Job mockJob2 = new Job(
                "fake title2",
                "fake description2",
                SourceEnum.LINKEDIN,
                "fake url2",
                LevelEnum.JUNIOR
        );
        Job mockJob3 = new Job(
                "fake title3",
                "fake description3",
                SourceEnum.GLASSDOOR,
                "fake url3",
                LevelEnum.INTERN
        );
        Job mockJob4 = new Job(
                "fake title4",
                "fake description4",
                SourceEnum.GLASSDOOR,
                "fake url4",
                LevelEnum.JUNIOR
        );
        return Arrays.asList(mockJob1, mockJob2, mockJob3, mockJob4);
    }

    @Test
    @SuppressWarnings("unchecked")
    public void getAll_shouldReturnAllJobs() {
        List<Job> mockJobs = getAll_setUp();
        when(jobRepository.findAll(any(Specification.class)))
                .thenReturn(mockJobs);

        List<Job> result = jobService.getAll(null, null, null);

        assertThat(result).hasSize(4);
        assertThat(result).containsExactly(mockJobs.get(0), mockJobs.get(1), mockJobs.get(2), mockJobs.get(3));
        verify(jobRepository, times(1)).findAll(any(Specification.class));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void getAll_shouldFilterByMinutes() {
        Job mockJob = new Job(
                "fake title",
                "fake description",
                SourceEnum.LINKEDIN,
                "fake url",
                LevelEnum.INTERN
        );
        when(jobRepository.findAll(any(Specification.class)))
                .thenReturn(Collections.singletonList(mockJob));

        List<Job> result = jobService.getAll(null, null, 60);

        assertThat(result).hasSize(1);
        assertThat(result.get(0)).isEqualTo(mockJob);
        verify(jobRepository, times(1)).findAll(any(Specification.class));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void getAll_shouldReturnEmptyList() {
        List<Job> mockJobs = getAll_setUp();
        when(jobRepository.findAll(any(Specification.class)))
                .thenReturn(Collections.emptyList());

        List<Job> result = jobService.getAll(null, null, null);

        assertEquals(0, result.size());
        assertTrue(result.isEmpty());

        verify(jobRepository, times(1)).findAll(any(Specification.class));
    }
}
