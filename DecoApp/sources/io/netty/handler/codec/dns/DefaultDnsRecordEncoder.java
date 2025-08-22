package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.handler.codec.UnsupportedMessageTypeException;
import kl.a;

public class DefaultDnsRecordEncoder implements DnsRecordEncoder {
    private static final int PREFIX_MASK = 7;
    private static final Class<?>[] SUPPORTED_MESSAGES = {DnsQuestion.class, DnsPtrRecord.class, DnsOptEcsRecord.class, DnsOptPseudoRecord.class, DnsRawRecord.class};

    protected DefaultDnsRecordEncoder() {
    }

    static int calculateEcsAddressLength(int i10, int i11) {
        return (i10 >>> 3) + (i11 != 0 ? 1 : 0);
    }

    private void encodeOptEcsRecord(DnsOptEcsRecord dnsOptEcsRecord, ByteBuf byteBuf) throws Exception {
        encodeRecord0(dnsOptEcsRecord, byteBuf);
        int sourcePrefixLength = dnsOptEcsRecord.sourcePrefixLength();
        int scopePrefixLength = dnsOptEcsRecord.scopePrefixLength();
        int i10 = sourcePrefixLength & 7;
        byte[] address = dnsOptEcsRecord.address();
        int length = address.length << 3;
        if (length < sourcePrefixLength || sourcePrefixLength < 0) {
            throw new IllegalArgumentException(sourcePrefixLength + a.f87086c + sourcePrefixLength + " (expected: 0 >= " + length + ')');
        }
        InternetProtocolFamily internetProtocolFamily = address.length == 4 ? InternetProtocolFamily.IPv4 : InternetProtocolFamily.IPv6;
        int calculateEcsAddressLength = calculateEcsAddressLength(sourcePrefixLength, i10);
        int i11 = calculateEcsAddressLength + 8;
        byteBuf.writeShort(i11);
        byteBuf.writeShort(8);
        byteBuf.writeShort(i11 - 4);
        byteBuf.writeShort((short) internetProtocolFamily.addressNumber());
        byteBuf.writeByte(sourcePrefixLength);
        byteBuf.writeByte(scopePrefixLength);
        if (i10 > 0) {
            int i12 = calculateEcsAddressLength - 1;
            byteBuf.writeBytes(address, 0, i12);
            byteBuf.writeByte(padWithZeros(address[i12], i10));
            return;
        }
        byteBuf.writeBytes(address, 0, calculateEcsAddressLength);
    }

    private void encodeOptPseudoRecord(DnsOptPseudoRecord dnsOptPseudoRecord, ByteBuf byteBuf) throws Exception {
        encodeRecord0(dnsOptPseudoRecord, byteBuf);
        byteBuf.writeShort(0);
    }

    private void encodePtrRecord(DnsPtrRecord dnsPtrRecord, ByteBuf byteBuf) throws Exception {
        encodeRecord0(dnsPtrRecord, byteBuf);
        encodeName(dnsPtrRecord.hostname(), byteBuf);
    }

    private void encodeRawRecord(DnsRawRecord dnsRawRecord, ByteBuf byteBuf) throws Exception {
        encodeRecord0(dnsRawRecord, byteBuf);
        ByteBuf content = dnsRawRecord.content();
        int readableBytes = content.readableBytes();
        byteBuf.writeShort(readableBytes);
        byteBuf.writeBytes(content, content.readerIndex(), readableBytes);
    }

    private void encodeRecord0(DnsRecord dnsRecord, ByteBuf byteBuf) throws Exception {
        encodeName(dnsRecord.name(), byteBuf);
        byteBuf.writeShort(dnsRecord.type().intValue());
        byteBuf.writeShort(dnsRecord.dnsClass());
        byteBuf.writeInt((int) dnsRecord.timeToLive());
    }

    private static byte padWithZeros(byte b10, int i10) {
        byte b11;
        switch (i10) {
            case 0:
                return 0;
            case 1:
                b11 = b10 & 128;
                break;
            case 2:
                b11 = b10 & 192;
                break;
            case 3:
                b11 = b10 & 224;
                break;
            case 4:
                b11 = b10 & 240;
                break;
            case 5:
                b11 = b10 & 248;
                break;
            case 6:
                b11 = b10 & 252;
                break;
            case 7:
                b11 = b10 & 254;
                break;
            case 8:
                return b10;
            default:
                throw new IllegalArgumentException("lowOrderBitsToPreserve: " + i10);
        }
        return (byte) b11;
    }

    /* access modifiers changed from: protected */
    public void encodeName(String str, ByteBuf byteBuf) throws Exception {
        DnsCodecUtil.encodeDomainName(str, byteBuf);
    }

    public final void encodeQuestion(DnsQuestion dnsQuestion, ByteBuf byteBuf) throws Exception {
        encodeName(dnsQuestion.name(), byteBuf);
        byteBuf.writeShort(dnsQuestion.type().intValue());
        byteBuf.writeShort(dnsQuestion.dnsClass());
    }

    public void encodeRecord(DnsRecord dnsRecord, ByteBuf byteBuf) throws Exception {
        if (dnsRecord instanceof DnsQuestion) {
            encodeQuestion((DnsQuestion) dnsRecord, byteBuf);
        } else if (dnsRecord instanceof DnsPtrRecord) {
            encodePtrRecord((DnsPtrRecord) dnsRecord, byteBuf);
        } else if (dnsRecord instanceof DnsOptEcsRecord) {
            encodeOptEcsRecord((DnsOptEcsRecord) dnsRecord, byteBuf);
        } else if (dnsRecord instanceof DnsOptPseudoRecord) {
            encodeOptPseudoRecord((DnsOptPseudoRecord) dnsRecord, byteBuf);
        } else if (dnsRecord instanceof DnsRawRecord) {
            encodeRawRecord((DnsRawRecord) dnsRecord, byteBuf);
        } else {
            throw new UnsupportedMessageTypeException((Object) dnsRecord, SUPPORTED_MESSAGES);
        }
    }
}
