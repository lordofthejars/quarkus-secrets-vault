package org.acme;

public record CatImage(
        String id,
        String url,
        int width,
        int height
) {}
