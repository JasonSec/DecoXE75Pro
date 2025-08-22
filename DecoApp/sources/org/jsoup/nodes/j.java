package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;
import org.jsoup.helper.c;

abstract class j extends k {

    /* renamed from: e  reason: collision with root package name */
    private static final List<k> f103033e = Collections.emptyList();

    /* renamed from: d  reason: collision with root package name */
    Object f103034d;

    j() {
    }

    private void m0() {
        if (!B()) {
            Object obj = this.f103034d;
            b bVar = new b();
            this.f103034d = bVar;
            if (obj != null) {
                bVar.T(H(), (String) obj);
            }
        }
    }

    public boolean A(String str) {
        m0();
        return super.A(str);
    }

    /* access modifiers changed from: protected */
    public final boolean B() {
        return this.f103034d instanceof b;
    }

    public k T(String str) {
        m0();
        return super.T(str);
    }

    public String a(String str) {
        m0();
        return super.a(str);
    }

    public String h(String str) {
        c.j(str);
        return !B() ? str.equals(H()) ? (String) this.f103034d : "" : super.h(str);
    }

    public k i(String str, String str2) {
        if (B() || !str.equals(H())) {
            m0();
            super.i(str, str2);
        } else {
            this.f103034d = str2;
        }
        return this;
    }

    public final b j() {
        m0();
        return (b) this.f103034d;
    }

    public String k() {
        return C() ? O().k() : "";
    }

    /* access modifiers changed from: package-private */
    public String k0() {
        return h(H());
    }

    /* access modifiers changed from: package-private */
    public void l0(String str) {
        i(H(), str);
    }

    public int p() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public void w(String str) {
    }

    /* access modifiers changed from: protected */
    public List<k> x() {
        return f103033e;
    }
}
