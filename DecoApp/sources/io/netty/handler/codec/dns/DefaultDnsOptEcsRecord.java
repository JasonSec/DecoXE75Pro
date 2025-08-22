package io.netty.handler.codec.dns;

import io.netty.channel.socket.InternetProtocolFamily;
import java.util.Arrays;

public final class DefaultDnsOptEcsRecord extends AbstractDnsOptPseudoRrRecord implements DnsOptEcsRecord {
    private final byte[] address;
    private final int srcPrefixLength;

    public DefaultDnsOptEcsRecord(int i10, int i11, int i12, int i13, byte[] bArr) {
        super(i10, i11, i12);
        this.srcPrefixLength = i13;
        this.address = (byte[]) verifyAddress(bArr).clone();
    }

    public DefaultDnsOptEcsRecord(int i10, int i11, byte[] bArr) {
        this(i10, 0, 0, i11, bArr);
    }

    public DefaultDnsOptEcsRecord(int i10, InternetProtocolFamily internetProtocolFamily) {
        this(i10, 0, 0, 0, internetProtocolFamily.localhost().getAddress());
    }

    private static byte[] verifyAddress(byte[] bArr) {
        if (bArr.length == 4 || bArr.length == 16) {
            return bArr;
        }
        throw new IllegalArgumentException("bytes.length must either 4 or 16");
    }

    public byte[] address() {
        return (byte[]) this.address.clone();
    }

    public int scopePrefixLength() {
        return 0;
    }

    public int sourcePrefixLength() {
        return this.srcPrefixLength;
    }

    public String toString() {
        StringBuilder stringBuilder = toStringBuilder();
        stringBuilder.setLength(stringBuilder.length() - 1);
        stringBuilder.append(" address:");
        stringBuilder.append(Arrays.toString(this.address));
        stringBuilder.append(" sourcePrefixLength:");
        stringBuilder.append(sourcePrefixLength());
        stringBuilder.append(" scopePrefixLength:");
        stringBuilder.append(scopePrefixLength());
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
