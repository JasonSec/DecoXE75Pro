package retrofit2.adapter.rxjava2;

import io.reactivex.h0;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import retrofit2.c;

final class f<R> implements c<R, Object> {

    /* renamed from: a  reason: collision with root package name */
    private final Type f103692a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final h0 f103693b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f103694c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f103695d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f103696e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f103697f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f103698g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f103699h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f103700i;

    f(Type type, @Nullable h0 h0Var, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.f103692a = type;
        this.f103693b = h0Var;
        this.f103694c = z10;
        this.f103695d = z11;
        this.f103696e = z12;
        this.f103697f = z13;
        this.f103698g = z14;
        this.f103699h = z15;
        this.f103700i = z16;
    }

    public Type a() {
        return this.f103692a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0037  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(retrofit2.b<R> r2) {
        /*
            r1 = this;
            boolean r0 = r1.f103694c
            if (r0 == 0) goto L_0x000a
            retrofit2.adapter.rxjava2.b r0 = new retrofit2.adapter.rxjava2.b
            r0.<init>(r2)
            goto L_0x000f
        L_0x000a:
            retrofit2.adapter.rxjava2.c r0 = new retrofit2.adapter.rxjava2.c
            r0.<init>(r2)
        L_0x000f:
            boolean r2 = r1.f103695d
            if (r2 == 0) goto L_0x001a
            retrofit2.adapter.rxjava2.e r2 = new retrofit2.adapter.rxjava2.e
            r2.<init>(r0)
        L_0x0018:
            r0 = r2
            goto L_0x0024
        L_0x001a:
            boolean r2 = r1.f103696e
            if (r2 == 0) goto L_0x0024
            retrofit2.adapter.rxjava2.a r2 = new retrofit2.adapter.rxjava2.a
            r2.<init>(r0)
            goto L_0x0018
        L_0x0024:
            io.reactivex.h0 r2 = r1.f103693b
            if (r2 == 0) goto L_0x002c
            io.reactivex.z r0 = r0.subscribeOn(r2)
        L_0x002c:
            boolean r2 = r1.f103697f
            if (r2 == 0) goto L_0x0037
            io.reactivex.BackpressureStrategy r2 = io.reactivex.BackpressureStrategy.LATEST
            io.reactivex.j r2 = r0.toFlowable(r2)
            return r2
        L_0x0037:
            boolean r2 = r1.f103698g
            if (r2 == 0) goto L_0x0040
            io.reactivex.i0 r2 = r0.singleOrError()
            return r2
        L_0x0040:
            boolean r2 = r1.f103699h
            if (r2 == 0) goto L_0x0049
            io.reactivex.q r2 = r0.singleElement()
            return r2
        L_0x0049:
            boolean r2 = r1.f103700i
            if (r2 == 0) goto L_0x0052
            io.reactivex.a r2 = r0.ignoreElements()
            return r2
        L_0x0052:
            io.reactivex.z r2 = io.reactivex.plugins.a.R(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.adapter.rxjava2.f.b(retrofit2.b):java.lang.Object");
    }
}
