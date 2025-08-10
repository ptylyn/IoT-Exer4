package baitap4;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;
import org.json.JSONObject;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

public class RabbitSubscribe  {

    private static final String QUEUE_NAME = "sensor_data_queue";

    public static void main(String[] args) throws IOException, TimeoutException {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost"); 

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(QUEUE_NAME, false, false, false, null);
        System.out.println(" [*] Waiting for messages. To exit press CTRL+C");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println(" 📩 Nhận dữ liệu '" + message + "'");
            JSONObject jsonObject = new JSONObject(message);
            int id = jsonObject.getInt("id");
            int packetNo = jsonObject.getInt("packet_no");
            double temperature = jsonObject.getDouble("temperature");
            double humidity = jsonObject.getDouble("humidity");
            int tds = jsonObject.getInt("tds");
            double pH = jsonObject.getDouble("pH");

            System.out.println("    ➡ ID:: " + id);
            System.out.println("    ➡ Gói: " + packetNo);
            System.out.println("    ➡ Nhiệt độ: " + temperature);
            System.out.println("    ➡ Độ ẩm: " + humidity);
            System.out.println("    TDS: " + tds);
            System.out.println("    pH: " + pH);
        };

        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> { });
    }
}