package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.j;
import com.google.android.datatransport.runtime.backends.l;
import com.google.android.datatransport.runtime.dagger.internal.d;
import com.google.android.datatransport.runtime.dagger.internal.e;
import com.google.android.datatransport.runtime.dagger.internal.k;
import com.google.android.datatransport.runtime.scheduling.c;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.r;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.s;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.v;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.w;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.x;
import com.google.android.datatransport.runtime.scheduling.persistence.g;
import com.google.android.datatransport.runtime.scheduling.persistence.h;
import com.google.android.datatransport.runtime.scheduling.persistence.i;
import com.google.android.datatransport.runtime.scheduling.persistence.n0;
import com.google.android.datatransport.runtime.scheduling.persistence.o0;
import com.google.android.datatransport.runtime.scheduling.persistence.v0;
import com.google.android.datatransport.runtime.x;
import java.util.concurrent.Executor;

final class f extends x {

    /* renamed from: a  reason: collision with root package name */
    private sl.a<Executor> f21164a;

    /* renamed from: b  reason: collision with root package name */
    private sl.a<Context> f21165b;

    /* renamed from: c  reason: collision with root package name */
    private sl.a f21166c;

    /* renamed from: d  reason: collision with root package name */
    private sl.a f21167d;

    /* renamed from: e  reason: collision with root package name */
    private sl.a f21168e;

    /* renamed from: f  reason: collision with root package name */
    private sl.a<String> f21169f;

    /* renamed from: g  reason: collision with root package name */
    private sl.a<n0> f21170g;

    /* renamed from: h  reason: collision with root package name */
    private sl.a<SchedulerConfig> f21171h;

    /* renamed from: i  reason: collision with root package name */
    private sl.a<x> f21172i;

    /* renamed from: j  reason: collision with root package name */
    private sl.a<c> f21173j;

    /* renamed from: k  reason: collision with root package name */
    private sl.a<r> f21174k;

    /* renamed from: l  reason: collision with root package name */
    private sl.a<v> f21175l;

    /* renamed from: m  reason: collision with root package name */
    private sl.a<w> f21176m;

    private static final class b implements x.a {

        /* renamed from: a  reason: collision with root package name */
        private Context f21177a;

        private b() {
        }

        /* renamed from: b */
        public b a(Context context) {
            this.f21177a = (Context) k.b(context);
            return this;
        }

        public x c() {
            k.a(this.f21177a, Context.class);
            return new f(this.f21177a);
        }
    }

    private f(Context context) {
        g(context);
    }

    public static x.a e() {
        return new b();
    }

    private void g(Context context) {
        this.f21164a = d.b(l.a());
        e a10 = com.google.android.datatransport.runtime.dagger.internal.f.a(context);
        this.f21165b = a10;
        j a11 = j.a(a10, com.google.android.datatransport.runtime.time.d.a(), com.google.android.datatransport.runtime.time.e.a());
        this.f21166c = a11;
        this.f21167d = d.b(l.a(this.f21165b, a11));
        this.f21168e = v0.a(this.f21165b, g.a(), i.a());
        this.f21169f = d.b(h.a(this.f21165b));
        this.f21170g = d.b(o0.a(com.google.android.datatransport.runtime.time.d.a(), com.google.android.datatransport.runtime.time.e.a(), com.google.android.datatransport.runtime.scheduling.persistence.j.a(), this.f21168e, this.f21169f));
        com.google.android.datatransport.runtime.scheduling.g b10 = com.google.android.datatransport.runtime.scheduling.g.b(com.google.android.datatransport.runtime.time.d.a());
        this.f21171h = b10;
        com.google.android.datatransport.runtime.scheduling.i a12 = com.google.android.datatransport.runtime.scheduling.i.a(this.f21165b, this.f21170g, b10, com.google.android.datatransport.runtime.time.e.a());
        this.f21172i = a12;
        sl.a<Executor> aVar = this.f21164a;
        sl.a aVar2 = this.f21167d;
        sl.a<n0> aVar3 = this.f21170g;
        this.f21173j = com.google.android.datatransport.runtime.scheduling.d.a(aVar, aVar2, a12, aVar3, aVar3);
        sl.a<Context> aVar4 = this.f21165b;
        sl.a aVar5 = this.f21167d;
        sl.a<n0> aVar6 = this.f21170g;
        this.f21174k = s.a(aVar4, aVar5, aVar6, this.f21172i, this.f21164a, aVar6, com.google.android.datatransport.runtime.time.d.a(), com.google.android.datatransport.runtime.time.e.a(), this.f21170g);
        sl.a<Executor> aVar7 = this.f21164a;
        sl.a<n0> aVar8 = this.f21170g;
        this.f21175l = w.a(aVar7, aVar8, this.f21172i, aVar8);
        this.f21176m = d.b(y.a(com.google.android.datatransport.runtime.time.d.a(), com.google.android.datatransport.runtime.time.e.a(), this.f21173j, this.f21174k, this.f21175l));
    }

    /* access modifiers changed from: package-private */
    public com.google.android.datatransport.runtime.scheduling.persistence.d a() {
        return this.f21170g.get();
    }

    /* access modifiers changed from: package-private */
    public w c() {
        return this.f21176m.get();
    }
}
