package org.bouncycastle.jce.provider;

import com.alibaba.android.arouter.utils.b;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import org.bouncycastle.jce.i;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.util.q;
import org.bouncycastle.x509.n;
import org.bouncycastle.x509.o;
import org.bouncycastle.x509.p;
import org.bouncycastle.x509.s;
import org.bouncycastle.x509.t;
import org.bouncycastle.x509.util.a;

public class u0 extends t {

    /* renamed from: a  reason: collision with root package name */
    private a f99764a;

    private Collection c(o oVar) throws StoreException {
        HashSet hashSet = new HashSet();
        n nVar = new n();
        nVar.f(oVar);
        nVar.g(new o());
        HashSet<p> hashSet2 = new HashSet<>(this.f99764a.t(nVar));
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for (p pVar : hashSet2) {
            if (pVar.b() != null) {
                hashSet3.add(pVar.b());
            }
            if (pVar.c() != null) {
                hashSet4.add(pVar.c());
            }
        }
        hashSet.addAll(hashSet3);
        hashSet.addAll(hashSet4);
        return hashSet;
    }

    public Collection a(q qVar) throws StoreException {
        Collection x10;
        if (!(qVar instanceof o)) {
            return Collections.EMPTY_SET;
        }
        o oVar = (o) qVar;
        HashSet hashSet = new HashSet();
        if (oVar.getBasicConstraints() <= 0) {
            if (oVar.getBasicConstraints() == -2) {
                x10 = this.f99764a.x(oVar);
                hashSet.addAll(x10);
                return hashSet;
            }
            hashSet.addAll(this.f99764a.x(oVar));
        }
        hashSet.addAll(this.f99764a.q(oVar));
        x10 = c(oVar);
        hashSet.addAll(x10);
        return hashSet;
    }

    public void b(s sVar) {
        if (sVar instanceof i) {
            this.f99764a = new a((i) sVar);
            return;
        }
        throw new IllegalArgumentException("Initialization parameters must be an instance of " + i.class.getName() + b.f17338h);
    }
}
