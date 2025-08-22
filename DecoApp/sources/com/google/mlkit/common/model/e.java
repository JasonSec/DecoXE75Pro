package com.google.mlkit.common.model;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.inject.Provider;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.model.k;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final Map f26341a = new HashMap();

    @KeepForSdk
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Class f26342a;

        /* renamed from: b  reason: collision with root package name */
        private final Provider f26343b;

        @KeepForSdk
        public <RemoteT extends d> a(@NonNull Class<RemoteT> cls, @NonNull Provider<? extends k<RemoteT>> provider) {
            this.f26342a = cls;
            this.f26343b = provider;
        }

        /* access modifiers changed from: package-private */
        public final Provider a() {
            return this.f26343b;
        }

        /* access modifiers changed from: package-private */
        public final Class b() {
            return this.f26342a;
        }
    }

    @KeepForSdk
    public e(@NonNull Set<a> set) {
        for (a next : set) {
            this.f26341a.put(next.b(), next.a());
        }
    }

    @NonNull
    public static synchronized e d() {
        e eVar;
        synchronized (e.class) {
            eVar = (e) j.c().a(e.class);
        }
        return eVar;
    }

    private final k f(Class cls) {
        return (k) ((Provider) Preconditions.checkNotNull((Provider) this.f26341a.get(cls))).get();
    }

    @NonNull
    public Task<Void> a(@NonNull d dVar) {
        Preconditions.checkNotNull(dVar, "RemoteModel cannot be null");
        return f(dVar.getClass()).c(dVar);
    }

    @NonNull
    public Task<Void> b(@NonNull d dVar, @NonNull b bVar) {
        Preconditions.checkNotNull(dVar, "RemoteModel cannot be null");
        Preconditions.checkNotNull(bVar, "DownloadConditions cannot be null");
        if (this.f26341a.containsKey(dVar.getClass())) {
            return f(dVar.getClass()).a(dVar, bVar);
        }
        String simpleName = dVar.getClass().getSimpleName();
        return Tasks.forException(new MlKitException("Feature model '" + simpleName + "' doesn't have a corresponding modelmanager registered.", 13));
    }

    @NonNull
    public <T extends d> Task<Set<T>> c(@NonNull Class<T> cls) {
        return ((k) ((Provider) Preconditions.checkNotNull((Provider) this.f26341a.get(cls))).get()).b();
    }

    @NonNull
    public Task<Boolean> e(@NonNull d dVar) {
        Preconditions.checkNotNull(dVar, "RemoteModel cannot be null");
        return f(dVar.getClass()).d(dVar);
    }
}
