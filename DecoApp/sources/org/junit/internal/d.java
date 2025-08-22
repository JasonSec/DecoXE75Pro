package org.junit.internal;

import org.junit.a;

public class d extends b {

    /* renamed from: a  reason: collision with root package name */
    public Object f103289a;

    public d(double d10) {
        this.f103289a = Double.valueOf(d10);
    }

    public d(float f10) {
        this.f103289a = Float.valueOf(f10);
    }

    /* access modifiers changed from: protected */
    public void c(Object obj, Object obj2) {
        if (obj instanceof Double) {
            a.t(((Double) obj).doubleValue(), ((Double) obj2).doubleValue(), ((Double) this.f103289a).doubleValue());
        } else {
            a.u(((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Float) this.f103289a).floatValue());
        }
    }
}
