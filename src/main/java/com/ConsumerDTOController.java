package com;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/consumer")
public class ConsumerDTOController {

	private final ConsumerService consumerService;

    public ConsumerDTOController(ConsumerService consumerService) {
        this.consumerService = consumerService;
    }

    // Get all consumed messages
    @GetMapping("/messages")
    public List<ProducerDTO> getConsumedMessages() {
        return consumerService.getMessages();
    }
}
