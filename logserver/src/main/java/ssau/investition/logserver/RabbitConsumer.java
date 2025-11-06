package ssau.investition.logserver;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeoutException;

public class RabbitConsumer {
    public void initConsumer() throws IOException, TimeoutException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
        SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm:ss");
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare("log", false, false, false, null);
        System.out.println(" logserver Waiting for messages. To exit press CTRL+C");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println(" logserver Received '" + message + "'");
            FileWriter fileWriter = new FileWriter("E:/Магистратура/3 Семестр/Разработка высоконагруженных приложений/Лабораторные/microservice-investition/logserver/src/main/resources/static/log " + dateFormat.format(new Date()),
                    true);
            fileWriter.write(timeFormat.format(new Date()) + ": " + message + "\n");
            fileWriter.close();
        };
        channel.basicConsume("log", true, deliverCallback, consumerTag -> { });
    }
}
