package org.xbill.DNS;

import androidx.constraintlayout.core.motion.utils.v;

public class NSRecord extends SingleCompressedNameBase {
    private static final long serialVersionUID = 487170758138268838L;

    NSRecord() {
    }

    public NSRecord(Name name, int i10, long j10, Name name2) {
        super(name, 2, i10, j10, name2, v.a.M);
    }

    public Name getAdditionalName() {
        return getSingleName();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new NSRecord();
    }

    public Name getTarget() {
        return getSingleName();
    }
}
