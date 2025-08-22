package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.internal.model.d;
import com.google.mlkit.common.model.c;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.o;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
public class a {

    /* renamed from: h  reason: collision with root package name */
    private static final GmsLogger f26402h = new GmsLogger("CustomModelLoader", "");
    @GuardedBy("CustomModelLoader.class")

    /* renamed from: i  reason: collision with root package name */
    private static final Map f26403i = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final j f26404a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final c f26405b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final com.google.mlkit.common.model.a f26406c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final f f26407d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final g f26408e;

    /* renamed from: f  reason: collision with root package name */
    private final zzpr f26409f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f26410g;

    @KeepForSdk
    /* renamed from: com.google.mlkit.common.sdkinternal.model.a$a  reason: collision with other inner class name */
    public interface C0277a {
        @KeepForSdk
        boolean a(@NonNull c cVar) throws MlKitException;

        @KeepForSdk
        void b() throws MlKitException;
    }

    private a(@NonNull j jVar, @Nullable c cVar, @Nullable com.google.mlkit.common.model.a aVar) {
        if (aVar != null) {
            g gVar = new g(jVar, aVar, (ModelValidator) null, new d(jVar), new d(jVar, aVar.f()));
            this.f26408e = gVar;
            this.f26407d = f.g(jVar, aVar, new d(jVar), gVar, (e) jVar.a(e.class));
            this.f26410g = true;
        } else {
            this.f26408e = null;
            this.f26407d = null;
        }
        this.f26404a = jVar;
        this.f26405b = cVar;
        this.f26406c = aVar;
        this.f26409f = zzqc.zzb("common");
    }

    @NonNull
    @KeepForSdk
    public static synchronized a e(@NonNull j jVar, @Nullable c cVar, @Nullable com.google.mlkit.common.model.a aVar) {
        a aVar2;
        synchronized (a.class) {
            String cVar2 = aVar == null ? ((c) Preconditions.checkNotNull(cVar)).toString() : aVar.f();
            Map map = f26403i;
            if (!map.containsKey(cVar2)) {
                map.put(cVar2, new a(jVar, cVar, aVar));
            }
            aVar2 = (a) map.get(cVar2);
        }
        return aVar2;
    }

    @WorkerThread
    @Nullable
    private final File g() throws MlKitException {
        String d10 = ((g) Preconditions.checkNotNull(this.f26408e)).d();
        if (d10 == null) {
            f26402h.d("CustomModelLoader", "No existing model file");
            return null;
        }
        File file = new File(d10);
        File[] listFiles = file.listFiles();
        return ((File[]) Preconditions.checkNotNull(listFiles)).length == 1 ? listFiles[0] : file;
    }

    @WorkerThread
    private final void h() throws MlKitException {
        ((f) Preconditions.checkNotNull(this.f26407d)).j();
    }

    @WorkerThread
    private static final c i(File file) {
        c.a aVar;
        if (file.isDirectory()) {
            aVar = new c.a();
            aVar.c(new File(file.getAbsolutePath(), com.google.mlkit.common.sdkinternal.d.f26366c).toString());
        } else {
            aVar = new c.a();
            aVar.b(file.getAbsolutePath());
        }
        return aVar.a();
    }

