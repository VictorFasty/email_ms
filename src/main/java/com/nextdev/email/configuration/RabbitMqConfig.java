package com.nextdev.email.configuration;

import org.springframework.amqp.core.Queue; // ⬅️ CORREÇÃO: Importe a classe Queue correta (do core)
import org.springframework.context.annotation.Bean; // ⬅️ NOVO: Importe a anotação @Bean
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    // nome da fila
    private final String queueName = "email-queue";

    @Bean //Diz ao Spring para registrar este objeto como uma fila no RabbitMQ
    public Queue queue() {
        // O segundo parâmetro 'true' significa que a fila é durável (sobrevive ao restart do broker)
        return new Queue(queueName, true);
    }


}