package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.AbstractMap;

final class zzci extends zzbn {
    final /* synthetic */ zzcj zza;

    zzci(zzcj zzcj) {
        this.zza = zzcj;
    }

    public final /* bridge */ /* synthetic */ Object get(int i10) {
        zzaa.zza(i10, this.zza.zzc, "index");
        zzcj zzcj = this.zza;
        int i11 = i10 + i10;
        Object obj = zzcj.zzb[i11];
        obj.getClass();
        Object obj2 = zzcj.zzb[i11 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    public final int size() {
        return this.zza.zzc;
    }
}
