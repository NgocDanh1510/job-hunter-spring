package edu.iuh.jobhunter.controller;

import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turkraft.springfilter.boot.Filter;

import edu.iuh.jobhunter.domain.Job;
import edu.iuh.jobhunter.domain.response.ResultPaginationDTO;
import edu.iuh.jobhunter.domain.response.job.ResCreateJobDTO;
import edu.iuh.jobhunter.domain.response.job.ResUpdateJobDTO;
import edu.iuh.jobhunter.service.JobService;
import edu.iuh.jobhunter.util.annotation.ApiMessage;
import edu.iuh.jobhunter.util.error.IdInvalidException;
import jakarta.validation.Valid;

@RequestMapping(path = "/api/v1")
@RestController
public class JobController {
    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/jobs")
    @ApiMessage("Create a job")
    public ResponseEntity<ResCreateJobDTO> create(@Valid @RequestBody Job job) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                this.jobService.create(job)
        );
    }

    @PutMapping("/jobs")
    @ApiMessage("Update a job")
    public ResponseEntity<ResUpdateJobDTO> update(@Valid @RequestBody Job job) throws IdInvalidException {
        Optional<Job> currentJobs = this.jobService.fetchJobById(job.getId());
        if (!currentJobs.isPresent()) {
            throw new IdInvalidException("Job id not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(this.jobService.update(job, currentJobs.get()));
    }

    @DeleteMapping("/jobs/{id}")
    @ApiMessage("Delete job by id")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) throws IdInvalidException {
        Optional<Job> currentJobs = this.jobService.fetchJobById(id);
        if (!currentJobs.isPresent()) {
            throw new IdInvalidException("Job id not found");
        }
        this.jobService.delete(id);
        return ResponseEntity.ok().body(null);
    }

    @GetMapping("/jobs/{id}")
    @ApiMessage("Get job by id")
    public ResponseEntity<Job> getJob(@PathVariable("id") Long id) throws IdInvalidException {
        Optional<Job> currentJobs = this.jobService.fetchJobById(id);
        if (!currentJobs.isPresent()) {
            throw new IdInvalidException("Job id not found");
        }
        return ResponseEntity.ok().body(currentJobs.get());
    }

    @GetMapping("/jobs")
    @ApiMessage("Get job with pagination")
    public ResponseEntity<ResultPaginationDTO> getAll(@Filter Specification<Job> spec, Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(this.jobService.fetchAllJob(spec, pageable));
    }
}
