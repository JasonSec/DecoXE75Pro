package io.netty.handler.codec.spdy;

public enum SpdyVersion {
    SPDY_3_1(3, 1);
    
    private final int minorVersion;
    private final int version;

    private SpdyVersion(int i10, int i11) {
        this.version = i10;
        this.minorVersion = i11;
    }

    /* access modifiers changed from: package-private */
    public int getMinorVersion() {
        return this.minorVersion;
    }

    /* access modifiers changed from: package-private */
    public int getVersion() {
        return this.version;
    }
}
