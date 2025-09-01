package edu.iuh.jobhunter.domain.response;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

import edu.iuh.jobhunter.util.constant.GenderEnum;
@Getter
@Setter
public class ResCreateUserDTO {
    private long id;
    private String name;
    private String email;
    private GenderEnum gender;
    private  String address;
    private int age;
    private Instant createdAt;
    private CompanyUser company;

    @Getter
    @Setter
    public static class CompanyUser{
        private long id;
        private String name;
    }
}
