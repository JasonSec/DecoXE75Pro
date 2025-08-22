package org.bouncycastle.jce.provider;

import com.alibaba.android.arouter.utils.b;
import java.util.Collection;
import org.bouncycastle.util.e;
import org.bouncycastle.util.q;
import org.bouncycastle.x509.s;
import org.bouncycastle.x509.t;

public class q0 extends t {

    /* renamed from: a  reason: collision with root package name */
    private e f99751a;

    public Collection a(q qVar) {
        return this.f99751a.b(qVar);
    }

    public void b(s sVar) {
        if (sVar instanceof org.bouncycastle.x509.q) {
            this.f99751a = new e(((org.bouncycastle.x509.q) sVar).a());
            return;
        }
        throw new IllegalArgumentException("Initialization parameters must be an instance of " + org.bouncycastle.x509.q.class.getName() + b.f17338h);
    }
}
