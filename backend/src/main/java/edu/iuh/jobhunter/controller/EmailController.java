package edu.iuh.jobhunter.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.iuh.jobhunter.service.EmailService;
import edu.iuh.jobhunter.util.annotation.ApiMessage;

@RestController
@RequestMapping("/api/v1")
public class EmailController {
    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("/email")
    @ApiMessage("Send simple email")
    public String sendSimpleEmail() {
        // this.emailService.sendSimpleEmail();
        // this.emailService.sendEmailSync(
        //         "nguyentannghi5722@gmail.com",
        //         "Test Email",
        //         "<h1><b>This is a test email sent from Spring Boot application.</b></h1>",
        //         false,
        //         true);
        this.emailService.sendEmailFromTemplateSync(
                "nguyentannghi5722@gmail.com",
                "Test Email From Template",
                "job");

        return "Email sent successfully!";
    }
}
