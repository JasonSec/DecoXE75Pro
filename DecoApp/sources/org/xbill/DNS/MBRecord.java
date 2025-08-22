package org.xbill.DNS;

public class MBRecord extends SingleNameBase {
    private static final long serialVersionUID = 532349543479150419L;

    MBRecord() {
    }

    public MBRecord(Name name, int i10, long j10, Name name2) {
        super(name, 7, i10, j10, name2, "mailbox");
    }

    public Name getAdditionalName() {
        return getSingleName();
    }

    public Name getMailbox() {
        return getSingleName();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new MBRecord();
    }
}
