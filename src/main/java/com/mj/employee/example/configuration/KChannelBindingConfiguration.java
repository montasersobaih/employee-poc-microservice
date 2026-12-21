package com.mj.employee.example.configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.TopicBuilder;


//@Configuration
// This code is used only when
public class KChannelBindingConfiguration {

    @Bean
    public NewTopic ordersTopic() {
        return TopicBuilder.name("orders")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic invoicesTopic() {
        return TopicBuilder.name("invoices")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
