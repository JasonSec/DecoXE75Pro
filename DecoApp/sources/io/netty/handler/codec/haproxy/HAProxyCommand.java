package io.netty.handler.codec.haproxy;

public enum HAProxyCommand {
    LOCAL((byte) 0),
    PROXY((byte) 1);
    
    private static final byte COMMAND_MASK = 15;
    private final byte byteValue;

    private HAProxyCommand(byte b10) {
        this.byteValue = b10;
    }

    public static HAProxyCommand valueOf(byte b10) {
        byte b11 = b10 & 15;
        byte b12 = (byte) b11;
        if (b12 == 0) {
            return LOCAL;
        }
        if (b12 == 1) {
            return PROXY;
        }
        throw new IllegalArgumentException("unknown command: " + b11);
    }

    public byte byteValue() {
        return this.byteValue;
    }
}
