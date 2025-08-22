package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final ReferenceQueue f26345a = new ReferenceQueue();

    /* renamed from: b  reason: collision with root package name */
    private final Set f26346b = Collections.synchronizedSet(new HashSet());

    /* renamed from: com.google.mlkit.common.sdkinternal.a$a  reason: collision with other inner class name */
    public interface C0276a {
        @KeepForSdk
        void a();
    }

    private a() {
    }

    @NonNull
    @KeepForSdk
    public static a a() {
        a aVar = new a();
        aVar.b(aVar, r.f26498a);
        Thread thread = new Thread(new q(aVar.f26345a, aVar.f26346b), "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return aVar;
    }

    @NonNull
    @KeepForSdk
    public C0276a b(@NonNull Object obj, @NonNull Runnable runnable) {
        t tVar = new t(obj, this.f26345a, this.f26346b, runnable, (s) null);
        this.f26346b.add(tVar);
        return tVar;
    }
}
