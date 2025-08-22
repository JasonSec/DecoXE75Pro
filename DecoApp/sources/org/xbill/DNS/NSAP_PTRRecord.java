package org.xbill.DNS;

import androidx.constraintlayout.core.motion.utils.v;

public class NSAP_PTRRecord extends SingleNameBase {
    private static final long serialVersionUID = 2386284746382064904L;

    NSAP_PTRRecord() {
    }

    public NSAP_PTRRecord(Name name, int i10, long j10, Name name2) {
        super(name, 23, i10, j10, name2, v.a.M);
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new NSAP_PTRRecord();
    }

    public Name getTarget() {
        return getSingleName();
    }
}
