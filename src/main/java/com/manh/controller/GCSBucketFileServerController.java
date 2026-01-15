package com.manh.controller;


//import com.manh.publisher.RabbitMQPublisher;
import com.nimbusds.jose.shaded.json.JSONArray;
import com.nimbusds.jose.shaded.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.http.HttpHeaders;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.util.*;
import java.util.concurrent.Exchanger;

@Controller
@RequestMapping("/google/gcs/keycloak/poc")
public class GCSBucketFileServerController {

    Logger logger = LoggerFactory.getLogger("GCSBucketFileServerController");

    public static String GCS_STORAGE_BUCKET = "storage.googleapis.com/html_pages_lila";

    RestTemplate restTemplate = new RestTemplate();

    @Autowired
    private OAuth2AuthorizedClientService authorizedClientService;

//    @Autowired
//    RabbitMQPublisher rabbitMQPublisher;

    @GetMapping("/login")
    public String index(Model model){
        logger.info("Inside Login");
        return "login";
    }

    @GetMapping("/")
    public String logged_in(Authentication authentication, HttpServletRequest request,
                            HttpServletResponse response, Model model) {
        logger.info(" authentication.getName() : " + authentication.getName());
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        logger.info("User has authorities: " + userDetails.getAuthorities());
        Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();

        List<GrantedAuthority> listAuthorities = new ArrayList<GrantedAuthority>();
        listAuthorities.addAll(authorities);

        StringBuffer url = request.getRequestURL();
        String uri = request.getRequestURI();
        logger.info("Host uri: " + uri);
        logger.info("Host url: " + url);

        int idx = (((uri != null) && (uri.length() > 0)) ? url.indexOf(uri) : url.length());
        String host = url.substring(0, idx); //base url
        idx = host.indexOf("://");
        if(idx > 0) {
            host = host.substring(idx); //remove scheme if present
            logger.info("Host: " + host);
        }

        for (GrantedAuthority authrity : listAuthorities){
            logger.info("Authority: " + authrity.getAuthority());
        }
        model.addAttribute("username", authentication.getName());

//        rabbitMQPublisher.publishLoginHistory(request, response, authentication);

        return "logged_in";

        /*
        127.0.0.1 supplychain.developer.manh.com
        127.0.0.1 omni.developer.manh.com
        127.0.0.1 scale.developer.manh.com
        */
    }



    @GetMapping("/gcs_jwt1")
    public ModelAndView serveGCSBucketFil() {
        return new ModelAndView("redirect:" + "https://"+ GCS_STORAGE_BUCKET +"/gcs_jwt.html");
    }

//    @GetMapping("/orders")
//    public String fetchOrders(Authentication authentication,
//                              HttpServletRequest request,
//                              HttpServletResponse response,
//                              Model model) {
//
//        if (!(authentication instanceof OAuth2AuthenticationToken oauthToken)) {
//            throw new IllegalStateException("Unsupported authentication type: " + authentication.getClass());
//        }
//
//        String clientRegistrationId = oauthToken.getAuthorizedClientRegistrationId();
//        String principalName = oauthToken.getName();
//
//        OAuth2AuthorizedClient client =
//                authorizedClientService.loadAuthorizedClient(clientRegistrationId, principalName);
//
//
//        String token = ((OAuth2AuthenticationToken) authentication).
//
//        // ✅ Build request with Authorization header
//                HttpHeaders  headers = new HttpHeaders();
//        headers.setBearerAuth(token);
//        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
//
//        HttpEntity<Void> httpEntity = new HttpEntity<>(headers);
//
//        // ✅ Call external API
//        ResponseEntity<Object> result = restTemplate.exchange(
//                "http://localhost:9090/api/orders",
//                HttpMethod.GET,
//                httpEntity,
//                Object.class
//        );
//
//        // ✅ Add result to model (you can customize as needed)
//        model.addAttribute("orders", result.getBody());
//
//        return "orders"; // Name of your Thymeleaf view (orders.html)
//    }

    @GetMapping("/orders")
    public String fetchOrders(Model model,
                              Authentication authentication,
                              HttpServletRequest request) {

        if (!(authentication instanceof OAuth2AuthenticationToken oauthToken)) {
            throw new IllegalStateException("Unsupported authentication type");
        }

        String clientRegistrationId = oauthToken.getAuthorizedClientRegistrationId(); // dynamic!
        String principalName = oauthToken.getName();

        OAuth2AuthorizedClient authorizedClient =
                authorizedClientService.loadAuthorizedClient(clientRegistrationId, principalName);

        if (authorizedClient == null || authorizedClient.getAccessToken() == null) {
            throw new IllegalStateException("No authorized client or access token found");
        }

        String accessToken = authorizedClient.getAccessToken().getTokenValue();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        HttpEntity<Void> httpEntity = new HttpEntity<>(headers);

        ResponseEntity<Object> result = restTemplate.exchange(
                "http://localhost:9090/api/orders",
                HttpMethod.GET,
                httpEntity,
                Object.class
        );

        model.addAttribute("orders", result.getBody());
        return "orders";
    }

