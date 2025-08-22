package io.netty.handler.codec.haproxy;

public enum HAProxyProtocolVersion {
    V1((byte) 16),
    V2((byte) 32);
    
    private static final byte VERSION_MASK = -16;
    private final byte byteValue;

    private HAProxyProtocolVersion(byte b10) {
        this.byteValue = b10;
    }

    public static HAProxyProtocolVersion valueOf(byte b10) {
        byte b11 = b10 & VERSION_MASK;
        byte b12 = (byte) b11;
        if (b12 == 16) {
            return V1;
        }
        if (b12 == 32) {
            return V2;
        }
        throw new IllegalArgumentException("unknown version: " + b11);
    }

    public byte byteValue() {
        return this.byteValue;
    }
}
