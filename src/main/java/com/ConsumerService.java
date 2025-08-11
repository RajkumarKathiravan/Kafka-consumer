package com;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class ConsumerService {
	
	private final List<ProducerDTO> list= new ArrayList<>();

	    @KafkaListener(topics = "student-list-topic", groupId = "products")
	    public void consume(List<ProducerDTO> message) throws IOException {
//	        
	    	list.addAll(message);
	    }

		public List<ProducerDTO> getMessages() {
			return list;
		}
		
	    

}
