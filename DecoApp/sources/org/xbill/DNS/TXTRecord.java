package org.xbill.DNS;

import java.util.List;

public class TXTRecord extends TXTBase {
    private static final long serialVersionUID = -5780785764284221342L;

    TXTRecord() {
    }

    public TXTRecord(Name name, int i10, long j10, String str) {
        super(name, 16, i10, j10, str);
    }

    public TXTRecord(Name name, int i10, long j10, List list) {
        super(name, 16, i10, j10, list);
    }

    /* access modifiers changed from: package-private */
    public Record getObject() {
        return new TXTRecord();
    }

    public /* bridge */ /* synthetic */ List getStrings() {
        return super.getStrings();
    }
}
