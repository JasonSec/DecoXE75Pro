package io.netty.handler.ssl.ocsp;

public final class OcspValidationEvent {
    private final OcspResponse response;

    public OcspValidationEvent(OcspResponse ocspResponse) {
        this.response = ocspResponse;
    }

    public OcspResponse response() {
        return this.response;
    }

    public String toString() {
        return "OcspValidationEvent{response=" + this.response + '}';
    }
}
