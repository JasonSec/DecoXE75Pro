package org.xbill.DNS;

import java.io.IOException;
import org.xbill.DNS.utils.base64;

public class OPENPGPKEYRecord extends Record {
    private static final long serialVersionUID = -1277262990243423062L;
    private byte[] cert;

    OPENPGPKEYRecord() {
    }

    public OPENPGPKEYRecord(Name name, int i10, long j10, byte[] bArr) {
        super(name, 61, i10, j10);
        this.cert = bArr;
    }

    public byte[] getCert() {
        return this.cert;
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new OPENPGPKEYRecord();
    }

    /* access modifiers changed from: package-private */
    public void rdataFromString(Tokenizer tokenizer, Name name) throws IOException {
        this.cert = tokenizer.getBase64();
    }

    /* access modifiers changed from: package-private */
    public void rrFromWire(DNSInput dNSInput) throws IOException {
        this.cert = dNSInput.readByteArray();
    }

    /* access modifiers changed from: package-private */
    public String rrToString() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        if (this.cert != null) {
            if (Options.check("multiline")) {
                stringBuffer.append("(\n");
                str = base64.formatString(this.cert, 64, "\t", true);
            } else {
                str = base64.toString(this.cert);
            }
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public void rrToWire(DNSOutput dNSOutput, Compression compression, boolean z10) {
        dNSOutput.writeByteArray(this.cert);
    }
}
