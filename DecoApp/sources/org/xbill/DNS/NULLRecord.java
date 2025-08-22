package org.xbill.DNS;

import java.io.IOException;

public class NULLRecord extends Record {
    private static final long serialVersionUID = -5796493183235216538L;
    private byte[] data;

    NULLRecord() {
    }

    public NULLRecord(Name name, int i10, long j10, byte[] bArr) {
        super(name, 10, i10, j10);
        if (bArr.length <= 65535) {
            this.data = bArr;
            return;
        }
        throw new IllegalArgumentException("data must be <65536 bytes");
    }

    public byte[] getData() {
        return this.data;
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new NULLRecord();
    }

    /* access modifiers changed from: package-private */
    public void rdataFromString(Tokenizer tokenizer, Name name) throws IOException {
        throw tokenizer.exception("no defined text format for NULL records");
    }

    /* access modifiers changed from: package-private */
    public void rrFromWire(DNSInput dNSInput) throws IOException {
        this.data = dNSInput.readByteArray();
    }

    /* access modifiers changed from: package-private */
    public String rrToString() {
        return Record.unknownToString(this.data);
    }

    /* access modifiers changed from: package-private */
    public void rrToWire(DNSOutput dNSOutput, Compression compression, boolean z10) {
        dNSOutput.writeByteArray(this.data);
    }
}
