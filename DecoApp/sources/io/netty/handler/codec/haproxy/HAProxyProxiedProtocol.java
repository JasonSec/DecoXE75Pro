package io.netty.handler.codec.haproxy;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import jcifs.internal.smb1.c;

public enum HAProxyProxiedProtocol {
    UNKNOWN((byte) 0, AddressFamily.AF_UNSPEC, TransportProtocol.UNSPEC),
    TCP4((byte) 17, r15, r1),
    TCP6(BinaryMemcacheOpcodes.SASL_AUTH, r3, r21),
    UDP4((byte) 18, r15, r5),
    UDP6((byte) 34, r3, r5),
    UNIX_STREAM((byte) 49, r20, r21),
    UNIX_DGRAM(c.f91090i1, r20, r5);
    
    private final AddressFamily addressFamily;
    private final byte byteValue;
    private final TransportProtocol transportProtocol;

    public enum AddressFamily {
        AF_UNSPEC((byte) 0),
        AF_IPv4((byte) 16),
        AF_IPv6((byte) 32),
        AF_UNIX((byte) 48);
        
        private static final byte FAMILY_MASK = -16;
        private final byte byteValue;

        private AddressFamily(byte b10) {
            this.byteValue = b10;
        }

        public static AddressFamily valueOf(byte b10) {
            byte b11 = b10 & FAMILY_MASK;
            byte b12 = (byte) b11;
            if (b12 == 0) {
                return AF_UNSPEC;
            }
            if (b12 == 16) {
                return AF_IPv4;
            }
            if (b12 == 32) {
                return AF_IPv6;
            }
            if (b12 == 48) {
                return AF_UNIX;
            }
            throw new IllegalArgumentException("unknown address family: " + b11);
        }

        public byte byteValue() {
            return this.byteValue;
        }
    }

    public enum TransportProtocol {
        UNSPEC((byte) 0),
        STREAM((byte) 1),
        DGRAM((byte) 2);
        
        private static final byte TRANSPORT_MASK = 15;
        private final byte transportByte;

        private TransportProtocol(byte b10) {
            this.transportByte = b10;
        }

        public static TransportProtocol valueOf(byte b10) {
            byte b11 = b10 & 15;
            byte b12 = (byte) b11;
            if (b12 == 0) {
                return UNSPEC;
            }
            if (b12 == 1) {
                return STREAM;
            }
            if (b12 == 2) {
                return DGRAM;
            }
            throw new IllegalArgumentException("unknown transport protocol: " + b11);
        }

        public byte byteValue() {
            return this.transportByte;
        }
    }

    private HAProxyProxiedProtocol(byte b10, AddressFamily addressFamily2, TransportProtocol transportProtocol2) {
        this.byteValue = b10;
        this.addressFamily = addressFamily2;
        this.transportProtocol = transportProtocol2;
    }

    public static HAProxyProxiedProtocol valueOf(byte b10) {
        if (b10 == 0) {
            return UNKNOWN;
        }
        if (b10 == 17) {
            return TCP4;
        }
        if (b10 == 18) {
            return UDP4;
        }
        if (b10 == 33) {
            return TCP6;
        }
        if (b10 == 34) {
            return UDP6;
        }
        if (b10 == 49) {
            return UNIX_STREAM;
        }
        if (b10 == 50) {
            return UNIX_DGRAM;
        }
        throw new IllegalArgumentException("unknown transport protocol + address family: " + (b10 & 255));
    }

    public AddressFamily addressFamily() {
        return this.addressFamily;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public TransportProtocol transportProtocol() {
        return this.transportProtocol;
    }
}
