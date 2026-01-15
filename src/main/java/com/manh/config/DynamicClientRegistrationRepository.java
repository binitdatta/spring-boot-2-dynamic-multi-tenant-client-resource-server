package com.manh.config;


import org.springframework.security.oauth2.client.registration.*;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DynamicClientRegistrationRepository implements ClientRegistrationRepository, Iterable<ClientRegistration> {

    private final Map<String, ClientRegistration> registrations = new ConcurrentHashMap<>();

    public void addRegistration(ClientRegistration registration) {
        registrations.put(registration.getRegistrationId(), registration);
    }

    public void removeRegistration(String registrationId) {
        registrations.remove(registrationId);
    }

    @Override
    public ClientRegistration findByRegistrationId(String registrationId) {
        return registrations.get(registrationId);
    }

    @Override
    public java.util.Iterator<ClientRegistration> iterator() {
        return registrations.values().iterator();
    }

    public Map<String, ClientRegistration> getAll() {
        return registrations;
    }
}
