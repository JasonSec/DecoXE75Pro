package com.google.android.datatransport.runtime;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.c;
import com.google.android.datatransport.h;
import com.google.android.datatransport.i;
import com.google.android.datatransport.runtime.scheduling.e;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.r;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.v;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import com.google.android.datatransport.runtime.time.a;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class w implements v {

    /* renamed from: e  reason: collision with root package name */
    private static volatile x f21442e;

    /* renamed from: a  reason: collision with root package name */
    private final a f21443a;

    /* renamed from: b  reason: collision with root package name */
    private final a f21444b;

    /* renamed from: c  reason: collision with root package name */
    private final e f21445c;

    /* renamed from: d  reason: collision with root package name */
    private final r f21446d;

    @Inject
    w(@WallTime a aVar, @Monotonic a aVar2, e eVar, r rVar, v vVar) {
        this.f21443a = aVar;
        this.f21444b = aVar2;
        this.f21445c = eVar;
        this.f21446d = rVar;
        vVar.c();
    }

    private j b(q qVar) {
        return j.a().i(this.f21443a.a()).k(this.f21444b.a()).j(qVar.g()).h(new i(qVar.b(), qVar.d())).g(qVar.c().a()).d();
    }

    public static w c() {
        x xVar = f21442e;
        if (xVar != null) {
            return xVar.c();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<c> d(g gVar) {
        return gVar instanceof h ? Collections.unmodifiableSet(((h) gVar).a()) : Collections.singleton(c.b("proto"));
    }

    public static void f(Context context) {
        if (f21442e == null) {
            synchronized (w.class) {
                if (f21442e == null) {
                    f21442e = f.e().a(context).c();
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    @VisibleForTesting
    static void i(x xVar, Callable<Void> callable) throws Throwable {
        x xVar2;
        synchronized (w.class) {
            xVar2 = f21442e;
            f21442e = xVar;
        }
        try {
            callable.call();
            synchronized (w.class) {
                f21442e = xVar2;
            }
        } catch (Throwable th2) {
            synchronized (w.class) {
                f21442e = xVar2;
                throw th2;
            }
        }
    }

    public void a(q qVar, i iVar) {
        this.f21445c.a(qVar.f().f(qVar.c().c()), b(qVar), iVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public r e() {
        return this.f21446d;
    }

    public h g(g gVar) {
        return new s(d(gVar), r.a().b(gVar.getName()).c(gVar.getExtras()).a(), this);
    }

    @Deprecated
    public h h(String str) {
        return new s(d((g) null), r.a().b(str).a(), this);
    }
}
