package com.manh.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.stereotype.Component;

@Component
public class DynamicIssuerRegistrationService {

    @Autowired
    private DynamicClientRegistrationRepository dynamicClientRepo;

    public void registerNewRealm(String realmName, String realmBaseUrl, String clientId, String secret) {
        ClientRegistration registration = ClientRegistration.withRegistrationId(realmName)
                .clientId(clientId)
                .clientSecret(secret)
                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                .redirectUri("{baseUrl}/login/oauth2/code/" + realmName)
                .scope("openid", "profile")
                .authorizationUri(realmBaseUrl + "/protocol/openid-connect/auth")
                .tokenUri(realmBaseUrl + "/protocol/openid-connect/token")
                .jwkSetUri(realmBaseUrl + "/protocol/openid-connect/certs")
                .userInfoUri(realmBaseUrl + "/protocol/openid-connect/userinfo")
                .userNameAttributeName("preferred_username")
                .clientName("Dynamic " + realmName)
                .build();

        dynamicClientRepo.addRegistration(registration);
    }

}
