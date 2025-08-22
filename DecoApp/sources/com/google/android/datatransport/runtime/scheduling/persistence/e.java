package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.a;
import com.google.auto.value.AutoValue;

@AutoValue
abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private static final long f21350a = 10485760;

    /* renamed from: b  reason: collision with root package name */
    private static final int f21351b = 200;

    /* renamed from: c  reason: collision with root package name */
    private static final int f21352c = 10000;

    /* renamed from: d  reason: collision with root package name */
    private static final long f21353d = 604800000;

    /* renamed from: e  reason: collision with root package name */
    private static final int f21354e = 81920;

    /* renamed from: f  reason: collision with root package name */
    static final e f21355f = a().f(f21350a).d(200).b(10000).c(f21353d).e(f21354e).a();

    @AutoValue.Builder
    static abstract class a {
        a() {
        }

        /* access modifiers changed from: package-private */
        public abstract e a();

        /* access modifiers changed from: package-private */
        public abstract a b(int i10);

        /* access modifiers changed from: package-private */
        public abstract a c(long j10);

        /* access modifiers changed from: package-private */
        public abstract a d(int i10);

        /* access modifiers changed from: package-private */
        public abstract a e(int i10);

        /* access modifiers changed from: package-private */
        public abstract a f(long j10);
    }

    e() {
    }

    static a a() {
        return new a.b();
    }

    /* access modifiers changed from: package-private */
    public abstract int b();

    /* access modifiers changed from: package-private */
    public abstract long c();

    /* access modifiers changed from: package-private */
    public abstract int d();

    /* access modifiers changed from: package-private */
    public abstract int e();

    /* access modifiers changed from: package-private */
    public abstract long f();

    /* access modifiers changed from: package-private */
    public a g() {
        return a().f(f()).d(d()).b(b()).c(c()).e(e());
    }
}
