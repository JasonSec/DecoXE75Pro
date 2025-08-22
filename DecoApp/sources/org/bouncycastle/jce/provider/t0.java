package org.bouncycastle.jce.provider;

import com.alibaba.android.arouter.utils.b;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import org.bouncycastle.jce.i;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.q;
import org.bouncycastle.x509.n;
import org.bouncycastle.x509.s;
import org.bouncycastle.x509.t;
import org.bouncycastle.x509.util.a;

public class t0 extends t {

    /* renamed from: a  reason: collision with root package name */
    private a f99761a;

    public Collection a(q qVar) throws StoreException {
        if (!(qVar instanceof n)) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f99761a.t((n) qVar));
        return hashSet;
    }

    public void b(s sVar) {
        if (sVar instanceof i) {
            this.f99761a = new a((i) sVar);
            return;
        }
        throw new IllegalArgumentException("Initialization parameters must be an instance of " + i.class.getName() + b.f17338h);
    }
}
