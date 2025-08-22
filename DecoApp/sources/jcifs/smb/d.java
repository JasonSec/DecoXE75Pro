package jcifs.smb;

import java.net.MalformedURLException;
import tl.a0;
import tl.e;
import tl.r;

class d extends k {
    public d(a0 a0Var, e<j> eVar, r rVar) {
        super(a0Var, eVar, rVar);
    }

    /* access modifiers changed from: protected */
    public a0 a(j jVar) throws MalformedURLException {
        return new c0(e(), jVar.getName(), true, 1, jVar.d(), jVar.v(), jVar.S(), jVar.Q(), jVar.length());
    }
}
