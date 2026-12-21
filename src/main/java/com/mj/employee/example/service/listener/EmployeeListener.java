package com.mj.employee.example.service.listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.Duration;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
public class EmployeeListener {

    private Logger log = LoggerFactory.getLogger(getClass());

    @Bean
    public Consumer<Message<Object>> topicNameEvent(ObjectMapper mapper) {
        return message -> {
            // manual ack when ack-mode: manual_immediate
            var ack = message.getHeaders().get(KafkaHeaders.ACKNOWLEDGMENT, Acknowledgment.class);

            var object = message.getPayload();
            try {
                log.info("Receive new event: {}", mapper.writeValueAsString(object));
                ack.acknowledge();
            } catch (Exception e) {
                log.error("Encountered error: {}", e);
                ack.nack(Duration.ofSeconds(5).toMillis());
            }
        };
    }
}
