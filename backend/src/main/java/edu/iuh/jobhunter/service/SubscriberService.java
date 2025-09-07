package edu.iuh.jobhunter.service;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import edu.iuh.jobhunter.domain.Skill;
import edu.iuh.jobhunter.domain.Subscriber;
import edu.iuh.jobhunter.repository.JobRepository;
import edu.iuh.jobhunter.repository.SkillRepository;
import edu.iuh.jobhunter.repository.SubscriberRepository;

@Service
public class SubscriberService {
    private final SubscriberRepository subscriberRepository;
    private final SkillRepository skillRepository;
    private final JobRepository jobRepository;

    // private final EmailService emailService;
    public SubscriberService(SubscriberRepository subscriberRepository, SkillRepository skillRepository,
            JobRepository jobRepository) {
        this.subscriberRepository = subscriberRepository;
        this.skillRepository = skillRepository;
        this.jobRepository = jobRepository;
    }

    public boolean isExistsByEmail(String email) {
        return this.subscriberRepository.existsByEmail(email);
    }

    public Subscriber create(Subscriber subscriber) {
        if (subscriber.getSkills() != null) {
            List<Long> reqSkills = subscriber.getSkills()
                    .stream().map(x -> x.getId()).collect(Collectors.toList());
            List<Skill> dbSkills = this.skillRepository.findByIdIn(reqSkills);
            subscriber.setSkills(dbSkills);
        }
        return this.subscriberRepository.save(subscriber);
    }

    public Subscriber update(Subscriber subDB, Subscriber subsRequest) {
        if (subsRequest.getSkills() != null) {
            List<Long> reqSkills = subsRequest.getSkills()
                    .stream().map(x -> x.getId()).collect(Collectors.toList());

            List<Skill> dbSkills = this.skillRepository.findByIdIn(reqSkills);
            subDB.setSkills(dbSkills);
        }
        return this.subscriberRepository.save(subDB);
    }

    public Subscriber findById(Long id) {
        return this.subscriberRepository.findById(id).orElse(null);
    }

    // public EmailJobResponse convertJobToSendEmail(Job job) {
    //     EmailJobResponse res = new EmailJobResponse();
    //     res.setName(job.getName());
    //     res.setSalary(job.getSalary());
    //     res.setCompany(new EmailJobResponse.CompanyEmail(job.getCompany().getName()));
    //     List<Skill> skills = job.getSkills();
    //     List<EmailJobResponse.SkillEmail> s = skills.stream()
    //             .map(skill -> new EmailJobResponse.SkillEmail(skill.getName()))
    //             .collect(Collectors.toList());
    //     res.setSkills(s);
    //     return res;
    // }

    // public void sendSubscribersEmailJobs() {
    //     List<Subscriber> listSubs = this.subscriberRepository.findAll();
    //     if (!listSubs.isEmpty()) {
    //         for (Subscriber sub : listSubs) {
    //             List<Skill> listSkills = sub.getSkills();
    //             if (listSkills != null && !listSkills.isEmpty()) {
    //                 List<Job> listJobs = this.jobRepository.findBySkillsIn(listSkills);
    //                 if (listJobs != null && !listJobs.isEmpty()) {

    //                     List<EmailJobResponse> arr = listJobs.stream().map(
    //                             job -> this.convertJobToSendEmail(job)).collect(Collectors.toList());

    //                     this.emailService.sendEmailFromTemplateSync(
    //                             sub.getEmail(),
    //                             "Cơ hội việc làm hot đang chờ đón bạn, khám phá ngay",
    //                             "job",
    //                             sub.getName(),
    //                             arr);
    //                 }
    //             }
    //         }
    //     }
    // }

}
