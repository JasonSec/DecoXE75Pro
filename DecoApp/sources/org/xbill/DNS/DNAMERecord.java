package org.xbill.DNS;

public class DNAMERecord extends SingleNameBase {
    private static final long serialVersionUID = 2670767677200844154L;

    DNAMERecord() {
    }

    public DNAMERecord(Name name, int i10, long j10, Name name2) {
        super(name, 39, i10, j10, name2, "alias");
    }

    public Name getAlias() {
        return getSingleName();
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new DNAMERecord();
    }

    public Name getTarget() {
        return getSingleName();
    }
}
