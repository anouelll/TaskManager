package ej.spring.rev.auth.service;

import ej.spring.rev.auth.model.PreAuthData;

public interface PreAuthService {

    String createPreAuth(Long customerId);
    PreAuthData getPreAuthData(String preAuthToken);
    void deletePreAuth(String preAuthToken);
    void incrementAttempts(String preAuthToken);
}
