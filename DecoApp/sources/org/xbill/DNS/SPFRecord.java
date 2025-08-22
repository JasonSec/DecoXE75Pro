package org.xbill.DNS;

import java.util.List;

public class SPFRecord extends TXTBase {
    private static final long serialVersionUID = -2100754352801658722L;

    SPFRecord() {
    }

    public SPFRecord(Name name, int i10, long j10, String str) {
        super(name, 99, i10, j10, str);
    }

    public SPFRecord(Name name, int i10, long j10, List list) {
        super(name, 99, i10, j10, list);
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new SPFRecord();
    }
}
