package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.m;
import androidx.core.util.f;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x;
import androidx.lifecycle.z0;
import androidx.loader.app.a;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

class b extends a {

    /* renamed from: c  reason: collision with root package name */
    static final String f12079c = "LoaderManager";

    /* renamed from: d  reason: collision with root package name */
    static boolean f12080d = false;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final x f12081a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final c f12082b;

    public static class a<D> extends f0<D> implements c.C0109c<D> {

        /* renamed from: m  reason: collision with root package name */
        private final int f12083m;
        @Nullable

        /* renamed from: n  reason: collision with root package name */
        private final Bundle f12084n;
        @NonNull

        /* renamed from: o  reason: collision with root package name */
        private final androidx.loader.content.c<D> f12085o;

        /* renamed from: p  reason: collision with root package name */
        private x f12086p;

        /* renamed from: q  reason: collision with root package name */
        private C0107b<D> f12087q;

        /* renamed from: r  reason: collision with root package name */
        private androidx.loader.content.c<D> f12088r;

        a(int i10, @Nullable Bundle bundle, @NonNull androidx.loader.content.c<D> cVar, @Nullable androidx.loader.content.c<D> cVar2) {
            this.f12083m = i10;
            this.f12084n = bundle;
            this.f12085o = cVar;
            this.f12088r = cVar2;
            cVar.u(i10, this);
        }

        public void a(@NonNull androidx.loader.content.c<D> cVar, @Nullable D d10) {
            if (b.f12080d) {
                Log.v(b.f12079c, "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                q(d10);
                return;
            }
            if (b.f12080d) {
                Log.w(b.f12079c, "onLoadComplete was incorrectly called on a background thread");
            }
            n(d10);
        }

        /* access modifiers changed from: protected */
        public void l() {
            if (b.f12080d) {
                Log.v(b.f12079c, "  Starting: " + this);
            }
            this.f12085o.y();
        }

        /* access modifiers changed from: protected */
        public void m() {
            if (b.f12080d) {
                Log.v(b.f12079c, "  Stopping: " + this);
            }
            this.f12085o.z();
        }

        public void o(@NonNull g0<? super D> g0Var) {
            super.o(g0Var);
            this.f12086p = null;
            this.f12087q = null;
        }

        public void q(D d10) {
            super.q(d10);
            androidx.loader.content.c<D> cVar = this.f12088r;
            if (cVar != null) {
                cVar.w();
                this.f12088r = null;
            }
        }

        /* access modifiers changed from: package-private */
        @MainThread
        public androidx.loader.content.c<D> r(boolean z10) {
            if (b.f12080d) {
                Log.v(b.f12079c, "  Destroying: " + this);
            }
            this.f12085o.b();
            this.f12085o.a();
            C0107b<D> bVar = this.f12087q;
            if (bVar != null) {
                o(bVar);
                if (z10) {
                    bVar.d();
                }
            }
            this.f12085o.B(this);
            if ((bVar == null || bVar.c()) && !z10) {
                return this.f12085o;
            }
            this.f12085o.w();
            return this.f12088r;
        }

        public void s(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f12083m);
            printWriter.print(" mArgs=");
            printWriter.println(this.f12084n);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f12085o);
            androidx.loader.content.c<D> cVar = this.f12085o;
            cVar.g(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f12087q != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f12087q);
                C0107b<D> bVar = this.f12087q;
                bVar.b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(t().d(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(h());
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public androidx.loader.content.c<D> t() {
            return this.f12085o;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f12083m);
            sb2.append(" : ");
            f.a(this.f12085o, sb2);
            sb2.append("}}");
            return sb2.toString();
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
            r0 = r2.f12087q;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean u() {
            /*
                r2 = this;
                boolean r0 = r2.h()
                r1 = 0
                if (r0 != 0) goto L_0x0008
                return r1
            L_0x0008:
                androidx.loader.app.b$b<D> r0 = r2.f12087q
                if (r0 == 0) goto L_0x0013
                boolean r0 = r0.c()
                if (r0 != 0) goto L_0x0013
                r1 = 1
            L_0x0013:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.loader.app.b.a.u():boolean");
        }

        /* access modifiers changed from: package-private */
        public void v() {
            x xVar = this.f12086p;
            C0107b<D> bVar = this.f12087q;
            if (xVar != null && bVar != null) {
                super.o(bVar);
                j(xVar, bVar);
            }
        }

        /* access modifiers changed from: package-private */
        @MainThread
        @NonNull
        public androidx.loader.content.c<D> w(@NonNull x xVar, @NonNull a.C0106a<D> aVar) {
            C0107b<D> bVar = new C0107b<>(this.f12085o, aVar);
            j(xVar, bVar);
            C0107b<D> bVar2 = this.f12087q;
            if (bVar2 != null) {
                o(bVar2);
            }
            this.f12086p = xVar;
            this.f12087q = bVar;
            return this.f12085o;
        }
    }

    /* renamed from: androidx.loader.app.b$b  reason: collision with other inner class name */
    static class C0107b<D> implements g0<D> {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final androidx.loader.content.c<D> f12089a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final a.C0106a<D> f12090b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f12091c = false;

        C0107b(@NonNull androidx.loader.content.c<D> cVar, @NonNull a.C0106a<D> aVar) {
            this.f12089a = cVar;
            this.f12090b = aVar;
        }

        public void a(@Nullable D d10) {
            if (b.f12080d) {
                Log.v(b.f12079c, "  onLoadFinished in " + this.f12089a + kl.a.f87086c + this.f12089a.d(d10));
            }
            this.f12090b.a(this.f12089a, d10);
            this.f12091c = true;
        }

        public void b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f12091c);
        }

        /* access modifiers changed from: package-private */
        public boolean c() {
            return this.f12091c;
        }

        /* access modifiers changed from: package-private */
        @MainThread
        public void d() {
            if (this.f12091c) {
                if (b.f12080d) {
                    Log.v(b.f12079c, "  Resetting: " + this.f12089a);
                }
                this.f12090b.c(this.f12089a);
            }
        }

        public String toString() {
            return this.f12090b.toString();
        }
    }

