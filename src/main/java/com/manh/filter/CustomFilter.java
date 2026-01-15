package com.manh.filter;

//import com.manh.publisher.RabbitMQPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

// @Component
public class CustomFilter extends GenericFilterBean {

    Logger logger = LoggerFactory.getLogger("CustomFilter");



    @Autowired
    private ApplicationContext context;

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain) throws IOException, ServletException {
        logger.info("CustomFilter ");
       Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
       if (authentication == null){
           logger.info("Not Yet Authenticated ");
       }else {
           logger.info(" Authenticated ");
           try {
               DefaultOidcUser userDetails = (DefaultOidcUser) authentication.getPrincipal();
               String denyList = userDetails.getClaim("deny_list");
               logger.info("Request Path = "+ ((HttpServletRequest)request).getContextPath());
               logger.info("Deny List = "+ denyList);
           }catch(Exception e){
               logger.info("Move On!");
           }

       }
        chain.doFilter(request, response);
    }
}
