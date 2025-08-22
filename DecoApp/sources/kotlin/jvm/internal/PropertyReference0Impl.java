package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.d;
import kotlin.reflect.h;

public class PropertyReference0Impl extends PropertyReference0 {
    @SinceKotlin(version = "1.4")
    public PropertyReference0Impl(Class cls, String str, String str2, int i10) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i10);
    }

    @SinceKotlin(version = "1.4")
    public PropertyReference0Impl(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    public PropertyReference0Impl(h hVar, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((r) hVar).p(), str, str2, (hVar instanceof d) ^ true ? 1 : 0);
    }

    public Object get() {
        return getGetter().call(new Object[0]);
    }
}
