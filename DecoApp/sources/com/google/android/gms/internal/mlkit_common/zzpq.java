package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.model.d;

public final /* synthetic */ class zzpq implements Runnable {
    public final /* synthetic */ zzpr zza;
    public final /* synthetic */ zzpi zzb;
    public final /* synthetic */ zzpt zzc;
    public final /* synthetic */ d zzd;

    public /* synthetic */ zzpq(zzpr zzpr, zzpi zzpi, zzpt zzpt, d dVar) {
        this.zza = zzpr;
        this.zzb = zzpi;
        this.zzc = zzpt;
        this.zzd = dVar;
    }

    public final void run() {
        this.zza.zzc(this.zzb, this.zzc, this.zzd);
    }
}
