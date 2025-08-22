package org.xbill.DNS;

import androidx.constraintlayout.core.motion.utils.v;

public class PTRRecord extends SingleCompressedNameBase {
    private static final long serialVersionUID = -8321636610425434192L;

    PTRRecord() {
    }

    public PTRRecord(Name name, int i10, long j10, Name name2) {
        super(name, 12, i10, j10, name2, v.a.M);
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new PTRRecord();
    }

    public Name getTarget() {
        return getSingleName();
    }
}
