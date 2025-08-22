package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.d;
import com.google.mlkit.common.sdkinternal.j;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
public class i {

    /* renamed from: h  reason: collision with root package name */
    private static final GmsLogger f26446h = new GmsLogger("RemoteModelLoader", "");
    @GuardedBy("RemoteModelLoader.class")

    /* renamed from: i  reason: collision with root package name */
    private static final Map f26447i = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final j f26448a;

    /* renamed from: b  reason: collision with root package name */
    private final d f26449b;

    /* renamed from: c  reason: collision with root package name */
    private final f f26450c;

    /* renamed from: d  reason: collision with root package name */
    private final g f26451d;

    /* renamed from: e  reason: collision with root package name */
    private final j f26452e;

    /* renamed from: f  reason: collision with root package name */
    private final zzpr f26453f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f26454g = true;

    private i(@NonNull j jVar, @NonNull d dVar, @NonNull ModelValidator modelValidator, @NonNull j jVar2, @NonNull h hVar) {
        g gVar = new g(jVar, dVar, modelValidator, new d(jVar), hVar);
        this.f26451d = gVar;
        this.f26450c = f.g(jVar, dVar, new d(jVar), gVar, (e) jVar.a(e.class));
        this.f26452e = jVar2;
        this.f26448a = jVar;
        this.f26449b = dVar;
        this.f26453f = zzqc.zzb("common");
    }

    @NonNull
    @KeepForSdk
    public static synchronized i a(@NonNull j jVar, @NonNull d dVar, @NonNull ModelValidator modelValidator, @NonNull j jVar2, @NonNull h hVar) {
        i iVar;
        synchronized (i.class) {
            String f10 = dVar.f();
            Map map = f26447i;
            if (!map.containsKey(f10)) {
                map.put(f10, new i(jVar, dVar, modelValidator, jVar2, hVar));
            }
            iVar = (i) map.get(f10);
        }
        return iVar;
    }

    @WorkerThread
    @NonNull
    private final MappedByteBuffer d(@NonNull String str) throws MlKitException {
        return this.f26452e.a(str);
    }

    private final MappedByteBuffer e(File file) throws MlKitException {
        try {
            return d(file.getAbsolutePath());
        } catch (Exception e10) {
            this.f26451d.e(file);
            throw new MlKitException("Failed to load newly downloaded model.", 14, e10);
        }
    }

