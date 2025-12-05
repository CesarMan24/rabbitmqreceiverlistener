package com.cetys.rabbit.testrabbit;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;
import com.rabbitmq.client.Delivery;

public class Receiver {
    String QUEUE_NAME;
    ConnectionFactory connectionFactory;
    public Receiver(String queue){
        QUEUE_NAME=queue;
        connectionFactory=new ConnectionFactory();
        connectionFactory.setHost("localhost");
        connectionFactory.setPort(5671);

    }
    public void receiveMessage() throws Exception {
        Connection connection = connectionFactory.newConnection();
        Channel channel = connection.createChannel();
//        String queueName = channel.
        channel.queueDeclare(QUEUE_NAME, false, false, false, null);

        DeliverCallback deliverCallback = ( consumerTag,  delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            System.out.println(" [x] Listened '" + message + "'");
        };
        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {
        });
    }
    public void subscribeMessage() throws Exception{
        Connection connection = connectionFactory.newConnection();
        Channel channel = connection.createChannel();

    channel.exchangeDeclare(QUEUE_NAME, "fanout");
    String queueName = channel.queueDeclare().getQueue();
    channel.queueBind(queueName, QUEUE_NAME, "");

    DeliverCallback deliveryCallback = (consumerTag,  delivery) -> {
        String message = new String(delivery.getBody(), "UTF-8");
        System.out.println(" [x] Received '" + message + "'");
    };
    channel.basicConsume(queueName, true, deliveryCallback, consumerTag -> {});
//    connectionFactory = new  ConnectionFactory();
//    factory.setHost("localhost")
//    connectionFactory.setPort(5672);

    }
}
