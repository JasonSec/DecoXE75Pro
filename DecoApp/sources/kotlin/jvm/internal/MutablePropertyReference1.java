package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.c;
import kotlin.reflect.l;
import kotlin.reflect.p;

public abstract class MutablePropertyReference1 extends MutablePropertyReference implements l {
    public MutablePropertyReference1() {
    }

    @SinceKotlin(version = "1.1")
    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    @SinceKotlin(version = "1.4")
    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.k(this);
    }

    @SinceKotlin(version = "1.1")
    public Object getDelegate(Object obj) {
        return ((l) getReflected()).getDelegate(obj);
    }

    public p.a getGetter() {
        return ((l) getReflected()).getGetter();
    }

    public l.a getSetter() {
        return ((l) getReflected()).getSetter();
    }

    public Object invoke(Object obj) {
        return get(obj);
    }
}
