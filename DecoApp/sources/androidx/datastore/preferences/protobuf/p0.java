package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.x0;
import androidx.datastore.preferences.protobuf.x0.c;
import java.io.IOException;
import java.util.Map;

abstract class p0<T extends x0.c<T>> {
    p0() {
    }

    /* access modifiers changed from: package-private */
    public abstract int a(Map.Entry<?, ?> entry);

    /* access modifiers changed from: package-private */
    public abstract Object b(o0 o0Var, y1 y1Var, int i10);

    /* access modifiers changed from: package-private */
    public abstract x0<T> c(Object obj);

    /* access modifiers changed from: package-private */
    public abstract x0<T> d(Object obj);

    /* access modifiers changed from: package-private */
    public abstract boolean e(y1 y1Var);

    /* access modifiers changed from: package-private */
    public abstract void f(Object obj);

    /* access modifiers changed from: package-private */
    public abstract <UT, UB> UB g(v2 v2Var, Object obj, o0 o0Var, x0<T> x0Var, UB ub2, u3<UT, UB> u3Var) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract void h(v2 v2Var, Object obj, o0 o0Var, x0<T> x0Var) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract void i(ByteString byteString, Object obj, o0 o0Var, x0<T> x0Var) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract void j(Writer writer, Map.Entry<?, ?> entry) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract void k(Object obj, x0<T> x0Var);
}
