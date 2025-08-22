package com.google.mlkit.common.sdkinternal.model;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.List;

@WorkerThread
@KeepForSdk
public class ModelLoader {

    /* renamed from: e  reason: collision with root package name */
    private static final GmsLogger f26394e = new GmsLogger("ModelLoader", "");
    @VisibleForTesting
    @KeepForSdk
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final i f26395a;
    @KeepForSdk
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final c f26396b;
    @NonNull
    @KeepForSdk

    /* renamed from: c  reason: collision with root package name */
    protected ModelLoadingState f26397c = ModelLoadingState.NO_MODEL_LOADED;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final b f26398d;

    @KeepForSdk
    protected enum ModelLoadingState {
        NO_MODEL_LOADED,
        REMOTE_MODEL_LOADED,
        LOCAL_MODEL_LOADED
    }

    @KeepForSdk
    public interface a {
        @KeepForSdk
        void a(@NonNull MappedByteBuffer mappedByteBuffer) throws MlKitException;
    }

    @KeepForSdk
    public interface b {
        @KeepForSdk
        void a(@NonNull List<Integer> list);
    }

    @KeepForSdk
    public ModelLoader(@Nullable i iVar, @Nullable c cVar, @NonNull b bVar) {
        boolean z10 = true;
        if (iVar == null && cVar == null) {
            z10 = false;
        }
        Preconditions.checkArgument(z10, "At least one of RemoteModelLoader or LocalModelLoader must be non-null.");
        Preconditions.checkNotNull(bVar);
        this.f26395a = iVar;
        this.f26396b = cVar;
        this.f26398d = bVar;
    }

    private final String c() {
        c cVar = this.f26396b;
        String str = null;
        if (cVar != null) {
            if (cVar.a().b() != null) {
                str = this.f26396b.a().b();
            } else if (this.f26396b.a().a() != null) {
                str = this.f26396b.a().a();
            } else if (this.f26396b.a().c() != null) {
                str = ((Uri) Preconditions.checkNotNull(this.f26396b.a().c())).toString();
            }
        }
        i iVar = this.f26395a;
        return String.format("Local model path: %s. Remote model name: %s. ", new Object[]{str, iVar == null ? "unspecified" : iVar.b().f()});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0026, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized boolean d(com.google.mlkit.common.sdkinternal.model.ModelLoader.a r2, java.util.List r3) throws com.google.mlkit.common.MlKitException {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.mlkit.common.sdkinternal.model.c r0 = r1.f26396b     // Catch:{ all -> 0x0028 }
            if (r0 == 0) goto L_0x0025
            java.nio.MappedByteBuffer r0 = r0.b()     // Catch:{ all -> 0x0028 }
            if (r0 == 0) goto L_0x0025
            r2.a(r0)     // Catch:{ RuntimeException -> 0x001a }
            com.google.android.gms.common.internal.GmsLogger r2 = f26394e     // Catch:{ all -> 0x0028 }
            java.lang.String r3 = "ModelLoader"
            java.lang.String r0 = "Local model source is loaded successfully"
            r2.d(r3, r0)     // Catch:{ all -> 0x0028 }
            monitor-exit(r1)
            r2 = 1
            return r2
        L_0x001a:
            r2 = move-exception
            r0 = 18
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0028 }
            r3.add(r0)     // Catch:{ all -> 0x0028 }
            throw r2     // Catch:{ all -> 0x0028 }
        L_0x0025:
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x0028:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.ModelLoader.d(com.google.mlkit.common.sdkinternal.model.ModelLoader$a, java.util.List):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004d, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final synchronized boolean e(com.google.mlkit.common.sdkinternal.model.ModelLoader.a r4, java.util.List r5) throws com.google.mlkit.common.MlKitException {
        /*
            r3 = this;
            monitor-enter(r3)
            com.google.mlkit.common.sdkinternal.model.i r0 = r3.f26395a     // Catch:{ all -> 0x004f }
            if (r0 == 0) goto L_0x004c
            java.nio.MappedByteBuffer r0 = r0.c()     // Catch:{ MlKitException -> 0x0038 }
            if (r0 == 0) goto L_0x0025
            r4.a(r0)     // Catch:{ RuntimeException -> 0x001a }
            com.google.android.gms.common.internal.GmsLogger r4 = f26394e     // Catch:{ all -> 0x004f }
            java.lang.String r5 = "ModelLoader"
            java.lang.String r0 = "Remote model source is loaded successfully"
            r4.d(r5, r0)     // Catch:{ all -> 0x004f }
            monitor-exit(r3)
            r4 = 1
            return r4
        L_0x001a:
            r4 = move-exception
            r0 = 19
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x004f }
            r5.add(r0)     // Catch:{ all -> 0x004f }
            throw r4     // Catch:{ all -> 0x004f }
        L_0x0025:
            com.google.android.gms.common.internal.GmsLogger r4 = f26394e     // Catch:{ all -> 0x004f }
            java.lang.String r0 = "ModelLoader"
            java.lang.String r1 = "Remote model source can NOT be loaded, try local model."
            r4.d(r0, r1)     // Catch:{ all -> 0x004f }
            r4 = 21
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x004f }
            r5.add(r4)     // Catch:{ all -> 0x004f }
            goto L_0x004c
        L_0x0038:
            r4 = move-exception
            com.google.android.gms.common.internal.GmsLogger r0 = f26394e     // Catch:{ all -> 0x004f }
            java.lang.String r1 = "ModelLoader"
            java.lang.String r2 = "Remote model source can NOT be loaded, try local model."
            r0.d(r1, r2)     // Catch:{ all -> 0x004f }
            r0 = 20
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x004f }
            r5.add(r0)     // Catch:{ all -> 0x004f }
            throw r4     // Catch:{ all -> 0x004f }
        L_0x004c:
            monitor-exit(r3)
            r4 = 0
            return r4
        L_0x004f:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.ModelLoader.e(com.google.mlkit.common.sdkinternal.model.ModelLoader$a, java.util.List):boolean");
    }

    @KeepForSdk
    public synchronized boolean a() {
        return this.f26397c == ModelLoadingState.REMOTE_MODEL_LOADED;
    }

    @KeepForSdk
    public synchronized void b(@NonNull a aVar) throws MlKitException {
        Exception exc;
        boolean z10;
        ArrayList arrayList = new ArrayList();
        Exception e10 = null;
        boolean z11 = false;
        try {
            z10 = e(aVar, arrayList);
            exc = null;
        } catch (Exception e11) {
            exc = e11;
            z10 = false;
        }
        if (z10) {
            this.f26398d.a(arrayList);
            this.f26397c = ModelLoadingState.REMOTE_MODEL_LOADED;
            return;
        }
        try {
            z11 = d(aVar, arrayList);
        } catch (Exception e12) {
            e10 = e12;
        }
        if (z11) {
            this.f26398d.a(arrayList);
            this.f26397c = ModelLoadingState.LOCAL_MODEL_LOADED;
            return;
        }
        arrayList.add(17);
        this.f26398d.a(arrayList);
        this.f26397c = ModelLoadingState.NO_MODEL_LOADED;
        if (exc != null) {
            throw new MlKitException("Remote model load failed with the model options: ".concat(String.valueOf(c())), 14, exc);
        } else if (e10 != null) {
            throw new MlKitException("Local model load failed with the model options: ".concat(String.valueOf(c())), 14, e10);
        } else {
            throw new MlKitException("Cannot load any model with the model options: ".concat(String.valueOf(c())), 14);
        }
    }
}
