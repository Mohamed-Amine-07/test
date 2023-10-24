package com.generix.legalreferential.domain.enumeration;

public enum FormatFile {
    JSON("JSON"),
    CSV("CSV"),
    XML("XML");

    private final String text;

    /**
     * @param text
     */
    FormatFile(final String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }
}
