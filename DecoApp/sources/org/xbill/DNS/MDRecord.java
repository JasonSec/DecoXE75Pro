package org.xbill.DNS;

public class MDRecord extends SingleNameBase {
    private static final long serialVersionUID = 5268878603762942202L;

    MDRecord() {
    }

    public MDRecord(Name name, int i10, long j10, Name name2) {
        super(name, 3, i10, j10, name2, "mail agent");
    }

    public Name getAdditionalName() {
        return getSingleName();
    }

    public Name getMailAgent() {
        return getSingleName();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new MDRecord();
    }
}