    static class c extends u0 {

        /* renamed from: c  reason: collision with root package name */
        private static final w0.b f12092c = new a();

        /* renamed from: a  reason: collision with root package name */
        private m<a> f12093a = new m<>();

        /* renamed from: b  reason: collision with root package name */
        private boolean f12094b = false;

        static class a implements w0.b {
            a() {
            }

            @NonNull
            public <T extends u0> T a(@NonNull Class<T> cls) {
                return new c();
            }
        }

        c() {
        }

        @NonNull
        static c d(z0 z0Var) {
            return (c) new w0(z0Var, f12092c).a(c.class);
        }

        public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f12093a.z() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f12093a.z(); i10++) {
                    a A = this.f12093a.A(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f12093a.o(i10));
                    printWriter.print(kl.a.f87086c);
                    printWriter.println(A.toString());
                    A.s(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f12094b = false;
        }

        /* access modifiers changed from: package-private */
        public <D> a<D> e(int i10) {
            return this.f12093a.i(i10);
        }

        /* access modifiers changed from: package-private */
        public boolean f() {
            int z10 = this.f12093a.z();
            for (int i10 = 0; i10 < z10; i10++) {
                if (this.f12093a.A(i10).u()) {
                    return true;
                }
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean g() {
            return this.f12094b;
        }

        /* access modifiers changed from: package-private */
        public void h() {
            int z10 = this.f12093a.z();
            for (int i10 = 0; i10 < z10; i10++) {
                this.f12093a.A(i10).v();
            }
        }

        /* access modifiers changed from: package-private */
        public void i(int i10, @NonNull a aVar) {
            this.f12093a.p(i10, aVar);
        }

        /* access modifiers changed from: package-private */
        public void j(int i10) {
            this.f12093a.s(i10);
        }

        /* access modifiers changed from: package-private */
        public void k() {
            this.f12094b = true;
        }

        /* access modifiers changed from: protected */
        public void onCleared() {
            super.onCleared();
            int z10 = this.f12093a.z();
            for (int i10 = 0; i10 < z10; i10++) {
                this.f12093a.A(i10).r(true);
            }
            this.f12093a.b();
        }
    }

    b(@NonNull x xVar, @NonNull z0 z0Var) {
        this.f12081a = xVar;
        this.f12082b = c.d(z0Var);
    }

    /* JADX INFO: finally extract failed */
    @MainThread
    @NonNull
    private <D> androidx.loader.content.c<D> j(int i10, @Nullable Bundle bundle, @NonNull a.C0106a<D> aVar, @Nullable androidx.loader.content.c<D> cVar) {
        try {
            this.f12082b.k();
            androidx.loader.content.c<D> b10 = aVar.b(i10, bundle);
            if (b10 != null) {
                if (b10.getClass().isMemberClass()) {
                    if (!Modifier.isStatic(b10.getClass().getModifiers())) {
                        throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + b10);
                    }
                }
                a aVar2 = new a(i10, bundle, b10, cVar);
                if (f12080d) {
                    Log.v(f12079c, "  Created new loader " + aVar2);
                }
                this.f12082b.i(i10, aVar2);
                this.f12082b.c();
                return aVar2.w(this.f12081a, aVar);
            }
            throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
        } catch (Throwable th2) {
            this.f12082b.c();
            throw th2;
        }
    }

    @MainThread
    public void a(int i10) {
        if (this.f12082b.g()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f12080d) {
                Log.v(f12079c, "destroyLoader in " + this + " of " + i10);
            }
            a e10 = this.f12082b.e(i10);
            if (e10 != null) {
                e10.r(true);
                this.f12082b.j(i10);
            }
        } else {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
    }

    @Deprecated
    public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f12082b.b(str, fileDescriptor, printWriter, strArr);
    }

    @Nullable
    public <D> androidx.loader.content.c<D> e(int i10) {
        if (!this.f12082b.g()) {
            a e10 = this.f12082b.e(i10);
            if (e10 != null) {
                return e10.t();
            }
            return null;
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    public boolean f() {
        return this.f12082b.f();
    }

    @MainThread
    @NonNull
    public <D> androidx.loader.content.c<D> g(int i10, @Nullable Bundle bundle, @NonNull a.C0106a<D> aVar) {
        if (this.f12082b.g()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            a e10 = this.f12082b.e(i10);
            if (f12080d) {
                Log.v(f12079c, "initLoader in " + this + ": args=" + bundle);
            }
            if (e10 == null) {
                return j(i10, bundle, aVar, (androidx.loader.content.c) null);
            }
            if (f12080d) {
                Log.v(f12079c, "  Re-using existing loader " + e10);
            }
            return e10.w(this.f12081a, aVar);
        } else {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
    }

    public void h() {
        this.f12082b.h();
    }

    @MainThread
    @NonNull
    public <D> androidx.loader.content.c<D> i(int i10, @Nullable Bundle bundle, @NonNull a.C0106a<D> aVar) {
        if (this.f12082b.g()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f12080d) {
                Log.v(f12079c, "restartLoader in " + this + ": args=" + bundle);
            }
            a e10 = this.f12082b.e(i10);
            return j(i10, bundle, aVar, e10 != null ? e10.r(false) : null);
        } else {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        f.a(this.f12081a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }
}
