package com.google.mlkit.common.sdkinternal;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
public abstract class f<K, V> {
    @GuardedBy("instances")
    private final Map zza = new HashMap();

    /* access modifiers changed from: protected */
    @NonNull
    @KeepForSdk
    public abstract V create(@NonNull K k10);

    @NonNull
    @KeepForSdk
    public V get(@NonNull K k10) {
        synchronized (this.zza) {
            if (this.zza.containsKey(k10)) {
                V v10 = this.zza.get(k10);
                return v10;
            }
            V create = create(k10);
            this.zza.put(k10, create);
            return create;
        }
    }
}
