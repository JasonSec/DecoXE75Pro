package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.c;
import kotlin.reflect.o;

public abstract class PropertyReference0 extends PropertyReference implements o {
    public PropertyReference0() {
    }

    @SinceKotlin(version = "1.1")
    public PropertyReference0(Object obj) {
        super(obj);
    }

    @SinceKotlin(version = "1.4")
    public PropertyReference0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.t(this);
    }

    @SinceKotlin(version = "1.1")
    public Object getDelegate() {
        return ((o) getReflected()).getDelegate();
    }

    public o.a getGetter() {
        return ((o) getReflected()).getGetter();
    }

    public Object invoke() {
        return get();
    }
}
