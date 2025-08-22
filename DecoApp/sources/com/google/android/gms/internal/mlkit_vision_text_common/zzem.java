package com.google.android.gms.internal.mlkit_vision_text_common;

public final class zzem {
    /* access modifiers changed from: private */
    public zzep zza;
    /* access modifiers changed from: private */
    public Integer zzb;
    /* access modifiers changed from: private */
    public zzmb zzc;

    public final zzem zza(Integer num) {
        this.zzb = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final zzem zzb(zzmb zzmb) {
        this.zzc = zzmb;
        return this;
    }

    public final zzem zzc(zzep zzep) {
        this.zza = zzep;
        return this;
    }

    public final zzer zze() {
        return new zzer(this, (zzeq) null);
    }
}
