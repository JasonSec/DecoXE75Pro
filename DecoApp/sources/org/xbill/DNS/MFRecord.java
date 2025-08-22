package org.xbill.DNS;

public class MFRecord extends SingleNameBase {
    private static final long serialVersionUID = -6670449036843028169L;

    MFRecord() {
    }

    public MFRecord(Name name, int i10, long j10, Name name2) {
        super(name, 4, i10, j10, name2, "mail agent");
    }

    public Name getAdditionalName() {
        return getSingleName();
    }

    public Name getMailAgent() {
        return getSingleName();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new MFRecord();
    }
}
