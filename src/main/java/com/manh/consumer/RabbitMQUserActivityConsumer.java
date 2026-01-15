//package com.manh.consumer;
//
//import com.manh.dto.UserActivityHistoryDTO;
//import com.manh.model.UserActivityHistory;
//import com.manh.service.UserActivityHistoryService;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.time.temporal.ChronoUnit;
//
//@Service
//public class RabbitMQUserActivityConsumer {
//
//    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQUserActivityConsumer.class);
//
//    @Value("${rabbitmq.login-history.request.exchange.name}")
//    private String loginHistoryResponseExchange;
//
//    @Value("${rabbitmq.login-history.request.routing.json.key}")
//    private String loginHistoryResponseRoutingJsonKey;
//
//
//    @Autowired
//    private RabbitTemplate rabbitTemplate;
//
//    @Autowired
//    private UserActivityHistoryService userActivityHistoryService;
//
//    String strDatewithTime = "2024-01-01T10:15:30";
//    LocalDateTime seedDate = LocalDateTime.parse(strDatewithTime);
//
//    @RabbitListener(queues = {"${rabbitmq.login-history.request.queue.json.name}"})
//    public void consumeJsonMessage(UserActivityHistoryDTO userActivityHistoryDto) throws InterruptedException {
//        LOGGER.info(String.format("Received JSON message -> %s", userActivityHistoryDto.toString()));
//
//        UserActivityHistory userActivityHistory = new UserActivityHistory();
//
//        userActivityHistory.setBusinessUnit(userActivityHistoryDto.getBusinessUnit());
//        userActivityHistory.setMessageId(userActivityHistoryDto.getMessageId());
//        userActivityHistory.setLocationId(userActivityHistoryDto.getLocationId());
//        userActivityHistory.setStoreId(userActivityHistoryDto.getStoreId());
//        userActivityHistory.setOrganizationId(userActivityHistoryDto.getOrganizationId());
//        userActivityHistory.setTenantId(userActivityHistoryDto.getTenantId());
//        userActivityHistory.setEventTimestamp(userActivityHistoryDto.getEventTimestamp());
//        userActivityHistory.setHost(userActivityHistoryDto.getHost());
//        userActivityHistory.setFirstName(userActivityHistoryDto.getFirstName());
//        userActivityHistory.setLastName(userActivityHistoryDto.getLastName());
//        userActivityHistory.setUserName(userActivityHistoryDto.getUserName());
//        userActivityHistory.setUserType(userActivityHistoryDto.getUserType());
//        userActivityHistory.setUseragent(userActivityHistoryDto.getUseragent());
//        if (userActivityHistoryDto.getLogoutStatus() != null){
//            userActivityHistory.setLogoutStatus(userActivityHistoryDto.getLogoutStatus());
//        }
//
//        long seconds = ChronoUnit.SECONDS.between(LocalDateTime.now(), userActivityHistoryDto.getStartingTime());
//
//        userActivityHistory.setElapsedTime(seconds + "Ms.");
//        userActivityHistory.setHttpRequestMethod(userActivityHistoryDto.getHttpRequestMethod());
//        userActivityHistory.setHttpScheme(userActivityHistoryDto.getHttpScheme());
//        userActivityHistory.setHttpStatusCode(userActivityHistoryDto.getHttpStatusCode());
//        userActivityHistory.setLoginStatus(userActivityHistoryDto.getLoginStatus());
//        userActivityHistory.setLoginMode(userActivityHistoryDto.getLoginMode());
//        userActivityHistory.setMethodPath(userActivityHistoryDto.getMethodPath());
//        userActivityHistory.setRemoteAddress(userActivityHistoryDto.getRemoteAddress());
//
//        userActivityHistoryService.save(userActivityHistory);
//
//    }
//
//}
