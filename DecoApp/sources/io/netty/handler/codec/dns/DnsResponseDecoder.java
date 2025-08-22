package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.util.internal.ObjectUtil;
import java.net.SocketAddress;

abstract class DnsResponseDecoder<A extends SocketAddress> {
    private final DnsRecordDecoder recordDecoder;

    DnsResponseDecoder(DnsRecordDecoder dnsRecordDecoder) {
        this.recordDecoder = (DnsRecordDecoder) ObjectUtil.checkNotNull(dnsRecordDecoder, "recordDecoder");
    }

    private void decodeQuestions(DnsResponse dnsResponse, ByteBuf byteBuf, int i10) throws Exception {
        while (i10 > 0) {
            dnsResponse.addRecord(DnsSection.QUESTION, this.recordDecoder.decodeQuestion(byteBuf));
            i10--;
        }
    }

    private boolean decodeRecords(DnsResponse dnsResponse, DnsSection dnsSection, ByteBuf byteBuf, int i10) throws Exception {
        while (i10 > 0) {
            DnsRecord decodeRecord = this.recordDecoder.decodeRecord(byteBuf);
            if (decodeRecord == null) {
                return false;
            }
            dnsResponse.addRecord(dnsSection, decodeRecord);
            i10--;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public final DnsResponse decode(A a10, A a11, ByteBuf byteBuf) throws Exception {
        int readUnsignedShort = byteBuf.readUnsignedShort();
        int readUnsignedShort2 = byteBuf.readUnsignedShort();
        if ((readUnsignedShort2 >> 15) != 0) {
            DnsResponse newResponse = newResponse(a10, a11, readUnsignedShort, DnsOpCode.valueOf((byte) ((readUnsignedShort2 >> 11) & 15)), DnsResponseCode.valueOf((byte) (readUnsignedShort2 & 15)));
            boolean z10 = true;
            newResponse.setRecursionDesired(((readUnsignedShort2 >> 8) & 1) == 1);
            newResponse.setAuthoritativeAnswer(((readUnsignedShort2 >> 10) & 1) == 1);
            newResponse.setTruncated(((readUnsignedShort2 >> 9) & 1) == 1);
            if (((readUnsignedShort2 >> 7) & 1) != 1) {
                z10 = false;
            }
            newResponse.setRecursionAvailable(z10);
            newResponse.setZ((readUnsignedShort2 >> 4) & 7);
            try {
                int readUnsignedShort3 = byteBuf.readUnsignedShort();
                int readUnsignedShort4 = byteBuf.readUnsignedShort();
                int readUnsignedShort5 = byteBuf.readUnsignedShort();
                int readUnsignedShort6 = byteBuf.readUnsignedShort();
                decodeQuestions(newResponse, byteBuf, readUnsignedShort3);
                if (!decodeRecords(newResponse, DnsSection.ANSWER, byteBuf, readUnsignedShort4) || !decodeRecords(newResponse, DnsSection.AUTHORITY, byteBuf, readUnsignedShort5)) {
                    return newResponse;
                }
                decodeRecords(newResponse, DnsSection.ADDITIONAL, byteBuf, readUnsignedShort6);
                return newResponse;
            } catch (Throwable th2) {
                newResponse.release();
                throw th2;
            }
        } else {
            throw new CorruptedFrameException("not a response");
        }
    }

    /* access modifiers changed from: protected */
    public abstract DnsResponse newResponse(A a10, A a11, int i10, DnsOpCode dnsOpCode, DnsResponseCode dnsResponseCode) throws Exception;
}
