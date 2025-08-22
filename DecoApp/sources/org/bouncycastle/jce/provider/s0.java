package org.bouncycastle.jce.provider;

import com.alibaba.android.arouter.utils.b;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import org.bouncycastle.jce.i;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.q;
import org.bouncycastle.x509.m;
import org.bouncycastle.x509.s;
import org.bouncycastle.x509.t;
import org.bouncycastle.x509.util.a;

public class s0 extends t {

    /* renamed from: a  reason: collision with root package name */
    private a f99758a;

    public Collection a(q qVar) throws StoreException {
        Collection collection;
        if (!(qVar instanceof m)) {
            return Collections.EMPTY_SET;
        }
        m mVar = (m) qVar;
        HashSet hashSet = new HashSet();
        if (mVar.g()) {
            collection = this.f99758a.u(mVar);
        } else {
            hashSet.addAll(this.f99758a.u(mVar));
            hashSet.addAll(this.f99758a.l(mVar));
            hashSet.addAll(this.f99758a.n(mVar));
            hashSet.addAll(this.f99758a.p(mVar));
            collection = this.f99758a.s(mVar);
        }
        hashSet.addAll(collection);
        return hashSet;
    }

    public void b(s sVar) {
        if (sVar instanceof i) {
            this.f99758a = new a((i) sVar);
            return;
        }
        throw new IllegalArgumentException("Initialization parameters must be an instance of " + i.class.getName() + b.f17338h);
    }
}
