package com.google.android.gms.internal.mlkit_common;

public final class zzlj {
    /* access modifiers changed from: private */
    public zzlv zza;
    /* access modifiers changed from: private */
    public Long zzb;
    /* access modifiers changed from: private */
    public zzle zzc;
    /* access modifiers changed from: private */
    public Long zzd;
    /* access modifiers changed from: private */
    public zzlk zze;
    /* access modifiers changed from: private */
    public Long zzf;

    public final zzlj zzb(Long l10) {
        this.zzf = l10;
        return this;
    }

    public final zzlj zzc(zzlk zzlk) {
        this.zze = zzlk;
        return this;
    }

    public final zzlj zzd(zzle zzle) {
        this.zzc = zzle;
        return this;
    }

    public final zzlj zze(Long l10) {
        this.zzd = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzlj zzf(zzlv zzlv) {
        this.zza = zzlv;
        return this;
    }

    public final zzlj zzg(Long l10) {
        this.zzb = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzlm zzi() {
        return new zzlm(this, (zzll) null);
    }
}
