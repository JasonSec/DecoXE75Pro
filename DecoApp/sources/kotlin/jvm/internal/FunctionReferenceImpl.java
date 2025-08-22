package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.d;
import kotlin.reflect.h;

public class FunctionReferenceImpl extends FunctionReference {
    @SinceKotlin(version = "1.4")
    public FunctionReferenceImpl(int i10, Class cls, String str, String str2, int i11) {
        super(i10, CallableReference.NO_RECEIVER, cls, str, str2, i11);
    }

    @SinceKotlin(version = "1.4")
    public FunctionReferenceImpl(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(i10, obj, cls, str, str2, i11);
    }

    public FunctionReferenceImpl(int i10, h hVar, String str, String str2) {
        super(i10, CallableReference.NO_RECEIVER, ((r) hVar).p(), str, str2, (hVar instanceof d) ^ true ? 1 : 0);
    }
}
