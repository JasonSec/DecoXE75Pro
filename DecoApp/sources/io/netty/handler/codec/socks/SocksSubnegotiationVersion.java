package io.netty.handler.codec.socks;

public enum SocksSubnegotiationVersion {
    AUTH_PASSWORD((byte) 1),
    UNKNOWN((byte) -1);
    

    /* renamed from: b  reason: collision with root package name */
    private final byte f87897b;

    private SocksSubnegotiationVersion(byte b10) {
        this.f87897b = b10;
    }

    @Deprecated
    public static SocksSubnegotiationVersion fromByte(byte b10) {
        return valueOf(b10);
    }

    public static SocksSubnegotiationVersion valueOf(byte b10) {
        for (SocksSubnegotiationVersion socksSubnegotiationVersion : values()) {
            if (socksSubnegotiationVersion.f87897b == b10) {
                return socksSubnegotiationVersion;
            }
        }
        return UNKNOWN;
    }

    public byte byteValue() {
        return this.f87897b;
    }
}
