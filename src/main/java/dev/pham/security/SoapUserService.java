package dev.pham.security;

import java.util.Map;
import java.util.Optional;

public class SoapUserService {

    private final Map<String, String> users = Map.of(
            "tim", "secret",
            "cxf", "cxf"
    );

    public Optional<String> findPasswordForUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }
}
