package ssau.investition.logserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

@SpringBootApplication
public class LogserverApplication {

	public static void main(String[] args) throws IOException, TimeoutException {
		RabbitConsumer rabbitConsumer = new RabbitConsumer();
		rabbitConsumer.initConsumer();
		SpringApplication.run(LogserverApplication.class, args);
	}

}
