package org.greenrobot.greendao.test;

import junit.framework.TestCase;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.d;

public abstract class c<D extends a<T, Long>, T> extends d<D, T, Long> {
    public c(Class<D> cls) {
        super(cls);
    }

    /* access modifiers changed from: protected */
    /* renamed from: J */
    public Long m() {
        return Long.valueOf(this.f102850a.nextLong());
    }

    public void K() {
        StringBuilder sb2;
        if (this.f102844h.d()) {
            Object k10 = k(null);
            if (k10 != null) {
                Object k11 = k(null);
                this.f102843g.insert(k10);
                this.f102843g.insert(k11);
                Long l10 = (Long) this.f102844h.b(k10);
                TestCase.assertNotNull(l10);
                Long l11 = (Long) this.f102844h.b(k11);
                TestCase.assertNotNull(l11);
                TestCase.assertFalse(l10.equals(l11));
                TestCase.assertNotNull(this.f102843g.load(l10));
                TestCase.assertNotNull(this.f102843g.load(l11));
                return;
            }
            sb2 = new StringBuilder();
            sb2.append("Skipping testAssignPk for ");
            sb2.append(this.f102842f);
            sb2.append(" (createEntity returned null for null key)");
        } else {
            sb2 = new StringBuilder();
            sb2.append("Skipping testAssignPk for not updateable ");
            sb2.append(this.f102842f);
        }
        d.a(sb2.toString());
    }
}
