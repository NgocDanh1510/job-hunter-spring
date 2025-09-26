package edu.iuh.jobhunter.controller;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.iuh.jobhunter.service.EmailService;
import edu.iuh.jobhunter.service.SubscriberService;
import edu.iuh.jobhunter.util.annotation.ApiMessage;

@RestController
@RequestMapping("/api/v1")
public class EmailController {
    private final EmailService emailService;
    private final SubscriberService subscriberService;

    public EmailController(EmailService emailService, SubscriberService subscriberService) {
        this.emailService = emailService;
        this.subscriberService = subscriberService;
    }

    @GetMapping("/email")
    @ApiMessage("Send simple email")
    // Tự động gửi email cho người đăng ký mỗi 10s một lần
    // @Scheduled(cron = "*/10 * * * * *") // every 10s
    // @Transactional
    public String sendSimpleEmail() {
        System.out.println("Start send email to subscribers...");
        this.subscriberService.sendSubscribersEmailJobs();
        return "Email sent successfully!";
    }
}
