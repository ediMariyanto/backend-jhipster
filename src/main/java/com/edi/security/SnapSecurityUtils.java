package com.edi.security;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class SnapSecurityUtils {

    private static final Set<String> USED_NONCES = ConcurrentHashMap.newKeySet();

    private SnapSecurityUtils() {}

    public static boolean validateNonce(String nonce) {
        if (nonce == null || nonce.isBlank()) {
            return false;
        }
        return USED_NONCES.add(nonce);
    }
}
