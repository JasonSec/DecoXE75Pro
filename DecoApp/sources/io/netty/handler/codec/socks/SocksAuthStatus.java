package io.netty.handler.codec.socks;

public enum SocksAuthStatus {
    SUCCESS((byte) 0),
    FAILURE((byte) -1);
    

    /* renamed from: b  reason: collision with root package name */
    private final byte f87893b;

    private SocksAuthStatus(byte b10) {
        this.f87893b = b10;
    }

    @Deprecated
    public static SocksAuthStatus fromByte(byte b10) {
        return valueOf(b10);
    }

    public static SocksAuthStatus valueOf(byte b10) {
        for (SocksAuthStatus socksAuthStatus : values()) {
            if (socksAuthStatus.f87893b == b10) {
                return socksAuthStatus;
            }
        }
        return FAILURE;
    }

    public byte byteValue() {
        return this.f87893b;
    }
}
