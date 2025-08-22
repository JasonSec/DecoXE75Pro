package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.manager.c;
import com.bumptech.glide.manager.d;
import com.bumptech.glide.manager.m;
import com.bumptech.glide.manager.s;
import com.bumptech.glide.manager.t;
import com.bumptech.glide.manager.v;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.h;
import com.bumptech.glide.request.target.f;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.util.n;
import java.io.File;
import java.net.URL;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class l implements ComponentCallbacks2, m, h<k<Drawable>> {

    /* renamed from: l  reason: collision with root package name */
    private static final h f18603l = ((h) h.c1(Bitmap.class).o0());

    /* renamed from: m  reason: collision with root package name */
    private static final h f18604m = ((h) h.c1(com.bumptech.glide.load.resource.gif.c.class).o0());

    /* renamed from: n  reason: collision with root package name */
    private static final h f18605n = ((h) ((h) h.d1(com.bumptech.glide.load.engine.h.f18949c).D0(Priority.LOW)).M0(true));

    /* renamed from: a  reason: collision with root package name */
    protected final c f18606a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f18607b;

    /* renamed from: c  reason: collision with root package name */
    final com.bumptech.glide.manager.l f18608c;
    @GuardedBy("this")

    /* renamed from: d  reason: collision with root package name */
    private final t f18609d;
    @GuardedBy("this")

    /* renamed from: e  reason: collision with root package name */
    private final s f18610e;
    @GuardedBy("this")

    /* renamed from: f  reason: collision with root package name */
    private final v f18611f;

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f18612g;

    /* renamed from: h  reason: collision with root package name */
    private final com.bumptech.glide.manager.c f18613h;

    /* renamed from: i  reason: collision with root package name */
    private final CopyOnWriteArrayList<g<Object>> f18614i;
    @GuardedBy("this")

    /* renamed from: j  reason: collision with root package name */
    private h f18615j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f18616k;

    class a implements Runnable {
        a() {
        }

        public void run() {
            l lVar = l.this;
            lVar.f18608c.c(lVar);
        }
    }

    private static class b extends f<View, Object> {
        b(@NonNull View view) {
            super(view);
        }

        /* access modifiers changed from: protected */
        public void g(@Nullable Drawable drawable) {
        }

        public void k(@NonNull Object obj, @Nullable com.bumptech.glide.request.transition.f<? super Object> fVar) {
        }

        public void n(@Nullable Drawable drawable) {
        }
    }

    private class c implements c.a {
        @GuardedBy("RequestManager.this")

        /* renamed from: a  reason: collision with root package name */
        private final t f18618a;

        c(@NonNull t tVar) {
            this.f18618a = tVar;
        }

        public void a(boolean z10) {
            if (z10) {
                synchronized (l.this) {
                    this.f18618a.g();
                }
            }
        }
    }

    public l(@NonNull c cVar, @NonNull com.bumptech.glide.manager.l lVar, @NonNull s sVar, @NonNull Context context) {
        this(cVar, lVar, sVar, new t(), cVar.i(), context);
    }

    l(c cVar, com.bumptech.glide.manager.l lVar, s sVar, t tVar, d dVar, Context context) {
        this.f18611f = new v();
        a aVar = new a();
        this.f18612g = aVar;
        this.f18606a = cVar;
        this.f18608c = lVar;
        this.f18610e = sVar;
        this.f18609d = tVar;
        this.f18607b = context;
        com.bumptech.glide.manager.c a10 = dVar.a(context.getApplicationContext(), new c(tVar));
        this.f18613h = a10;
        cVar.v(this);
        if (n.t()) {
            n.x(aVar);
        } else {
            lVar.c(this);
        }
        lVar.c(a10);
        this.f18614i = new CopyOnWriteArrayList<>(cVar.k().c());
        X(cVar.k().d());
    }

    private void a0(@NonNull p<?> pVar) {
        boolean Z = Z(pVar);
        e i10 = pVar.i();
        if (!Z && !this.f18606a.w(pVar) && i10 != null) {
            pVar.m((e) null);
            i10.clear();
        }
    }

    private synchronized void b0(@NonNull h hVar) {
        this.f18615j = (h) this.f18615j.a(hVar);
    }

    @CheckResult
    @NonNull
    public k<File> A(@Nullable Object obj) {
        return B().o(obj);
    }

    @CheckResult
    @NonNull
    public k<File> B() {
        return t(File.class).a(f18605n);
    }

    /* access modifiers changed from: package-private */
    public List<g<Object>> C() {
        return this.f18614i;
    }

    /* access modifiers changed from: package-private */
    public synchronized h D() {
        return this.f18615j;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public <T> m<?, T> E(Class<T> cls) {
        return this.f18606a.k().e(cls);
    }

    public synchronized boolean F() {
        return this.f18609d.d();
    }

    @CheckResult
    @NonNull
    /* renamed from: G */
    public k<Drawable> l(@Nullable Bitmap bitmap) {
        return v().l(bitmap);
    }

    @CheckResult
    @NonNull
    /* renamed from: H */
    public k<Drawable> g(@Nullable Drawable drawable) {
        return v().g(drawable);
    }

    @CheckResult
    @NonNull
    /* renamed from: I */
    public k<Drawable> d(@Nullable Uri uri) {
        return v().d(uri);
    }

    @CheckResult
    @NonNull
    /* renamed from: J */
    public k<Drawable> f(@Nullable File file) {
        return v().f(file);
    }

    @CheckResult
    @NonNull
    /* renamed from: K */
    public k<Drawable> p(@RawRes @DrawableRes @Nullable Integer num) {
        return v().p(num);
    }

    @CheckResult
    @NonNull
    /* renamed from: L */
    public k<Drawable> o(@Nullable Object obj) {
        return v().o(obj);
    }

    @CheckResult
    @NonNull
    /* renamed from: M */
    public k<Drawable> r(@Nullable String str) {
        return v().r(str);
    }

    @CheckResult
    @Deprecated
    /* renamed from: N */
    public k<Drawable> b(@Nullable URL url) {
        return v().b(url);
    }

    @CheckResult
    @NonNull
    /* renamed from: O */
    public k<Drawable> e(@Nullable byte[] bArr) {
        return v().e(bArr);
    }

    public synchronized void P() {
        this.f18609d.e();
    }

    public synchronized void Q() {
        P();
        for (l P : this.f18610e.a()) {
            P.P();
        }
    }

    public synchronized void R() {
        this.f18609d.f();
    }

    public synchronized void S() {
        R();
        for (l R : this.f18610e.a()) {
            R.R();
        }
    }

    public synchronized void T() {
        this.f18609d.h();
    }

    public synchronized void U() {
        n.b();
        T();
        for (l T : this.f18610e.a()) {
            T.T();
        }
    }

    @NonNull
    public synchronized l V(@NonNull h hVar) {
        X(hVar);
        return this;
    }

    public void W(boolean z10) {
        this.f18616k = z10;
    }

    /* access modifiers changed from: protected */
    public synchronized void X(@NonNull h hVar) {
        this.f18615j = (h) ((h) hVar.clone()).h();
    }

    /* access modifiers changed from: package-private */
    public synchronized void Y(@NonNull p<?> pVar, @NonNull e eVar) {
        this.f18611f.d(pVar);
        this.f18609d.i(eVar);
    }

    /* access modifiers changed from: package-private */
    public synchronized boolean Z(@NonNull p<?> pVar) {
        e i10 = pVar.i();
        if (i10 == null) {
            return true;
        }
        if (!this.f18609d.b(i10)) {
            return false;
        }
        this.f18611f.e(pVar);
        pVar.m((e) null);
        return true;
    }

    public l c(g<Object> gVar) {
        this.f18614i.add(gVar);
        return this;
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public synchronized void onDestroy() {
        this.f18611f.onDestroy();
        for (p<?> z10 : this.f18611f.c()) {
            z(z10);
        }
        this.f18611f.b();
        this.f18609d.c();
        this.f18608c.b(this);
        this.f18608c.b(this.f18613h);
        n.y(this.f18612g);
        this.f18606a.B(this);
    }

    public void onLowMemory() {
    }

    public synchronized void onStart() {
        T();
        this.f18611f.onStart();
    }

    public synchronized void onStop() {
        R();
        this.f18611f.onStop();
    }

    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.f18616k) {
            Q();
        }
    }

    @NonNull
    public synchronized l s(@NonNull h hVar) {
        b0(hVar);
        return this;
    }

    @CheckResult
    @NonNull
    public <ResourceType> k<ResourceType> t(@NonNull Class<ResourceType> cls) {
        return new k<>(this.f18606a, this, cls, this.f18607b);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f18609d + ", treeNode=" + this.f18610e + "}";
    }

    @CheckResult
    @NonNull
    public k<Bitmap> u() {
        return t(Bitmap.class).a(f18603l);
    }

    @CheckResult
    @NonNull
    public k<Drawable> v() {
        return t(Drawable.class);
    }

    @CheckResult
    @NonNull
    public k<File> w() {
        return t(File.class).a(h.z1(true));
    }

    @CheckResult
    @NonNull
    public k<com.bumptech.glide.load.resource.gif.c> x() {
        return t(com.bumptech.glide.load.resource.gif.c.class).a(f18604m);
    }

    public void y(@NonNull View view) {
        z(new b(view));
    }

    public void z(@Nullable p<?> pVar) {
        if (pVar != null) {
            a0(pVar);
        }
    }
}
