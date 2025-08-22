package com.tplink.apps.design.view.flow;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.d;

public class c<T, R extends d> {

    /* renamed from: c  reason: collision with root package name */
    public static final String f29618c = "EXTRA_FLOW_CONTEXT";

    /* renamed from: a  reason: collision with root package name */
    private final T f29619a;

    /* renamed from: b  reason: collision with root package name */
    private final R f29620b;

    public static final class b<T, R extends d> {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public T f29621a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public R f29622b;

        public b(c<T, R> cVar) {
            this.f29621a = cVar.b();
            this.f29622b = cVar.a();
        }

        public c<T, R> c() {
            return new c<>(this);
        }

        public b<T, R> d(R r10) {
            this.f29622b = r10;
            return this;
        }

        public b<T, R> e(T t10) {
            this.f29621a = t10;
            return this;
        }
    }

    public c() {
        this.f29619a = null;
        this.f29620b = null;
    }

    private c(b<T, R> bVar) {
        this.f29619a = bVar.f29621a;
        this.f29620b = bVar.f29622b;
    }

    public c(T t10, R r10) {
        this.f29619a = t10;
        this.f29620b = r10;
    }

    @Nullable
    public R a() {
        return this.f29620b;
    }

    @NonNull
    public T b() {
        return this.f29619a;
    }
}
