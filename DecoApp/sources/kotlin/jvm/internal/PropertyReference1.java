package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.c;
import kotlin.reflect.p;

public abstract class PropertyReference1 extends PropertyReference implements p {
    public PropertyReference1() {
    }

    @SinceKotlin(version = "1.1")
    public PropertyReference1(Object obj) {
        super(obj);
    }

    @SinceKotlin(version = "1.4")
    public PropertyReference1(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.u(this);
    }

    @SinceKotlin(version = "1.1")
    public Object getDelegate(Object obj) {
        return ((p) getReflected()).getDelegate(obj);
    }

    public p.a getGetter() {
        return ((p) getReflected()).getGetter();
    }

    public Object invoke(Object obj) {
        return get(obj);
    }
}
