package edu.iuh.jobhunter.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.iuh.jobhunter.domain.Subscriber;
import edu.iuh.jobhunter.service.SubscriberService;
import edu.iuh.jobhunter.util.SecurityUtil;
import edu.iuh.jobhunter.util.annotation.ApiMessage;
import edu.iuh.jobhunter.util.error.IdInvalidException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class SubscriberController {
    private final SubscriberService subscriberService;

    public SubscriberController(SubscriberService subscriberService) {
        this.subscriberService = subscriberService;
    }

    @PostMapping("/subscribers")
    @ApiMessage("Create a subscriber")
    public ResponseEntity<Subscriber> create(@Valid @RequestBody Subscriber subscriber) throws IdInvalidException {
        boolean isExist = this.subscriberService.isExistsByEmail(subscriber.getEmail());
        if (isExist) {
            throw new IdInvalidException("Email " + subscriber.getEmail() + " already exists");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(this.subscriberService.create(subscriber));
    }

    @PutMapping("/subscribers")
    @ApiMessage("Update a subscriber")
    public ResponseEntity<Subscriber> update(@RequestBody Subscriber subscriber) throws IdInvalidException {
        Subscriber subDB = this.subscriberService.findById(subscriber.getId());
        if (subDB == null) {
            throw new IdInvalidException("Subscriber with id " + subscriber.getId() + " not found");
        }
        return ResponseEntity.ok(this.subscriberService.update(subDB, subscriber));
    }

    @PostMapping("/subscribers/skills")
    @ApiMessage("Get subscribers by skills")
    public ResponseEntity<Subscriber> getSubscribeBySkill() throws IdInvalidException {
        String email = SecurityUtil.getCurrentUserLogin().isPresent() == true
                ? SecurityUtil.getCurrentUserLogin().get()
                : "";
        return ResponseEntity.ok().body(this.subscriberService.findByEmail(email));
    }

}
