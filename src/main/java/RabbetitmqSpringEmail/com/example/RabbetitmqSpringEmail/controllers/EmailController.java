package RabbetitmqSpringEmail.com.example.RabbetitmqSpringEmail.controllers;

import RabbetitmqSpringEmail.com.example.RabbetitmqSpringEmail.dtos.EmailDto;
import RabbetitmqSpringEmail.com.example.RabbetitmqSpringEmail.models.EmailModel;
import RabbetitmqSpringEmail.com.example.RabbetitmqSpringEmail.services.EmailService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
public class EmailController {

    @Autowired
    EmailService emailService;

    @PostMapping("/sending-email")
    public ResponseEntity<EmailModel> sendingEmail(@RequestBody @Valid EmailDto emailDto){
        EmailModel emailModel =  new EmailModel();
        BeanUtils.copyProperties(emailDto, emailModel);
        emailService.sendEmail(emailModel);
        return new ResponseEntity<>(emailModel, HttpStatus.CREATED);

    }

    @GetMapping("/emails")
    public ResponseEntity<Page<EmailModel>> getAllEmails(@PageableDefault(page = 0,
    size = 5, sort = "emailID", direction = Sort.Direction.DESC)Pageable pageable){
        return new ResponseEntity<>(emailService.findAll(pageable), HttpStatus.OK);
    }

    @GetMapping("/emails/{emailI}")
    public ResponseEntity<Object> getOneEmails(@PathVariable(value ="emailID") UUID emailID){
        Optional<EmailModel> emailModelOptional = emailService.findById(emailID);
        if(!emailModelOptional.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email Not found");
        } else {
            return ResponseEntity.status(HttpStatus.OK).body(emailModelOptional.get());
        }
    }
}
