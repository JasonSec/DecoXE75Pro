package com.google.android.gms.internal.mlkit_vision_text_common;

public final class zzmm {
    /* access modifiers changed from: private */
    public Long zza;
    /* access modifiers changed from: private */
    public zzmv zzb;
    /* access modifiers changed from: private */
    public Boolean zzc;
    /* access modifiers changed from: private */
    public Boolean zzd;
    /* access modifiers changed from: private */
    public Boolean zze;

    public final zzmm zza(Boolean bool) {
        this.zzd = bool;
        return this;
    }

    public final zzmm zzb(Boolean bool) {
        this.zze = bool;
        return this;
    }

    public final zzmm zzc(Long l10) {
        this.zza = Long.valueOf(l10.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzmm zzd(zzmv zzmv) {
        this.zzb = zzmv;
        return this;
    }

    public final zzmm zze(Boolean bool) {
        this.zzc = bool;
        return this;
    }

    public final zzmo zzf() {
        return new zzmo(this, (zzmn) null);
    }
}
