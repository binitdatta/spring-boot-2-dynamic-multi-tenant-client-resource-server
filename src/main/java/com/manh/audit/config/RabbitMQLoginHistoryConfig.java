//package com.manh.audit.config;
//
//
//import org.springframework.amqp.core.Binding;
//import org.springframework.amqp.core.BindingBuilder;
//import org.springframework.amqp.core.Queue;
//import org.springframework.amqp.core.TopicExchange;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//// @Configuration
//public class RabbitMQLoginHistoryConfig {
//
//    @Value("${rabbitmq.login-history.request.queue.json.name}")
//    private String loginHistoryRequestQueue;
//
//    @Value("${rabbitmq.login-history.request.exchange.name}")
//    private String loginHistoryRequestExchange;
//
//    @Value("${rabbitmq.login-history.request.routing.json.key}")
//    private String loginHistoryRequestJsonKey;
//
//    @Value("${rabbitmq.login-history.response.queue.json.name}")
//    private String loginHistoryResponseQueue;
//
//    @Value("${rabbitmq.login-history.response.exchange.name}")
//    private String loginHistoryResponseExchange;
//
//    @Value("${rabbitmq.login-history.response.routing.json.key}")
//    private String loginHistoryResponseJsonKey;
//
//    @Bean
//    public TopicExchange loginHistoryRequestExchange(){
//        return new TopicExchange(loginHistoryRequestExchange);
//    }
//
//    @Bean
//    public Binding loginHistoryRequestBinding(){
//        return BindingBuilder
//                .bind(loginHistoryRequestQueue())
//                .to(loginHistoryRequestExchange())
//                .with(loginHistoryRequestJsonKey);
//    }
//
//    @Bean
//    public Queue loginHistoryRequestQueue(){
//        return new Queue(loginHistoryRequestQueue);
//    }
//
//    @Bean
//    public Queue loginHistoryResponseQueue(){
//        return new Queue(loginHistoryResponseQueue);
//    }
//
//    @Bean
//    public TopicExchange loginHistoryResponseExchange(){
//        return new TopicExchange(loginHistoryResponseExchange);
//    }
//
//    @Bean
//    public Binding loginHistoryResponseBinding(){
//        return BindingBuilder
//                .bind(loginHistoryResponseQueue())
//                .to(loginHistoryResponseExchange())
//                .with(loginHistoryResponseJsonKey);
//    }
//}
//
//
