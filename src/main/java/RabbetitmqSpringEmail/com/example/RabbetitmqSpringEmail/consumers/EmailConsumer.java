package RabbetitmqSpringEmail.com.example.RabbetitmqSpringEmail.consumers;

import RabbetitmqSpringEmail.com.example.RabbetitmqSpringEmail.dtos.EmailDto;
import RabbetitmqSpringEmail.com.example.RabbetitmqSpringEmail.models.EmailModel;
import RabbetitmqSpringEmail.com.example.RabbetitmqSpringEmail.services.EmailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {
    //Ponto de injeção
    @Autowired
    EmailService emailService;

    //Metodo que escuta a fila defininda ("${spring.rabbitmq.queue}")
    //Usando exhange default, pois não foi definido nehum aqui
    @RabbitListener(queues = "ms.email")
    public void listen(@Payload EmailDto emailDto) {
        EmailModel emailModel = new EmailModel();
        //Quando recebe o emai DTO é necessário converter o DTO para model
        // para montar a mensagem do email e também fazer a persistencia com a bd
        BeanUtils.copyProperties(emailDto, emailModel);

        //chama o metodo sendEmail criado, mo packege services
        emailService.sendEmail(emailModel);
        System.out.println("eMAIL sTATUS: " );
    }
}
