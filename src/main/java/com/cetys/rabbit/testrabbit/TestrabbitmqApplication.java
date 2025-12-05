package com.cetys.rabbit.testrabbit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//import javax.sound.midi.Receiver;

@SpringBootApplication
public class TestrabbitmqApplication {

	public static void main(String[] args) throws Exception {

        SpringApplication.run(TestrabbitmqApplication.class, args) ;
        System.out.println("Hola mundo");
        Sender sender = new Sender( "test_messages");
        sender.sendMessage("hellow world");
        sender.publishMessage("p");
        Receiver receiver = new Receiver("test_messages");
        receiver.receiveMessage();
        receiver.subscribeMessage();
	}

}
