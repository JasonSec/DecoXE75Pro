package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.c;
import kotlin.reflect.q;

public abstract class PropertyReference2 extends PropertyReference implements q {
    public PropertyReference2() {
    }

    @SinceKotlin(version = "1.4")
    public PropertyReference2(Class cls, String str, String str2, int i10) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i10);
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.v(this);
    }

    @SinceKotlin(version = "1.1")
    public Object getDelegate(Object obj, Object obj2) {
        return ((q) getReflected()).getDelegate(obj, obj2);
    }

    public q.a getGetter() {
        return ((q) getReflected()).getGetter();
    }

    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }
}
