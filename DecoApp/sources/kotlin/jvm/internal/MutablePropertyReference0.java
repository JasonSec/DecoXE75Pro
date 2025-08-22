package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.c;
import kotlin.reflect.k;
import kotlin.reflect.o;

public abstract class MutablePropertyReference0 extends MutablePropertyReference implements k {
    public MutablePropertyReference0() {
    }

    @SinceKotlin(version = "1.1")
    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    @SinceKotlin(version = "1.4")
    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.j(this);
    }

    @SinceKotlin(version = "1.1")
    public Object getDelegate() {
        return ((k) getReflected()).getDelegate();
    }

    public o.a getGetter() {
        return ((k) getReflected()).getGetter();
    }

    public k.a getSetter() {
        return ((k) getReflected()).getSetter();
    }

    public Object invoke() {
        return get();
    }
}
