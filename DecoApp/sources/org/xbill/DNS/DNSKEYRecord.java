package org.xbill.DNS;

import java.io.IOException;
import org.xbill.DNS.DNSSEC;

public class DNSKEYRecord extends KEYBase {
    private static final long serialVersionUID = -8679800040426675002L;

    public static class Flags {
        public static final int REVOKE = 128;
        public static final int SEP_KEY = 1;
        public static final int ZONE_KEY = 256;

        private Flags() {
        }
    }

    public static class Protocol {
        public static final int DNSSEC = 3;

        private Protocol() {
        }
    }

    DNSKEYRecord() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DNSKEYRecord(org.xbill.DNS.Name r12, int r13, long r14, int r16, int r17, int r18, java.security.PublicKey r19) throws org.xbill.DNS.DNSSEC.DNSSECException {
        /*
            r11 = this;
            r0 = r19
            r3 = 48
            r9 = r18
            byte[] r10 = org.xbill.DNS.DNSSEC.fromPublicKey(r0, r9)
            r1 = r11
            r2 = r12
            r4 = r13
            r5 = r14
            r7 = r16
            r8 = r17
            r1.<init>(r2, r3, r4, r5, r7, r8, r9, r10)
            r1.publicKey = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.DNSKEYRecord.<init>(org.xbill.DNS.Name, int, long, int, int, int, java.security.PublicKey):void");
    }

    public DNSKEYRecord(Name name, int i10, long j10, int i11, int i12, int i13, byte[] bArr) {
        super(name, 48, i10, j10, i11, i12, i13, bArr);
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new DNSKEYRecord();
    }

    /* access modifiers changed from: package-private */
    public void rdataFromString(Tokenizer tokenizer, Name name) throws IOException {
        this.flags = tokenizer.getUInt16();
        this.proto = tokenizer.getUInt8();
        String string = tokenizer.getString();
        int value = DNSSEC.Algorithm.value(string);
        this.alg = value;
        if (value >= 0) {
            this.key = tokenizer.getBase64();
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid algorithm: ");
        stringBuffer.append(string);
        throw tokenizer.exception(stringBuffer.toString());
    }
}
