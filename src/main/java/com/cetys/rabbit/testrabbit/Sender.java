package com.cetys.rabbit.testrabbit;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
public class Sender {
    String QUEUE_NAME;
    ConnectionFactory connectionFactory;
    public Sender (String queue){
        QUEUE_NAME = queue;
        connectionFactory = new ConnectionFactory();
        connectionFactory.setHost("localhost");
        //optional in case we have a custom port
        connectionFactory.setPort(5671); //5672 //8080
    }

    public void sendMessage(String message) throws Exception{
        Connection connection = connectionFactory.newConnection();
        Channel channel = connection.createChannel();
        channel.queueDeclare(QUEUE_NAME,false,false,false,null);
        channel.basicPublish("",QUEUE_NAME,null,message.getBytes());
        System.out.println(" [x] Sent '" + message + "'");
    }
    public void publishMessage(String message) throws Exception{
        Connection connection = connectionFactory.newConnection();
        Channel channel = connection.createChannel();
        channel.exchangeDeclare(QUEUE_NAME,"fanout");
        channel.basicPublish("",QUEUE_NAME,null,message.getBytes());
        System.out.println(" [x] PUBLISH '" + message + "'");
    }
}
