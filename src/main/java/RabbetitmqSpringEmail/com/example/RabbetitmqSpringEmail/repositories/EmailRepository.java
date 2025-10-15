package RabbetitmqSpringEmail.com.example.RabbetitmqSpringEmail.repositories;

import RabbetitmqSpringEmail.com.example.RabbetitmqSpringEmail.models.EmailModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmailRepository extends JpaRepository<EmailModel, UUID> {
}
