package com.tplink.tdp.codec;

import pe.g;
import pe.i;
import pe.j;

public class a<T extends i> extends b<T> {
    public a(Class<T> cls, String str) {
        super(cls, str);
    }

    /* access modifiers changed from: protected */
    public j buildMagicConfig() {
        return null;
    }

    public byte[] encode(g<T> gVar) {
        return new d(this.requestData, buildMagicConfig()).a();
    }
}
