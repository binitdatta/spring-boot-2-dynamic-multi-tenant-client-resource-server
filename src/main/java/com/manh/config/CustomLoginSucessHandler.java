package com.manh.config;


//import com.manh.publisher.RabbitMQPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.WebAttributes;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class CustomLoginSucessHandler  implements AuthenticationSuccessHandler {

    protected Logger logger = LoggerFactory.getLogger(this.getClass());

    private RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();

//    @Autowired
//    RabbitMQPublisher rabbitMQPublisher;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response, Authentication authentication)
            throws IOException {

        try {
            handle(request, response, authentication);
            // clearAuthenticationAttributes(request);
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }

    protected void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication
    ) throws IOException {

       // String targetUrl = determineTargetUrl(authentication);
        logger.info(" SUCCESS :" );
        String targetUrl = request.getRequestURI();
        String authType = request.getAuthType();
        String queryString = request.getQueryString();
        String contextPath = request.getContextPath();
        String pathInfo = request.getPathInfo();
        String servetPath = request.getServletPath();

        logger.info(" targetUrl :" + targetUrl);
        logger.info(" authType :" + authType);
        logger.info(" queryString :" + queryString);
        logger.info(" contextPath :" + contextPath);
        logger.info(" pathInfo :" + pathInfo);
        logger.info(" servetPath :" + servetPath);


        if (response.isCommitted()) {
            logger.debug(
                    "Response has already been committed. Unable to redirect to "
                            + targetUrl);
            return;
        }
//        rabbitMQPublisher.publishLoginHistory(request, response, authentication);
        redirectStrategy.sendRedirect(request, response, "/");
    }

    protected String determineTargetUrl(final Authentication authentication) {

        Map<String, String> roleTargetUrlMap = new HashMap<>();
        roleTargetUrlMap.put("ROLE_USER", "/homepage.html");
        roleTargetUrlMap.put("ROLE_ADMIN", "/console.html");

        final Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        for (final GrantedAuthority grantedAuthority : authorities) {
            String authorityName = grantedAuthority.getAuthority();
            if (roleTargetUrlMap.containsKey(authorityName)) {
                return roleTargetUrlMap.get(authorityName);
            }
        }

        throw new IllegalStateException();
    }

    protected void clearAuthenticationAttributes(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return;
        }
        session.removeAttribute(WebAttributes.AUTHENTICATION_EXCEPTION);
    }

    // https://www.javadevjournal.com/spring/spring-security-success-handler/

    // https://www.marcobehler.com/guides/spring-security

    // https://www.toptal.com/spring/spring-security-tutorial

    // http://localhost:34040/google/gcs/keycloak/poc/gcs_jwt1

    // http://localhost:34040/google/gcs/keycloak/poc/gcs_jwt


}
