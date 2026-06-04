package dev.pham.security;

import org.apache.wss4j.common.ext.WSPasswordCallback;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import java.util.Map;

public class UsernameTokenPasswordCallback implements CallbackHandler {

    private final Map<String, String> users = Map.of(
            "tim", "secret",
            "cxf", "cxf"
    );

    @Override
    public void handle(Callback[] callbacks) {
        for (Callback callback : callbacks) {
            if (callback instanceof WSPasswordCallback passwordCallback) {
                String username = passwordCallback.getIdentifier();
                String expectedPassword = users.get(username);
                if (expectedPassword != null) {
                    passwordCallback.setPassword(expectedPassword);
                }
            }
        }
    }
}
