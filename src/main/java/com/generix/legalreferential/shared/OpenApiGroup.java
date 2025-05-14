package com.generix.legalreferential.shared;

import java.util.List;

public class OpenApiGroup {

    private final String name;
    private final String title;
    private final String version;
    private final String urlPattern;
    private final String url;
    private final String description;
    private final List<String> packagesToScan;

    public OpenApiGroup(
        String name,
        String title,
        String version,
        String urlPattern,
        String url,
        String description,
        List<String> packagesToScan
    ) {
        this.name = name;
        this.title = title;
        this.version = version;
        this.urlPattern = urlPattern;
        this.url = url;
        this.description = description;
        this.packagesToScan = packagesToScan;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public String getVersion() {
        return version;
    }

    public String getUrlPattern() {
        return urlPattern;
    }

    public String getUrl() {
        return url;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getPackagesToScan() {
        return packagesToScan;
    }
}