    @NonNull
    @KeepForSdk
    public d b() {
        return this.f26449b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00af A[Catch:{ Exception -> 0x00cb }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00eb A[Catch:{ Exception -> 0x00cb }] */
    @androidx.annotation.WorkerThread
    @androidx.annotation.Nullable
    @com.google.android.gms.common.annotation.KeepForSdk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.nio.MappedByteBuffer c() throws com.google.mlkit.common.MlKitException {
        /*
            r10 = this;
            monitor-enter(r10)
            com.google.android.gms.common.internal.GmsLogger r0 = f26446h     // Catch:{ all -> 0x00f0 }
            java.lang.String r1 = "RemoteModelLoader"
            java.lang.String r2 = "Try to load newly downloaded model file."
            r0.d(r1, r2)     // Catch:{ all -> 0x00f0 }
            boolean r1 = r10.f26454g     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.sdkinternal.model.f r2 = r10.f26450c     // Catch:{ all -> 0x00f0 }
            java.lang.Long r2 = r2.c()     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.sdkinternal.model.f r3 = r10.f26450c     // Catch:{ all -> 0x00f0 }
            java.lang.String r3 = r3.d()     // Catch:{ all -> 0x00f0 }
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L_0x00a0
            if (r3 != 0) goto L_0x0020
            goto L_0x00a0
        L_0x0020:
            com.google.mlkit.common.sdkinternal.model.f r6 = r10.f26450c     // Catch:{ all -> 0x00f0 }
            java.lang.Integer r6 = r6.e()     // Catch:{ all -> 0x00f0 }
            if (r6 != 0) goto L_0x002c
            com.google.mlkit.common.sdkinternal.model.f r1 = r10.f26450c     // Catch:{ all -> 0x00f0 }
            goto L_0x00a9
        L_0x002c:
            java.lang.String r7 = "Download Status code: "
            java.lang.String r8 = r6.toString()     // Catch:{ all -> 0x00f0 }
            java.lang.String r7 = r7.concat(r8)     // Catch:{ all -> 0x00f0 }
            java.lang.String r8 = "RemoteModelLoader"
            r0.d(r8, r7)     // Catch:{ all -> 0x00f0 }
            int r7 = r6.intValue()     // Catch:{ all -> 0x00f0 }
            r8 = 8
            if (r7 != r8) goto L_0x0084
            com.google.mlkit.common.sdkinternal.model.f r2 = r10.f26450c     // Catch:{ all -> 0x00f0 }
            java.io.File r2 = r2.u(r3)     // Catch:{ all -> 0x00f0 }
            if (r2 != 0) goto L_0x004c
            goto L_0x00ac
        L_0x004c:
            java.nio.MappedByteBuffer r6 = r10.e(r2)     // Catch:{ all -> 0x00f0 }
            java.lang.String r7 = r2.getParent()     // Catch:{ all -> 0x00f0 }
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch:{ all -> 0x00f0 }
            java.lang.String r8 = "Moved the downloaded model to private folder successfully: "
            java.lang.String r9 = "RemoteModelLoader"
            java.lang.String r7 = r8.concat(r7)     // Catch:{ all -> 0x00f0 }
            r0.d(r9, r7)     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.sdkinternal.model.f r7 = r10.f26450c     // Catch:{ all -> 0x00f0 }
            r7.l(r3)     // Catch:{ all -> 0x00f0 }
            if (r1 == 0) goto L_0x00ad
            com.google.mlkit.common.sdkinternal.model.g r1 = r10.f26451d     // Catch:{ all -> 0x00f0 }
            boolean r1 = r1.f(r2)     // Catch:{ all -> 0x00f0 }
            if (r1 == 0) goto L_0x00ad
            java.lang.String r1 = "RemoteModelLoader"
            java.lang.String r3 = "All old models are deleted."
            r0.d(r1, r3)     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.sdkinternal.model.g r1 = r10.f26451d     // Catch:{ all -> 0x00f0 }
            java.io.File r1 = r1.c(r2)     // Catch:{ all -> 0x00f0 }
            java.nio.MappedByteBuffer r6 = r10.e(r1)     // Catch:{ all -> 0x00f0 }
            goto L_0x00ad
        L_0x0084:
            int r1 = r6.intValue()     // Catch:{ all -> 0x00f0 }
            r3 = 16
            if (r1 != r3) goto L_0x00ac
            com.google.android.gms.internal.mlkit_common.zzpr r1 = r10.f26453f     // Catch:{ all -> 0x00f0 }
            com.google.android.gms.internal.mlkit_common.zzpi r3 = com.google.android.gms.internal.mlkit_common.zzpu.zzg()     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.model.d r6 = r10.f26449b     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.sdkinternal.model.f r7 = r10.f26450c     // Catch:{ all -> 0x00f0 }
            int r2 = r7.f(r2)     // Catch:{ all -> 0x00f0 }
            r1.zze(r3, r6, r4, r2)     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.sdkinternal.model.f r1 = r10.f26450c     // Catch:{ all -> 0x00f0 }
            goto L_0x00a9
        L_0x00a0:
            java.lang.String r1 = "RemoteModelLoader"
            java.lang.String r2 = "No new model is downloading."
            r0.d(r1, r2)     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.sdkinternal.model.f r1 = r10.f26450c     // Catch:{ all -> 0x00f0 }
        L_0x00a9:
            r1.j()     // Catch:{ all -> 0x00f0 }
        L_0x00ac:
            r6 = r5
        L_0x00ad:
            if (r6 != 0) goto L_0x00eb
            java.lang.String r1 = "RemoteModelLoader"
            java.lang.String r2 = "Loading existing model file."
            r0.d(r1, r2)     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.sdkinternal.model.g r1 = r10.f26451d     // Catch:{ all -> 0x00f0 }
            java.lang.String r1 = r1.d()     // Catch:{ all -> 0x00f0 }
            if (r1 != 0) goto L_0x00c6
            java.lang.String r1 = "RemoteModelLoader"
            java.lang.String r2 = "No existing model file"
            r0.d(r1, r2)     // Catch:{ all -> 0x00f0 }
            goto L_0x00ee
        L_0x00c6:
            java.nio.MappedByteBuffer r5 = r10.d(r1)     // Catch:{ Exception -> 0x00cb }
            goto L_0x00ee
        L_0x00cb:
            r0 = move-exception
            com.google.mlkit.common.sdkinternal.model.g r2 = r10.f26451d     // Catch:{ all -> 0x00f0 }
            java.io.File r3 = new java.io.File     // Catch:{ all -> 0x00f0 }
            r3.<init>(r1)     // Catch:{ all -> 0x00f0 }
            r2.e(r3)     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.sdkinternal.j r1 = r10.f26448a     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.sdkinternal.o r1 = com.google.mlkit.common.sdkinternal.o.g(r1)     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.model.d r2 = r10.f26449b     // Catch:{ all -> 0x00f0 }
            r1.c(r2)     // Catch:{ all -> 0x00f0 }
            com.google.mlkit.common.MlKitException r1 = new com.google.mlkit.common.MlKitException     // Catch:{ all -> 0x00f0 }
            java.lang.String r2 = "Failed to load an already downloaded model."
            r3 = 14
            r1.<init>(r2, r3, r0)     // Catch:{ all -> 0x00f0 }
            throw r1     // Catch:{ all -> 0x00f0 }
        L_0x00eb:
            r10.f26454g = r4     // Catch:{ all -> 0x00f0 }
            r5 = r6
        L_0x00ee:
            monitor-exit(r10)
            return r5
        L_0x00f0:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.i.c():java.nio.MappedByteBuffer");
    }
}
