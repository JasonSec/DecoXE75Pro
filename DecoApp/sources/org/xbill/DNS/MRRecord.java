package org.xbill.DNS;

public class MRRecord extends SingleNameBase {
    private static final long serialVersionUID = -5617939094209927533L;

    MRRecord() {
    }

    public MRRecord(Name name, int i10, long j10, Name name2) {
        super(name, 9, i10, j10, name2, "new name");
    }

    public Name getNewName() {
        return getSingleName();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new MRRecord();
    }
}
