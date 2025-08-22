package io.netty.handler.codec.socks;

public enum SocksProtocolVersion {
    SOCKS4a((byte) 4),
    SOCKS5((byte) 5),
    UNKNOWN((byte) -1);
    

    /* renamed from: b  reason: collision with root package name */
    private final byte f87896b;

    private SocksProtocolVersion(byte b10) {
        this.f87896b = b10;
    }

    @Deprecated
    public static SocksProtocolVersion fromByte(byte b10) {
        return valueOf(b10);
    }

    public static SocksProtocolVersion valueOf(byte b10) {
        for (SocksProtocolVersion socksProtocolVersion : values()) {
            if (socksProtocolVersion.f87896b == b10) {
                return socksProtocolVersion;
            }
        }
        return UNKNOWN;
    }

    public byte byteValue() {
        return this.f87896b;
    }
}
