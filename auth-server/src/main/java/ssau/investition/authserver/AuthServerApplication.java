package ssau.investition.authserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ssau.investition.authserver.messaging.RabbitProducer;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

@SpringBootApplication
public class AuthServerApplication {

    public static void main(String[] args) throws IOException, TimeoutException {
        SpringApplication.run(AuthServerApplication.class, args);
    }

}
