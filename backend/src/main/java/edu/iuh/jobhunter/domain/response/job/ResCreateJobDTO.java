package edu.iuh.jobhunter.domain.response.job;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

import edu.iuh.jobhunter.util.constant.LevelEnum;

@Getter
@Setter
public class ResCreateJobDTO {
    private Long id;
    private String name;
    private String location;
    private double salary;
    private int quantity;
    private LevelEnum level;
    private Instant startDate;
    private Instant endDate;
    private boolean active;
    private List<String> skills;
    private Instant createAt;
    private String createdBy;
}
