package com.manh.controller;


import jakarta.validation.constraints.NotBlank;

public class IssuerRegistrationRequest {

    @NotBlank
    private String realmName;

    @NotBlank
    private String realmBaseUrl;

    @NotBlank
    private String clientId;

    @NotBlank
    private String clientSecret;

    public IssuerRegistrationRequest() {
    }

    public IssuerRegistrationRequest(String realmName, String realmBaseUrl, String clientId, String clientSecret) {
        this.realmName = realmName;
        this.realmBaseUrl = realmBaseUrl;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
    }

    public String getRealmName() {
        return realmName;
    }

    public void setRealmName(String realmName) {
        this.realmName = realmName;
    }

    public String getRealmBaseUrl() {
        return realmBaseUrl;
    }

    public void setRealmBaseUrl(String realmBaseUrl) {
        this.realmBaseUrl = realmBaseUrl;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }
}
