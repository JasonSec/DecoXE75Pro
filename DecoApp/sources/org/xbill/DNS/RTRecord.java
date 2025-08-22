package org.xbill.DNS;

public class RTRecord extends U16NameBase {
    private static final long serialVersionUID = -3206215651648278098L;

    RTRecord() {
    }

    public RTRecord(Name name, int i10, long j10, int i11, Name name2) {
        super(name, 21, i10, j10, i11, "preference", name2, "intermediateHost");
    }

    public Name getIntermediateHost() {
        return getNameField();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new RTRecord();
    }

    public int getPreference() {
        return getU16Field();
    }
}
