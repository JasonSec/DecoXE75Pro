package io.netty.channel.unix;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

public final class NativeInetAddress {
    private static final byte[] IPV4_MAPPED_IPV6_PREFIX = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1};
    final byte[] address;
    final int scopeId;

    public NativeInetAddress(byte[] bArr) {
        this(bArr, 0);
    }

    public NativeInetAddress(byte[] bArr, int i10) {
        this.address = bArr;
        this.scopeId = i10;
    }

    public static InetSocketAddress address(byte[] bArr, int i10, int i11) {
        InetAddress inetAddress;
        int i12 = i10 + i11;
        int decodeInt = decodeInt(bArr, i12 - 4);
        if (i11 == 8) {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, i10, bArr2, 0, 4);
            inetAddress = InetAddress.getByAddress(bArr2);
        } else if (i11 == 24) {
            try {
                byte[] bArr3 = new byte[16];
                System.arraycopy(bArr, i10, bArr3, 0, 16);
                inetAddress = Inet6Address.getByAddress((String) null, bArr3, decodeInt(bArr, i12 - 8));
            } catch (UnknownHostException e10) {
                throw new Error("Should never happen", e10);
            }
        } else {
            throw new Error();
        }
        return new InetSocketAddress(inetAddress, decodeInt);
    }

    public static void copyIpv4MappedIpv6Address(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = IPV4_MAPPED_IPV6_PREFIX;
        System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
        System.arraycopy(bArr, 0, bArr2, 12, bArr.length);
    }

    static int decodeInt(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public static byte[] ipv4MappedIpv6Address(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        copyIpv4MappedIpv6Address(bArr, bArr2);
        return bArr2;
    }

    public static NativeInetAddress newInstance(InetAddress inetAddress) {
        byte[] address2 = inetAddress.getAddress();
        return inetAddress instanceof Inet6Address ? new NativeInetAddress(address2, ((Inet6Address) inetAddress).getScopeId()) : new NativeInetAddress(ipv4MappedIpv6Address(address2));
    }

    public byte[] address() {
        return this.address;
    }

    public int scopeId() {
        return this.scopeId;
    }
}
