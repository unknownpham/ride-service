package dev.pham.security;

import org.apache.wss4j.common.ext.WSPasswordCallback;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;

public class UsernameTokenPasswordCallback implements CallbackHandler {

    private final SoapUserService soapUserService;

    public UsernameTokenPasswordCallback(SoapUserService soapUserService) {
        this.soapUserService = soapUserService;
    }

    @Override
    public void handle(Callback[] callbacks) {
        for (Callback callback : callbacks) {
            if (callback instanceof WSPasswordCallback passwordCallback) {
                var username = passwordCallback.getIdentifier();
                var expectedPassword = soapUserService.findPasswordForUsername(username);
                expectedPassword.ifPresent(passwordCallback::setPassword);
            }
        }
    }
}
