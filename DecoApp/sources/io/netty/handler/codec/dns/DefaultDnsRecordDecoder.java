package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;

public class DefaultDnsRecordDecoder implements DnsRecordDecoder {
    static final String ROOT = ".";

    protected DefaultDnsRecordDecoder() {
    }

    public static String decodeName(ByteBuf byteBuf) {
        return DnsCodecUtil.decodeDomainName(byteBuf);
    }

    /* access modifiers changed from: protected */
    public String decodeName0(ByteBuf byteBuf) {
        return decodeName(byteBuf);
    }

    public final DnsQuestion decodeQuestion(ByteBuf byteBuf) throws Exception {
        return new DefaultDnsQuestion(decodeName(byteBuf), DnsRecordType.valueOf(byteBuf.readUnsignedShort()), byteBuf.readUnsignedShort());
    }

    public final <T extends DnsRecord> T decodeRecord(ByteBuf byteBuf) throws Exception {
        int readerIndex = byteBuf.readerIndex();
        String decodeName = decodeName(byteBuf);
        int writerIndex = byteBuf.writerIndex();
        if (writerIndex - byteBuf.readerIndex() < 10) {
            byteBuf.readerIndex(readerIndex);
            return null;
        }
        DnsRecordType valueOf = DnsRecordType.valueOf(byteBuf.readUnsignedShort());
        int readUnsignedShort = byteBuf.readUnsignedShort();
        long readUnsignedInt = byteBuf.readUnsignedInt();
        int readUnsignedShort2 = byteBuf.readUnsignedShort();
        int readerIndex2 = byteBuf.readerIndex();
        if (writerIndex - readerIndex2 < readUnsignedShort2) {
            byteBuf.readerIndex(readerIndex);
            return null;
        }
        T decodeRecord = decodeRecord(decodeName, valueOf, readUnsignedShort, readUnsignedInt, byteBuf, readerIndex2, readUnsignedShort2);
        byteBuf.readerIndex(readerIndex2 + readUnsignedShort2);
        return decodeRecord;
    }

    /* access modifiers changed from: protected */
    public DnsRecord decodeRecord(String str, DnsRecordType dnsRecordType, int i10, long j10, ByteBuf byteBuf, int i11, int i12) throws Exception {
        DnsRecordType dnsRecordType2 = dnsRecordType;
        int i13 = i11;
        if (dnsRecordType2 == DnsRecordType.PTR) {
            return new DefaultDnsPtrRecord(str, i10, j10, decodeName0(byteBuf.duplicate().setIndex(i13, i13 + i12)));
        }
        if (dnsRecordType2 == DnsRecordType.CNAME || dnsRecordType2 == DnsRecordType.NS) {
            return new DefaultDnsRawRecord(str, dnsRecordType, i10, j10, DnsCodecUtil.decompressDomainName(byteBuf.duplicate().setIndex(i13, i13 + i12)));
        }
        return new DefaultDnsRawRecord(str, dnsRecordType, i10, j10, byteBuf.retainedDuplicate().setIndex(i13, i13 + i12));
    }
}
