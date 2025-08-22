package io.netty.handler.codec.socks;

public enum SocksAuthScheme {
    NO_AUTH((byte) 0),
    AUTH_GSSAPI((byte) 1),
    AUTH_PASSWORD((byte) 2),
    UNKNOWN((byte) -1);
    

    /* renamed from: b  reason: collision with root package name */
    private final byte f87892b;

    private SocksAuthScheme(byte b10) {
        this.f87892b = b10;
    }

    @Deprecated
    public static SocksAuthScheme fromByte(byte b10) {
        return valueOf(b10);
    }

    public static SocksAuthScheme valueOf(byte b10) {
        for (SocksAuthScheme socksAuthScheme : values()) {
            if (socksAuthScheme.f87892b == b10) {
                return socksAuthScheme;
            }
        }
        return UNKNOWN;
    }

    public byte byteValue() {
        return this.f87892b;
    }
}
