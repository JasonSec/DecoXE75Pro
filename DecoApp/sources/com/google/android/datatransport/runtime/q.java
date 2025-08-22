package com.google.android.datatransport.runtime;

import com.google.android.datatransport.c;
import com.google.android.datatransport.d;
import com.google.android.datatransport.f;
import com.google.android.datatransport.runtime.c;
import com.google.auto.value.AutoValue;

@AutoValue
abstract class q {

    @AutoValue.Builder
    public static abstract class a {
        public abstract q a();

        /* access modifiers changed from: package-private */
        public abstract a b(c cVar);

        /* access modifiers changed from: package-private */
        public abstract a c(d<?> dVar);

        public <T> a d(d<T> dVar, c cVar, f<T, byte[]> fVar) {
            c(dVar);
            b(cVar);
            e(fVar);
            return this;
        }

        /* access modifiers changed from: package-private */
        public abstract a e(f<?, byte[]> fVar);

        public abstract a f(r rVar);

        public abstract a g(String str);
    }

    q() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract com.google.android.datatransport.c b();

    /* access modifiers changed from: package-private */
    public abstract d<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    /* access modifiers changed from: package-private */
    public abstract f<?, byte[]> e();

    public abstract r f();

    public abstract String g();
}
