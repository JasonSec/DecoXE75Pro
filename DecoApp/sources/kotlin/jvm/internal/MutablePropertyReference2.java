package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.c;
import kotlin.reflect.m;
import kotlin.reflect.q;

public abstract class MutablePropertyReference2 extends MutablePropertyReference implements m {
    public MutablePropertyReference2() {
    }

    @SinceKotlin(version = "1.4")
    public MutablePropertyReference2(Class cls, String str, String str2, int i10) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i10);
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.l(this);
    }

    @SinceKotlin(version = "1.1")
    public Object getDelegate(Object obj, Object obj2) {
        return ((m) getReflected()).getDelegate(obj, obj2);
    }

    public q.a getGetter() {
        return ((m) getReflected()).getGetter();
    }

    public m.a getSetter() {
        return ((m) getReflected()).getSetter();
    }

    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }
}
