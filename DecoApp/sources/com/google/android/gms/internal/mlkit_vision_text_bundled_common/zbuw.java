package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;

public class zbuw extends IOException {
    private zbvx zba = null;

    public zbuw(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public zbuw(String str) {
        super(str);
    }

    static zbuv zba() {
        return new zbuv("Protocol message tag had invalid wire type.");
    }

    static zbuw zbb() {
        return new zbuw("Protocol message contained an invalid tag (zero).");
    }

    static zbuw zbc() {
        return new zbuw("Protocol message had invalid UTF-8.");
    }

    static zbuw zbd() {
        return new zbuw("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static zbuw zbe() {
        return new zbuw("Failed to parse the message.");
    }

    static zbuw zbg() {
        return new zbuw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final zbuw zbf(zbvx zbvx) {
        this.zba = zbvx;
        return this;
    }
}
