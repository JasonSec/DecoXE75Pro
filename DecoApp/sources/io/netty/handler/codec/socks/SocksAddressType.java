package io.netty.handler.codec.socks;

public enum SocksAddressType {
    IPv4((byte) 1),
    DOMAIN((byte) 3),
    IPv6((byte) 4),
    UNKNOWN((byte) -1);
    

    /* renamed from: b  reason: collision with root package name */
    private final byte f87891b;

    private SocksAddressType(byte b10) {
        this.f87891b = b10;
    }

    @Deprecated
    public static SocksAddressType fromByte(byte b10) {
        return valueOf(b10);
    }

    public static SocksAddressType valueOf(byte b10) {
        for (SocksAddressType socksAddressType : values()) {
            if (socksAddressType.f87891b == b10) {
                return socksAddressType;
            }
        }
        return UNKNOWN;
    }

    public byte byteValue() {
        return this.f87891b;
    }
}
