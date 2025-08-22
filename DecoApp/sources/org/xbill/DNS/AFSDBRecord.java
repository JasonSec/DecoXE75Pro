package org.xbill.DNS;

public class AFSDBRecord extends U16NameBase {
    private static final long serialVersionUID = 3034379930729102437L;

    AFSDBRecord() {
    }

    public AFSDBRecord(Name name, int i10, long j10, int i11, Name name2) {
        super(name, 18, i10, j10, i11, "subtype", name2, "host");
    }

    public Name getHost() {
        return getNameField();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new AFSDBRecord();
    }

    public int getSubtype() {
        return getU16Field();
    }
}
