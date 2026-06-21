package com.wabi.amazon.swing.auth;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class Jwt {
    private final String secret;

    public Jwt(String secret) {
        this.secret = secret;
    }

    public String sign(Map<String, Object> claims) {
        String header = base64Url(Json.encode(headerMap()).getBytes(StandardCharsets.UTF_8));
        String payload = base64Url(Json.encode(claims).getBytes(StandardCharsets.UTF_8));
        String signingInput = header + "." + payload;
        String signature = base64Url(hmac(signingInput));
        return signingInput + "." + signature;
    }

    public Map<String, String> verify(String token) {
        if (token == null) {
            throw new JwtException("missing token");
        }
        String[] parts = token.split("\\.");
        if (parts.length != 3) {
            throw new JwtException("malformed token");
        }
        String signingInput = parts[0] + "." + parts[1];
        String expected = base64Url(hmac(signingInput));
        if (!constantTimeEquals(expected, parts[2])) {
            throw new JwtException("invalid signature");
        }
        String decoded = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
        Map<String, String> claims = Json.decode(decoded);
        String exp = claims.get("exp");
        if (exp != null && !exp.isBlank() && Long.parseLong(exp) < epochSeconds()) {
            throw new JwtException("token expired");
        }
        return claims;
    }

    private Map<String, Object> headerMap() {
        Map<String, Object> header = new LinkedHashMap<>();
        header.put("alg", "HS256");
        header.put("typ", "JWT");
        return header;
    }

    private byte[] hmac(String input) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return mac.doFinal(input.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            throw new JwtException("unable to sign token");
        }
    }

    private static long epochSeconds() {
        return System.currentTimeMillis() / 1000L;
    }

    private static String base64Url(byte[] data) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(data);
    }

    private static boolean constantTimeEquals(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        int result = 0;
        for (int i = 0; i < a.length(); i++) {
            result |= a.charAt(i) ^ b.charAt(i);
        }
        return result == 0;
    }
}
