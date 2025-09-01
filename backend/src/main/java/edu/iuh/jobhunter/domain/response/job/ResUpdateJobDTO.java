package edu.iuh.jobhunter.domain.response.job;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

import edu.iuh.jobhunter.util.constant.LevelEnum;

@Getter
@Setter
public class ResUpdateJobDTO {
    private Long id;
    private String name;
    private String location;
    private double salary;
    private int quantity;
    private LevelEnum level;
    private boolean active;
    private String description;
    private Instant startDate;
    private Instant endDate;
    private List<String> skills;
}