    public String serveGCSBucketFile(Authentication authentication, HttpServletRequest request,
                                     HttpServletResponse response, Model model) {
        logger.info("baseURL : " + "https://" + GCS_STORAGE_BUCKET + "/gcs_jwt.html");
        model.addAttribute("baseUrl","https://" + GCS_STORAGE_BUCKET + "/gcs_jwt.html");

        StringBuffer url = request.getRequestURL();
        String uri = request.getRequestURI();
        logger.info("Host uri: " + uri);
        logger.info("Host url: " + url);


        OAuth2AuthenticationToken oauth2Auth = (OAuth2AuthenticationToken) authentication;
        String idToken = ((DefaultOidcUser) oauth2Auth.getPrincipal()).getIdToken().getTokenValue();

        DefaultOidcUser userDetails = (DefaultOidcUser) authentication.getPrincipal();

        Collection<GrantedAuthority> authorities = (Collection<GrantedAuthority>) authentication.getAuthorities();
        List<GrantedAuthority> listAuthorities = new ArrayList<GrantedAuthority>();
        listAuthorities.addAll(authorities);

        for (GrantedAuthority authority : listAuthorities ){
            if (authority.getAuthority().contains("deny")){
//                rabbitMQPublisher.publishErrorHistory(request, response, authentication, "403");
                return "403";
            }
        }
        // storage.googleapis.com,spring-security
        // deny_list

        JSONArray denyList = userDetails.getClaim("deny_list");

        if (denyList != null){
            logger.info("Request Path = "+ request.getContextPath());
            logger.info("Deny List = "+ denyList);
            for (int i=0; i < denyList.size(); i++){
                // JSONObject denyItem = (JSONObject) denyList.get(i);
                String denyItem = (String) denyList.get(i);
                logger.info("JsonObject :" + denyItem);
                List<String> items = Arrays.asList(denyItem.split("\\s*,\\s*"));
                for (String item : items){
                    if (GCS_STORAGE_BUCKET.contains(item)) {
//                        rabbitMQPublisher.publishErrorHistory(request, response, authentication, "403");
                        return "403";
                    }
                }

            }
        }

        logger.info("ID Token : " + idToken);
        int idx = (((uri != null) && (uri.length() > 0)) ? url.indexOf(uri) : url.length());
        String host = url.substring(0, idx); //base url
        idx = host.indexOf("://");
        if(idx > 0) {
            host = host.substring(idx+3); //remove scheme if present
            String onlyHost = host.substring(0, host.indexOf(":"));
            logger.info("Host : " + host);
            logger.info("Host : " + onlyHost);
        }

        logger.info(" authentication.getName() : " + authentication.getName());
        // DefaultOidcUser userDetails = (DefaultOidcUser) authentication.getPrincipal();
        logger.info("User has authorities: " + userDetails.getAuthorities());

        Map<String, Object> claims = userDetails.getClaims();
        logger.info("Claims: ");
        for (Map.Entry<String, Object> entry : claims.entrySet()) {
            logger.info(entry.getKey() + ":" + entry.getValue());
        }

//        AccessToken.Access access = accessToken.getRealmAccess();
//        Set<String> roles = access.getRoles();

        String roleList = userDetails.getAttribute("role_list");
        logger.info("roleList: " + roleList);
        // Collection<? extends GrantedAuthority> authorities = userDetails.getAuthorities();

//        List<GrantedAuthority> listAuthorities = new ArrayList<GrantedAuthority>();
//        listAuthorities.addAll(authorities);

        for (GrantedAuthority authority : listAuthorities){
            logger.info("Authority: " + authority.getAuthority());
        }
        model.addAttribute("username", authentication.getName());
//        rabbitMQPublisher.publishLoginHistory(request, response, authentication);
        //return new ModelAndView("redirect:" + "https://storage.googleapis.com/html_pages_lila/gcs_jwt.html");
        return "gcs_file";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) throws Exception {
        request.logout();
        return "redirect:/";
    }

    @GetMapping("/header")
    public String header() {
        return "header";
    }

    @GetMapping("/oauth2")
    public String OAuth2() {
        return "oauth2-intro";
    }

    @GetMapping("/spring-security")
    public String SpringSecurity() {
        return "spring-security";
    }

    @GetMapping("/jwt")
    public String jwt() {
        return "jwt";
    }

    @GetMapping("/keycloak")
    public String keycloak() {
        return "keycloak";
    }

    @GetMapping("/oidc")
    public String oidc() {
        return "oidc";
    }
    @GetMapping("/asymmetric-encryption")
    public String asymmetricEncryption() {
        return "asymmetric-encryption";
    }

    @GetMapping("/keycloak-multi-idp")
    public String keyCloakMultiIdP() {
        return "keycloak-multi-idp";
    }

    @GetMapping("/owasp-top-ten")
    public String owaspTopTen() {
        return "owasp-top-ten";
    }

    @GetMapping("/spring-boot")
    public String SpringBoot() {
        return "spring-boot";
    }

    @GetMapping("/spring-di")
    public String SpringBootDI() {
        return "spring-di";
    }

    @GetMapping("/aop")
    public String aop() {
        return "aop";
    }

    @GetMapping("/elastic")
    public String elastic() {
        return "elastic";
    }

    @GetMapping("/prometheus")
    public String prometheus() {
        return "prometheus";
    }

    @GetMapping("/403")
    public String permissionDenied() {
        return "403";
    }

    @GetMapping("/actuator-docs")
    public String actuator() {
        return "actuator-docs";
    }

    @GetMapping("/springsec-architecture")
    public String springSecurityArch() {
        return "springsec-architecture";
    }

    @GetMapping("/interface-driven-programming")
    public String interfaceDrivenProgramming() {
        return "interface-driven-programming";
    }

    @GetMapping("/spring-data-jpa")
    public String springDataJpa() {
        return "spring-data-jpa";
    }

    @GetMapping("/spring-event")
    public String springEvent() {
        return "spring-event";
    }
}
