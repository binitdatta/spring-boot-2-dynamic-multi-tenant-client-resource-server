//package com.manh.publisher;
//
//import com.manh.dto.UserActivityHistoryDTO;
//import com.manh.util.RandomString;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
//import org.springframework.stereotype.Component;
//
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.time.LocalDateTime;
//import java.util.Enumeration;
//import java.util.List;
//import java.util.Map;
//import java.util.Random;
//
//@Component
//public class RabbitMQPublisher {
//
//    Logger logger = LoggerFactory.getLogger("RabbitMQPublisher");
//
//    @Value("${rabbitmq.login-history.request.exchange.name}")
//    private String loginHistoryResponseExchange;
//
//    @Value("${rabbitmq.login-history.request.routing.json.key}")
//    private String loginHistoryResponseRoutingJsonKey;
//
//    @Autowired
//    private RabbitTemplate rabbitTemplate;
//
////    public RabbitMQPublisher(RabbitTemplate rabbitTemplate) {
////        this.rabbitTemplate = rabbitTemplate;
////    }
//
//
//    public RabbitTemplate getRabbitTemplate() {
//        return rabbitTemplate;
//    }
//
//    public void setRabbitTemplate(RabbitTemplate rabbitTemplate) {
//        this.rabbitTemplate = rabbitTemplate;
//    }
//
//    Random random = new Random();
//
//    // @Autowired
//    RandomString randomString = new RandomString();
//
//    public void publishLoginHistory(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    Authentication authentication) {
//
//        if (authentication != null) {
//
//            Enumeration<String> headers = request.getHeaderNames();
//
//            while (headers.hasMoreElements()){
//                logger.info("Header : " + headers.nextElement());
//            }
//            /*
//            Header : host
//                       : Header : connection
//                        : Header : sec-ch-ua
//                        : Header : sec-ch-ua-mobile
//                        : Header : sec-ch-ua-platform
//                        : Header : upgrade-insecure-requests
//                        : Header : user-agent
//                        : Header : accept
//                        : Header : sec-fetch-site
//                        : Header : sec-fetch-mode
//                        : Header : sec-fetch-user
//                        : Header : sec-fetch-dest
//                        : Header : referer
//                        : Header : accept-encoding
//                        : Header : accept-language
//                        : Header : cookie
//
//             */
//            long startTime = System.currentTimeMillis();
//            UserActivityHistoryDTO userActivityHistoryDTO = new UserActivityHistoryDTO();
//
//            String businessUnit = "";
//            String organizationId = "";
//            String locationId = "";
//            String storeId = "";
//            String tenantId = "";
//
//            logger.info(" authentication.getName() : " + authentication.getName());
//            DefaultOidcUser userDetails = (DefaultOidcUser) authentication.getPrincipal();
//            logger.info("User has authorities: " + userDetails.getAuthorities());
//
//            Map<String, Object> claims = userDetails.getClaims();
//            logger.info("Claims: ");
//            for (Map.Entry<String, Object> entry : claims.entrySet()) {
//                logger.info(entry.getKey() + ":" + entry.getValue());
//                if (entry.getKey().equalsIgnoreCase("business_unit")){
//                    businessUnit = entry.getValue().toString();
//                }else if (entry.getKey().equalsIgnoreCase("organization_id")){
//                    organizationId = entry.getValue().toString();
//                    logger.info("Organization ID = " + organizationId);
//                } else if (entry.getKey().equalsIgnoreCase("location_id")){
//                    locationId = entry.getValue().toString();
//                }
//                else if (entry.getKey().equalsIgnoreCase("store_id")){
//                    storeId = entry.getValue().toString();
//                }
//                else if (entry.getKey().equalsIgnoreCase("tenant_id")){
//                    tenantId = entry.getValue().toString();
//                }
//            }
//
//            userActivityHistoryDTO.setMessageId(randomString.nextString());
//            userActivityHistoryDTO.setLoginMode("Native_DB");
//            userActivityHistoryDTO.setBusinessUnit(businessUnit);
//            userActivityHistoryDTO.setLocationId(locationId);
//            userActivityHistoryDTO.setStoreId(storeId);
//            userActivityHistoryDTO.setTenantId(tenantId);
//            userActivityHistoryDTO.setOrganizationId(organizationId);
//            userActivityHistoryDTO.setEventTimestamp(LocalDateTime.now());
//            userActivityHistoryDTO.setMessageId(randomString.nextString());
//            userActivityHistoryDTO.setHost(request.getRemoteHost());
//            userActivityHistoryDTO.setFirstName(userDetails.getGivenName());
//            userActivityHistoryDTO.setLastName(userDetails.getFamilyName());
//            userActivityHistoryDTO.setUserName(userDetails.getPreferredUsername());
//            userActivityHistoryDTO.setUserType("Native_DB");
//            userActivityHistoryDTO.setStartingTime(LocalDateTime.now());
//            userActivityHistoryDTO.setHttpRequestMethod(request.getMethod());
//            userActivityHistoryDTO.setHttpScheme(request.getScheme());
//            if (response != null) {
//                userActivityHistoryDTO.setHttpStatusCode(Integer.toString(response.getStatus()));
//            }
//            userActivityHistoryDTO.setLoginStatus("Successful");
//            userActivityHistoryDTO.setMethodPath(request.getRequestURI());
//            userActivityHistoryDTO.setRemoteAddress(request.getRemoteAddr());
//            userActivityHistoryDTO.setUseragent(request.getHeader("user-agent"));
//
//            rabbitTemplate.convertAndSend(loginHistoryResponseExchange, loginHistoryResponseRoutingJsonKey, userActivityHistoryDTO);
//
//        }
//    }
//
//    public void publishLoginHistory(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    Authentication authentication, boolean isLogout) {
//
//        if (authentication != null) {
//
//            Enumeration<String> headers = request.getHeaderNames();
//
//            while (headers.hasMoreElements()){
//                logger.info("Header : " + headers.nextElement());
//            }
//            /*
//            Header : host
//                       : Header : connection
//                        : Header : sec-ch-ua
//                        : Header : sec-ch-ua-mobile
//                        : Header : sec-ch-ua-platform
//                        : Header : upgrade-insecure-requests
//                        : Header : user-agent
//                        : Header : accept
//                        : Header : sec-fetch-site
//                        : Header : sec-fetch-mode
//                        : Header : sec-fetch-user
//                        : Header : sec-fetch-dest
//                        : Header : referer
//                        : Header : accept-encoding
//                        : Header : accept-language
//                        : Header : cookie
//
//             */
//            long startTime = System.currentTimeMillis();
//            UserActivityHistoryDTO userActivityHistoryDTO = new UserActivityHistoryDTO();
//
//            String businessUnit = "";
//            String organizationId = "";
//            String locationId = "";
//            String storeId = "";
//            String tenantId = "";
//
//            logger.info(" authentication.getName() : " + authentication.getName());
//            DefaultOidcUser userDetails = (DefaultOidcUser) authentication.getPrincipal();
//            logger.info("User has authorities: " + userDetails.getAuthorities());
//
//            Map<String, Object> claims = userDetails.getClaims();
//            logger.info("Claims: ");
//            for (Map.Entry<String, Object> entry : claims.entrySet()) {
//                logger.info(entry.getKey() + ":" + entry.getValue());
//                if (entry.getKey().equalsIgnoreCase("business_unit")){
//                    businessUnit = entry.getValue().toString();
//                }else if (entry.getKey().equalsIgnoreCase("organization_id")){
//                    organizationId = entry.getValue().toString();
//                    logger.info("Organization ID = " + organizationId);
//                } else if (entry.getKey().equalsIgnoreCase("location_id")){
//                    locationId = entry.getValue().toString();
//                }
//                else if (entry.getKey().equalsIgnoreCase("store_id")){
//                    storeId = entry.getValue().toString();
//                }
//                else if (entry.getKey().equalsIgnoreCase("tenant_id")){
//                    tenantId = entry.getValue().toString();
//                }
//            }
//
//            userActivityHistoryDTO.setMessageId(randomString.nextString());
//            userActivityHistoryDTO.setLoginMode("Native_DB");
//            userActivityHistoryDTO.setBusinessUnit(businessUnit);
//            userActivityHistoryDTO.setLocationId(locationId);
//            userActivityHistoryDTO.setStoreId(storeId);
//            userActivityHistoryDTO.setTenantId(tenantId);
//            userActivityHistoryDTO.setOrganizationId(organizationId);
//            userActivityHistoryDTO.setEventTimestamp(LocalDateTime.now());
//            userActivityHistoryDTO.setMessageId(randomString.nextString());
//            userActivityHistoryDTO.setHost(request.getRemoteHost());
//            userActivityHistoryDTO.setFirstName(userDetails.getGivenName());
//            userActivityHistoryDTO.setLastName(userDetails.getFamilyName());
//            userActivityHistoryDTO.setUserName(userDetails.getPreferredUsername());
//            userActivityHistoryDTO.setUserType("Native_DB");
//            userActivityHistoryDTO.setStartingTime(LocalDateTime.now());
//            userActivityHistoryDTO.setHttpRequestMethod(request.getMethod());
//            userActivityHistoryDTO.setHttpScheme(request.getScheme());
//            if (response != null) {
//                userActivityHistoryDTO.setHttpStatusCode(Integer.toString(response.getStatus()));
//            }
//            if (isLogout) {
//                userActivityHistoryDTO.setLogoutStatus("Successful");
//                userActivityHistoryDTO.setLoginStatus("NA");
//            }
//            userActivityHistoryDTO.setMethodPath(request.getRequestURI());
//            userActivityHistoryDTO.setRemoteAddress(request.getRemoteAddr());
//            userActivityHistoryDTO.setUseragent(request.getHeader("user-agent"));
//
//            rabbitTemplate.convertAndSend(loginHistoryResponseExchange, loginHistoryResponseRoutingJsonKey, userActivityHistoryDTO);
//
//        }
//    }
//
//    public void publishErrorHistory(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    Authentication authentication, String statusCode) {
//
//        if (authentication != null) {
//
//            Enumeration<String> headers = request.getHeaderNames();
//
//            while (headers.hasMoreElements()){
//                logger.info("Header : " + headers.nextElement());
//            }
//            /*
//            Header : host
//                       : Header : connection
//                        : Header : sec-ch-ua
//                        : Header : sec-ch-ua-mobile
//                        : Header : sec-ch-ua-platform
//                        : Header : upgrade-insecure-requests
//                        : Header : user-agent
//                        : Header : accept
//                        : Header : sec-fetch-site
//                        : Header : sec-fetch-mode
//                        : Header : sec-fetch-user
//                        : Header : sec-fetch-dest
//                        : Header : referer
//                        : Header : accept-encoding
//                        : Header : accept-language
//                        : Header : cookie
//
//             */
//            long startTime = System.currentTimeMillis();
//            UserActivityHistoryDTO userActivityHistoryDTO = new UserActivityHistoryDTO();
//
//            String businessUnit = "";
//            String organizationId = "";
//            String locationId = "";
//            String storeId = "";
//            String tenantId = "";
//
//            logger.info(" authentication.getName() : " + authentication.getName());
//            DefaultOidcUser userDetails = (DefaultOidcUser) authentication.getPrincipal();
//            logger.info("User has authorities: " + userDetails.getAuthorities());
//
//            Map<String, Object> claims = userDetails.getClaims();
//            logger.info("Claims: ");
//            for (Map.Entry<String, Object> entry : claims.entrySet()) {
//                logger.info(entry.getKey() + ":" + entry.getValue());
//                if (entry.getKey().equalsIgnoreCase("business_unit")){
//                    businessUnit = entry.getValue().toString();
//                }else if (entry.getKey().equalsIgnoreCase("organization_id")){
//                    organizationId = entry.getValue().toString();
//                    logger.info("Organization ID = " + organizationId);
//                } else if (entry.getKey().equalsIgnoreCase("location_id")){
//                    locationId = entry.getValue().toString();
//                }
//                else if (entry.getKey().equalsIgnoreCase("store_id")){
//                    storeId = entry.getValue().toString();
//                }
//                else if (entry.getKey().equalsIgnoreCase("tenant_id")){
//                    tenantId = entry.getValue().toString();
//                }
//            }
//
//            userActivityHistoryDTO.setMessageId(randomString.nextString());
//            userActivityHistoryDTO.setLoginMode("Native_DB");
//            userActivityHistoryDTO.setBusinessUnit(businessUnit);
//            userActivityHistoryDTO.setLocationId(locationId);
//            userActivityHistoryDTO.setStoreId(storeId);
//            userActivityHistoryDTO.setTenantId(tenantId);
//            userActivityHistoryDTO.setOrganizationId(organizationId);
//            userActivityHistoryDTO.setEventTimestamp(LocalDateTime.now());
//            userActivityHistoryDTO.setMessageId(randomString.nextString());
//            userActivityHistoryDTO.setHost(request.getRemoteHost());
//            userActivityHistoryDTO.setFirstName(userDetails.getGivenName());
//            userActivityHistoryDTO.setLastName(userDetails.getFamilyName());
//            userActivityHistoryDTO.setUserName(userDetails.getPreferredUsername());
//            userActivityHistoryDTO.setUserType("Native_DB");
//            userActivityHistoryDTO.setStartingTime(LocalDateTime.now());
//            userActivityHistoryDTO.setHttpRequestMethod(request.getMethod());
//            userActivityHistoryDTO.setHttpScheme(request.getScheme());
//            userActivityHistoryDTO.setHttpStatusCode(statusCode);
//
//            userActivityHistoryDTO.setMethodPath(request.getRequestURI());
//            userActivityHistoryDTO.setRemoteAddress(request.getRemoteAddr());
//            userActivityHistoryDTO.setUseragent(request.getHeader("user-agent"));
//
//            rabbitTemplate.convertAndSend(loginHistoryResponseExchange, loginHistoryResponseRoutingJsonKey, userActivityHistoryDTO);
//
//        }
//    }
//}