    @WorkerThread
    @Nullable
    @VisibleForTesting
    @KeepForSdk
    public synchronized c a() throws MlKitException {
        f26402h.d("CustomModelLoader", "Try to get the latest existing model file.");
        File g10 = g();
        if (g10 == null) {
            return null;
        }
        return i(g10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0092 A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0094 A[SYNTHETIC, Splitter:B:24:0x0094] */
    @androidx.annotation.WorkerThread
    @androidx.annotation.Nullable
    @androidx.annotation.VisibleForTesting
    @com.google.android.gms.common.annotation.KeepForSdk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized com.google.mlkit.common.model.c b() throws com.google.mlkit.common.MlKitException {
        /*
            r7 = this;
            monitor-enter(r7)
            com.google.android.gms.common.internal.GmsLogger r0 = f26402h     // Catch:{ all -> 0x009a }
            java.lang.String r1 = "CustomModelLoader"
            java.lang.String r2 = "Try to get newly downloaded model file."
            r0.d(r1, r2)     // Catch:{ all -> 0x009a }
            com.google.mlkit.common.sdkinternal.model.f r1 = r7.f26407d     // Catch:{ all -> 0x009a }
            java.lang.Object r1 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)     // Catch:{ all -> 0x009a }
            com.google.mlkit.common.sdkinternal.model.f r1 = (com.google.mlkit.common.sdkinternal.model.f) r1     // Catch:{ all -> 0x009a }
            java.lang.Long r1 = r1.c()     // Catch:{ all -> 0x009a }
            com.google.mlkit.common.sdkinternal.model.f r2 = r7.f26407d     // Catch:{ all -> 0x009a }
            java.lang.String r2 = r2.d()     // Catch:{ all -> 0x009a }
            r3 = 0
            if (r1 == 0) goto L_0x0085
            if (r2 != 0) goto L_0x0022
            goto L_0x0085
        L_0x0022:
            com.google.mlkit.common.sdkinternal.model.f r4 = r7.f26407d     // Catch:{ all -> 0x009a }
            java.lang.Integer r4 = r4.e()     // Catch:{ all -> 0x009a }
            if (r4 != 0) goto L_0x002b
            goto L_0x008c
        L_0x002b:
            java.lang.String r5 = "Download Status code: "
            java.lang.String r6 = r4.toString()     // Catch:{ all -> 0x009a }
            java.lang.String r5 = r5.concat(r6)     // Catch:{ all -> 0x009a }
            java.lang.String r6 = "CustomModelLoader"
            r0.d(r6, r5)     // Catch:{ all -> 0x009a }
            int r5 = r4.intValue()     // Catch:{ all -> 0x009a }
            r6 = 8
            if (r5 != r6) goto L_0x0064
            com.google.mlkit.common.sdkinternal.model.f r1 = r7.f26407d     // Catch:{ all -> 0x009a }
            java.io.File r1 = r1.u(r2)     // Catch:{ all -> 0x009a }
            if (r1 != 0) goto L_0x004b
            goto L_0x008f
        L_0x004b:
            java.lang.String r4 = r1.getParent()     // Catch:{ all -> 0x009a }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x009a }
            java.lang.String r5 = "Moved the downloaded model to private folder successfully: "
            java.lang.String r6 = "CustomModelLoader"
            java.lang.String r4 = r5.concat(r4)     // Catch:{ all -> 0x009a }
            r0.d(r6, r4)     // Catch:{ all -> 0x009a }
            com.google.mlkit.common.sdkinternal.model.f r0 = r7.f26407d     // Catch:{ all -> 0x009a }
            r0.l(r2)     // Catch:{ all -> 0x009a }
            goto L_0x0090
        L_0x0064:
            int r0 = r4.intValue()     // Catch:{ all -> 0x009a }
            r2 = 16
            if (r0 != r2) goto L_0x008f
            com.google.android.gms.internal.mlkit_common.zzpr r0 = r7.f26409f     // Catch:{ all -> 0x009a }
            com.google.android.gms.internal.mlkit_common.zzpi r2 = com.google.android.gms.internal.mlkit_common.zzpu.zzg()     // Catch:{ all -> 0x009a }
            com.google.mlkit.common.model.a r4 = r7.f26406c     // Catch:{ all -> 0x009a }
            java.lang.Object r4 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r4)     // Catch:{ all -> 0x009a }
            com.google.mlkit.common.model.d r4 = (com.google.mlkit.common.model.d) r4     // Catch:{ all -> 0x009a }
            com.google.mlkit.common.sdkinternal.model.f r5 = r7.f26407d     // Catch:{ all -> 0x009a }
            int r1 = r5.f(r1)     // Catch:{ all -> 0x009a }
            r5 = 0
            r0.zze(r2, r4, r5, r1)     // Catch:{ all -> 0x009a }
            goto L_0x008c
        L_0x0085:
            java.lang.String r1 = "CustomModelLoader"
            java.lang.String r2 = "No new model is downloading."
            r0.d(r1, r2)     // Catch:{ all -> 0x009a }
        L_0x008c:
            r7.h()     // Catch:{ all -> 0x009a }
        L_0x008f:
            r1 = r3
        L_0x0090:
            if (r1 != 0) goto L_0x0094
            monitor-exit(r7)
            return r3
        L_0x0094:
            com.google.mlkit.common.model.c r0 = i(r1)     // Catch:{ all -> 0x009a }
            monitor-exit(r7)
            return r0
        L_0x009a:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.a.b():com.google.mlkit.common.model.c");
    }

    @WorkerThread
    @VisibleForTesting
    @KeepForSdk
    public void c() throws MlKitException {
        File g10 = g();
        if (g10 != null) {
            ((g) Preconditions.checkNotNull(this.f26408e)).e(g10);
            o.g(this.f26404a).c((com.google.mlkit.common.model.d) Preconditions.checkNotNull(this.f26406c));
        }
    }

    @WorkerThread
    @VisibleForTesting
    @KeepForSdk
    public void d(@NonNull c cVar) throws MlKitException {
        File parentFile = new File((String) Preconditions.checkNotNull(cVar.a())).getParentFile();
        if (((g) Preconditions.checkNotNull(this.f26408e)).f((File) Preconditions.checkNotNull(parentFile))) {
            f26402h.d("CustomModelLoader", "All old models are deleted.");
            this.f26408e.c(parentFile);
            return;
        }
        f26402h.e("CustomModelLoader", "Failed to delete old models");
    }

    @WorkerThread
    @KeepForSdk
    public synchronized void f(@NonNull C0277a aVar) throws MlKitException {
        c cVar;
        c cVar2 = this.f26405b;
        if (cVar2 == null) {
            cVar2 = b();
        }
        if (cVar2 == null) {
            cVar2 = a();
        }
        if (cVar != null) {
            while (!aVar.a(cVar)) {
                if (this.f26406c != null) {
                    c();
                    cVar = a();
                    continue;
                } else {
                    cVar = null;
                    continue;
                }
                if (cVar == null) {
                    aVar.b();
                    return;
                }
            }
            if (this.f26406c != null && this.f26410g) {
                d((c) Preconditions.checkNotNull(cVar));
                this.f26410g = false;
            }
            aVar.b();
            return;
        }
        throw new MlKitException("Model is not available.", 14);
    }
}
