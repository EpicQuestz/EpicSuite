package com.epicquestz.epicsuite.resourcepack;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.HexFormat;

public final class PackValidator {

    private static final Duration TIMEOUT = Duration.ofSeconds(30);

    private PackValidator() {
    }

    /**
     * Downloads the pack at baseUrl/hash.zip and checks that its SHA-1 sum matches the given hash.
     */
    // ponytail: downloads on the calling thread; move off the main thread if packs grow big enough to stall the server.
    public static boolean isValid(final String baseUrl, final String hash) throws IOException, InterruptedException {
        final HttpRequest request = HttpRequest.newBuilder(URI.create(baseUrl + "/" + hash + ".zip")).timeout(TIMEOUT).build();
        try (HttpClient client = HttpClient.newBuilder().connectTimeout(TIMEOUT).build()) {
            final HttpResponse<InputStream> response = client.send(request, HttpResponse.BodyHandlers.ofInputStream());
            try (DigestInputStream stream = new DigestInputStream(response.body(), sha1())) {
                stream.transferTo(OutputStream.nullOutputStream());
                return response.statusCode() == 200
                    && HexFormat.of().formatHex(stream.getMessageDigest().digest()).equalsIgnoreCase(hash);
            }
        }
    }

    private static MessageDigest sha1() {
        try {
            return MessageDigest.getInstance("SHA-1");
        } catch (final NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-1 is required to be available on every JVM", exception);
        }
    }

}
