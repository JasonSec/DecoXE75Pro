package org.xbill.DNS;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;

abstract class U16NameBase extends Record {
    private static final long serialVersionUID = -8315884183112502995L;
    protected Name nameField;
    protected int u16Field;

    protected U16NameBase() {
    }

    protected U16NameBase(Name name, int i10, int i11, long j10) {
        super(name, i10, i11, j10);
    }

    protected U16NameBase(Name name, int i10, int i11, long j10, int i12, String str, Name name2, String str2) {
        super(name, i10, i11, j10);
        this.u16Field = Record.checkU16(str, i12);
        this.nameField = Record.checkName(str2, name2);
    }

    /* access modifiers changed from: protected */
    public Name getNameField() {
        return this.nameField;
    }

    /* access modifiers changed from: protected */
    public int getU16Field() {
        return this.u16Field;
    }

    /* access modifiers changed from: package-private */
    public void rdataFromString(Tokenizer tokenizer, Name name) throws IOException {
        this.u16Field = tokenizer.getUInt16();
        this.nameField = tokenizer.getName(name);
    }

    /* access modifiers changed from: package-private */
    public void rrFromWire(DNSInput dNSInput) throws IOException {
        this.u16Field = dNSInput.readU16();
        this.nameField = new Name(dNSInput);
    }

    /* access modifiers changed from: package-private */
    public String rrToString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.u16Field);
        stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(this.nameField);
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    public void rrToWire(DNSOutput dNSOutput, Compression compression, boolean z10) {
        dNSOutput.writeU16(this.u16Field);
        this.nameField.toWire(dNSOutput, (Compression) null, z10);
    }
}
