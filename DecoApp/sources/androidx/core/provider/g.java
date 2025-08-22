package androidx.core.provider;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.collection.j;
import androidx.collection.l;
import androidx.core.graphics.k2;
import androidx.core.provider.FontsContractCompat;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

class g {

    /* renamed from: a  reason: collision with root package name */
    static final j<String, Typeface> f9243a = new j<>(16);

    /* renamed from: b  reason: collision with root package name */
    private static final ExecutorService f9244b = h.a("fonts-androidx", 10, 10000);

    /* renamed from: c  reason: collision with root package name */
    static final Object f9245c = new Object();
    @GuardedBy("LOCK")

    /* renamed from: d  reason: collision with root package name */
    static final l<String, ArrayList<androidx.core.util.d<e>>> f9246d = new l<>();

    class a implements Callable<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9247a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f9248b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f f9249c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f9250d;

        a(String str, Context context, f fVar, int i10) {
            this.f9247a = str;
            this.f9248b = context;
            this.f9249c = fVar;
            this.f9250d = i10;
        }

        /* renamed from: a */
        public e call() {
            return g.c(this.f9247a, this.f9248b, this.f9249c, this.f9250d);
        }
    }

    class b implements androidx.core.util.d<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f9251a;

        b(a aVar) {
            this.f9251a = aVar;
        }

        /* renamed from: a */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f9251a.b(eVar);
        }
    }

    class c implements Callable<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9252a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f9253b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f f9254c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f9255d;

        c(String str, Context context, f fVar, int i10) {
            this.f9252a = str;
            this.f9253b = context;
            this.f9254c = fVar;
            this.f9255d = i10;
        }

        /* renamed from: a */
        public e call() {
            try {
                return g.c(this.f9252a, this.f9253b, this.f9254c, this.f9255d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    class d implements androidx.core.util.d<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9256a;

        d(String str) {
            this.f9256a = str;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
            if (r0 >= r2.size()) goto L_0x002a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
            ((androidx.core.util.d) r2.get(r0)).accept(r5);
            r0 = r0 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x002a, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
            r0 = 0;
         */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void accept(androidx.core.provider.g.e r5) {
            /*
                r4 = this;
                java.lang.Object r0 = androidx.core.provider.g.f9245c
                monitor-enter(r0)
                androidx.collection.l<java.lang.String, java.util.ArrayList<androidx.core.util.d<androidx.core.provider.g$e>>> r1 = androidx.core.provider.g.f9246d     // Catch:{ all -> 0x002b }
                java.lang.String r2 = r4.f9256a     // Catch:{ all -> 0x002b }
                java.lang.Object r2 = r1.get(r2)     // Catch:{ all -> 0x002b }
                java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch:{ all -> 0x002b }
                if (r2 != 0) goto L_0x0011
                monitor-exit(r0)     // Catch:{ all -> 0x002b }
                return
            L_0x0011:
                java.lang.String r3 = r4.f9256a     // Catch:{ all -> 0x002b }
                r1.remove(r3)     // Catch:{ all -> 0x002b }
                monitor-exit(r0)     // Catch:{ all -> 0x002b }
                r0 = 0
            L_0x0018:
                int r1 = r2.size()
                if (r0 >= r1) goto L_0x002a
                java.lang.Object r1 = r2.get(r0)
                androidx.core.util.d r1 = (androidx.core.util.d) r1
                r1.accept(r5)
                int r0 = r0 + 1
                goto L_0x0018
            L_0x002a:
                return
            L_0x002b:
                r5 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x002b }
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.g.d.accept(androidx.core.provider.g$e):void");
        }
    }

    static final class e {

        /* renamed from: a  reason: collision with root package name */
        final Typeface f9257a;

        /* renamed from: b  reason: collision with root package name */
        final int f9258b;

        e(int i10) {
            this.f9257a = null;
            this.f9258b = i10;
        }

        @SuppressLint({"WrongConstant"})
        e(@NonNull Typeface typeface) {
            this.f9257a = typeface;
            this.f9258b = 0;
        }

        /* access modifiers changed from: package-private */
        @SuppressLint({"WrongConstant"})
        public boolean a() {
            return this.f9258b == 0;
        }
    }

    private g() {
    }

    private static String a(@NonNull f fVar, int i10) {
        return fVar.d() + "-" + i10;
    }

    @SuppressLint({"WrongConstant"})
    private static int b(@NonNull FontsContractCompat.b bVar) {
        int i10 = 1;
        if (bVar.c() != 0) {
            return bVar.c() != 1 ? -3 : -2;
        }
        FontsContractCompat.c[] b10 = bVar.b();
        if (!(b10 == null || b10.length == 0)) {
            int length = b10.length;
            i10 = 0;
            int i11 = 0;
            while (i11 < length) {
                int b11 = b10[i11].b();
                if (b11 == 0) {
                    i11++;
                } else if (b11 < 0) {
                    return -3;
                } else {
                    return b11;
                }
            }
        }
        return i10;
    }

    @NonNull
    static e c(@NonNull String str, @NonNull Context context, @NonNull f fVar, int i10) {
        j<String, Typeface> jVar = f9243a;
        Typeface typeface = jVar.get(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            FontsContractCompat.b e10 = e.e(context, fVar, (CancellationSignal) null);
            int b10 = b(e10);
            if (b10 != 0) {
                return new e(b10);
            }
            Typeface d10 = k2.d(context, (CancellationSignal) null, e10.b(), i10);
            if (d10 == null) {
                return new e(-3);
            }
            jVar.put(str, d10);
            return new e(d10);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003b, code lost:
        r9 = new androidx.core.provider.g.c(r0, r5, r6, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0040, code lost:
        if (r8 != null) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0042, code lost:
        r8 = f9244b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0044, code lost:
        androidx.core.provider.h.c(r8, r9, new androidx.core.provider.g.d(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004c, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static android.graphics.Typeface d(@androidx.annotation.NonNull android.content.Context r5, @androidx.annotation.NonNull androidx.core.provider.f r6, int r7, @androidx.annotation.Nullable java.util.concurrent.Executor r8, @androidx.annotation.NonNull androidx.core.provider.a r9) {
        /*
            java.lang.String r0 = a(r6, r7)
            androidx.collection.j<java.lang.String, android.graphics.Typeface> r1 = f9243a
            java.lang.Object r1 = r1.get(r0)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L_0x0017
            androidx.core.provider.g$e r5 = new androidx.core.provider.g$e
            r5.<init>((android.graphics.Typeface) r1)
            r9.b(r5)
            return r1
        L_0x0017:
            androidx.core.provider.g$b r1 = new androidx.core.provider.g$b
            r1.<init>(r9)
            java.lang.Object r9 = f9245c
            monitor-enter(r9)
            androidx.collection.l<java.lang.String, java.util.ArrayList<androidx.core.util.d<androidx.core.provider.g$e>>> r2 = f9246d     // Catch:{ all -> 0x004d }
            java.lang.Object r3 = r2.get(r0)     // Catch:{ all -> 0x004d }
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch:{ all -> 0x004d }
            r4 = 0
            if (r3 == 0) goto L_0x002f
            r3.add(r1)     // Catch:{ all -> 0x004d }
            monitor-exit(r9)     // Catch:{ all -> 0x004d }
            return r4
        L_0x002f:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x004d }
            r3.<init>()     // Catch:{ all -> 0x004d }
            r3.add(r1)     // Catch:{ all -> 0x004d }
            r2.put(r0, r3)     // Catch:{ all -> 0x004d }
            monitor-exit(r9)     // Catch:{ all -> 0x004d }
            androidx.core.provider.g$c r9 = new androidx.core.provider.g$c
            r9.<init>(r0, r5, r6, r7)
            if (r8 != 0) goto L_0x0044
            java.util.concurrent.ExecutorService r8 = f9244b
        L_0x0044:
            androidx.core.provider.g$d r5 = new androidx.core.provider.g$d
            r5.<init>(r0)
            androidx.core.provider.h.c(r8, r9, r5)
            return r4
        L_0x004d:
            r5 = move-exception
            monitor-exit(r9)     // Catch:{ all -> 0x004d }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.g.d(android.content.Context, androidx.core.provider.f, int, java.util.concurrent.Executor, androidx.core.provider.a):android.graphics.Typeface");
    }

    static Typeface e(@NonNull Context context, @NonNull f fVar, @NonNull a aVar, int i10, int i11) {
        String a10 = a(fVar, i10);
        Typeface typeface = f9243a.get(a10);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        } else if (i11 == -1) {
            e c10 = c(a10, context, fVar, i10);
            aVar.b(c10);
            return c10.f9257a;
        } else {
            try {
                e eVar = (e) h.d(f9244b, new a(a10, context, fVar, i10), i11);
                aVar.b(eVar);
                return eVar.f9257a;
            } catch (InterruptedException unused) {
                aVar.b(new e(-3));
                return null;
            }
        }
    }

    static void f() {
        f9243a.evictAll();
    }
}
