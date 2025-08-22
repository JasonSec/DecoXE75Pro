package org.xbill.DNS;

import androidx.constraintlayout.core.motion.utils.v;

public class KXRecord extends U16NameBase {
    private static final long serialVersionUID = 7448568832769757809L;

    KXRecord() {
    }

    public KXRecord(Name name, int i10, long j10, int i11, Name name2) {
        super(name, 36, i10, j10, i11, "preference", name2, v.a.M);
    }

    public Name getAdditionalName() {
        return getNameField();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new KXRecord();
    }

    public int getPreference() {
        return getU16Field();
    }

    public Name getTarget() {
        return getNameField();
    }
}
