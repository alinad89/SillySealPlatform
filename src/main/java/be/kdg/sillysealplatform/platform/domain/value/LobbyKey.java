package be.kdg.sillysealplatform.platform.domain.value;

import java.security.SecureRandom;

public record LobbyKey(
        String value
) {
    private static final String CHARSET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    public static LobbyKey from(String value) {
        return new LobbyKey(value);
    }
    public static LobbyKey random6() {
        StringBuilder sb = new StringBuilder(6);
        for (int i = 0; i < 6; i++) {
            int index = RANDOM.nextInt(CHARSET.length());
            sb.append(CHARSET.charAt(index));
        }
        return LobbyKey.from(sb.toString());
    }
}
