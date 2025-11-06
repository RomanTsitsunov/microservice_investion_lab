package ssau.investition.authserver.messaging;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeoutException;

public class RabbitProducer {
    private static final ConnectionFactory factory;

    static {
        factory = new ConnectionFactory();
        factory.setHost("localhost");
    }

    public static void produce(String message) throws IOException, TimeoutException {
        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {
            channel.queueDeclare("log", false, false, false, null);
            channel.basicPublish("", "log", null, message.getBytes());
            System.out.println("auth-server Sent '" + message + "'");
        }
    }
}
