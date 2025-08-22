package org.xbill.DNS;

import androidx.constraintlayout.core.motion.utils.v;

public class MXRecord extends U16NameBase {
    private static final long serialVersionUID = 2914841027584208546L;

    MXRecord() {
    }

    public MXRecord(Name name, int i10, long j10, int i11, Name name2) {
        super(name, 15, i10, j10, i11, "priority", name2, v.a.M);
    }

    public Name getAdditionalName() {
        return getNameField();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new MXRecord();
    }

    public int getPriority() {
        return getU16Field();
    }

    public Name getTarget() {
        return getNameField();
    }

    /* access modifiers changed from: package-private */
    public void rrToWire(DNSOutput dNSOutput, Compression compression, boolean z10) {
        dNSOutput.writeU16(this.u16Field);
        this.nameField.toWire(dNSOutput, compression, z10);
    }
}
