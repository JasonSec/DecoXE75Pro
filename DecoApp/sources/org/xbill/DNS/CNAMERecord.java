package org.xbill.DNS;

public class CNAMERecord extends SingleCompressedNameBase {
    private static final long serialVersionUID = -4020373886892538580L;

    CNAMERecord() {
    }

    public CNAMERecord(Name name, int i10, long j10, Name name2) {
        super(name, 5, i10, j10, name2, "alias");
    }

    public Name getAlias() {
        return getSingleName();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new CNAMERecord();
    }

    public Name getTarget() {
        return getSingleName();
    }
}
