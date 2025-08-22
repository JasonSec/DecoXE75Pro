package com.google.android.gms.internal.mlkit_vision_text_common;

final class zzcl extends zzbn {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    zzcl(Object[] objArr, int i10, int i11) {
        this.zza = objArr;
        this.zzb = i10;
        this.zzc = i11;
    }

    public final Object get(int i10) {
        zzaa.zza(i10, this.zzc, "index");
        Object obj = this.zza[i10 + i10 + this.zzb];
        obj.getClass();
        return obj;
    }

    public final int size() {
        return this.zzc;
    }
}
