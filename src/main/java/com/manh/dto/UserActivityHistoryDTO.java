package com.manh.dto;


import java.time.LocalDateTime;
import java.util.Objects;


public class UserActivityHistoryDTO {


    private Long id;


    private String messageId;


    private String loginMode;


    private String loginStatus;


    private String logoutStatus;


    private String userType;

    private LocalDateTime eventTimestamp;


    private String host;


    private String methodPath;

    private String userName;

    private String firstName;

    private String lastName;

    private String useragent;

    private String elapsedTime;

    private String organizationId;

    private String businessUnit;

    private String locationId;

    private String storeId;

    private String tenantId;

    private String remoteAddress;

    private String httpRequestMethod;

    private LocalDateTime responseTimestamp;

    private String httpStatusCode;

    private String httpScheme;

    private LocalDateTime startingTime;

    public UserActivityHistoryDTO(Long id, String messageId, String loginMode, String loginStatus,
                                  String logoutStatus, String userType,
                                  LocalDateTime eventTimestamp, String host, String methodPath,
                                  String userName, String firstName, String lastName,
                                  String useragent, String elapsedTime, String organizationId,
                                  String businessUnit, String locationId, String storeId,
                                  String tenantId, String remoteAddress, String httpRequestMethod,
                                  LocalDateTime responseTimestamp, String httpStatusCode,
                                  String httpScheme, LocalDateTime startTime) {
        this.id = id;
        this.messageId = messageId;
        this.loginMode = loginMode;
        this.loginStatus = loginStatus;
        this.logoutStatus = logoutStatus;
        this.userType = userType;
        this.eventTimestamp = eventTimestamp;
        this.host = host;
        this.methodPath = methodPath;
        this.userName = userName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.useragent = useragent;
        this.elapsedTime = elapsedTime;
        this.organizationId = organizationId;
        this.businessUnit = businessUnit;
        this.locationId = locationId;
        this.tenantId = tenantId;
        this.storeId = storeId;
        this.remoteAddress = remoteAddress;
        this.httpRequestMethod = httpRequestMethod;
        this.responseTimestamp = responseTimestamp;
        this.httpStatusCode = httpStatusCode;
        this.httpScheme = httpScheme;
        this.startingTime = startTime;
    }

    public UserActivityHistoryDTO() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserActivityHistoryDTO that = (UserActivityHistoryDTO) o;
        return Objects.equals(id, that.id) && Objects.equals(messageId, that.messageId) && Objects.equals(loginMode, that.loginMode) && Objects.equals(loginStatus, that.loginStatus) && Objects.equals(logoutStatus, that.logoutStatus) && Objects.equals(userType, that.userType) && Objects.equals(eventTimestamp, that.eventTimestamp) && Objects.equals(host, that.host) && Objects.equals(methodPath, that.methodPath) && Objects.equals(userName, that.userName) && Objects.equals(firstName, that.firstName) && Objects.equals(lastName, that.lastName) && Objects.equals(useragent, that.useragent) && Objects.equals(elapsedTime, that.elapsedTime) && Objects.equals(organizationId, that.organizationId) && Objects.equals(businessUnit, that.businessUnit) && Objects.equals(locationId, that.locationId) && Objects.equals(storeId, that.storeId) && Objects.equals(remoteAddress, that.remoteAddress) && Objects.equals(httpRequestMethod, that.httpRequestMethod) && Objects.equals(responseTimestamp, that.responseTimestamp) && Objects.equals(httpStatusCode, that.httpStatusCode) && Objects.equals(httpScheme, that.httpScheme);
    }

    @Override
    public String toString() {
        return "UserActivityHistory{" +
                "id=" + id +
                ", messageId='" + messageId + '\'' +
                ", loginMode='" + loginMode + '\'' +
                ", loginStatus='" + loginStatus + '\'' +
                ", logoutStatus='" + logoutStatus + '\'' +
                ", userType='" + userType + '\'' +
                ", eventTimestamp='" + eventTimestamp + '\'' +
                ", host='" + host + '\'' +
                ", methodPath='" + methodPath + '\'' +
                ", userName='" + userName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", useragent='" + useragent + '\'' +
                ", elapsedTime='" + elapsedTime + '\'' +
                ", organizationId='" + organizationId + '\'' +
                ", businessUnit='" + businessUnit + '\'' +
                ", locationId='" + locationId + '\'' +
                ", storeId='" + storeId + '\'' +
                ", remoteAddress='" + remoteAddress + '\'' +
                ", httpRequestMethod='" + httpRequestMethod + '\'' +
                ", responseTimestamp='" + responseTimestamp + '\'' +
                ", httpStatusCode='" + httpStatusCode + '\'' +
                ", httpScheme='" + httpScheme + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, messageId, loginMode, loginStatus, logoutStatus, userType, eventTimestamp, host, methodPath, userName, firstName, lastName, useragent, elapsedTime, organizationId, businessUnit, locationId, storeId, remoteAddress, httpRequestMethod, responseTimestamp, httpStatusCode, httpScheme);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getLoginMode() {
        return loginMode;
    }

    public void setLoginMode(String loginMode) {
        this.loginMode = loginMode;
    }

    public String getLoginStatus() {
        return loginStatus;
    }

    public void setLoginStatus(String loginStatus) {
        this.loginStatus = loginStatus;
    }

    public String getLogoutStatus() {
        return logoutStatus;
    }

    public void setLogoutStatus(String logoutStatus) {
        this.logoutStatus = logoutStatus;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public LocalDateTime getEventTimestamp() {
        return eventTimestamp;
    }

    public void setEventTimestamp(LocalDateTime eventTimestamp) {
        this.eventTimestamp = eventTimestamp;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getMethodPath() {
        return methodPath;
    }

    public void setMethodPath(String methodPath) {
        this.methodPath = methodPath;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUseragent() {
        return useragent;
    }

    public void setUseragent(String useragent) {
        this.useragent = useragent;
    }

    public String getElapsedTime() {
        return elapsedTime;
    }

    public void setElapsedTime(String elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    public String getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(String organizationId) {
        this.organizationId = organizationId;
    }

    public String getBusinessUnit() {
        return businessUnit;
    }

    public void setBusinessUnit(String businessUnit) {
        this.businessUnit = businessUnit;
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

    public String getRemoteAddress() {
        return remoteAddress;
    }

    public void setRemoteAddress(String remoteAddress) {
        this.remoteAddress = remoteAddress;
    }

    public String getHttpRequestMethod() {
        return httpRequestMethod;
    }

    public void setHttpRequestMethod(String httpRequestMethod) {
        this.httpRequestMethod = httpRequestMethod;
    }

    public LocalDateTime getResponseTimestamp() {
        return responseTimestamp;
    }

    public void setResponseTimestamp(LocalDateTime responseTimestamp) {
        this.responseTimestamp = responseTimestamp;
    }

    public String getHttpStatusCode() {
        return httpStatusCode;
    }

    public void setHttpStatusCode(String httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
    }

    public String getHttpScheme() {
        return httpScheme;
    }

    public void setHttpScheme(String httpScheme) {
        this.httpScheme = httpScheme;
    }

    public LocalDateTime getStartingTime() {
        return startingTime;
    }

    public void setStartingTime(LocalDateTime startingTime) {
        this.startingTime = startingTime;
    }
}


