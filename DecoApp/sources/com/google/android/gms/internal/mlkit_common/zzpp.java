package com.google.android.gms.internal.mlkit_common;

public final /* synthetic */ class zzpp implements Runnable {
    public final /* synthetic */ zzpr zza;
    public final /* synthetic */ zzpi zzb;
    public final /* synthetic */ zzlf zzc;
    public final /* synthetic */ String zzd;

    public /* synthetic */ zzpp(zzpr zzpr, zzpi zzpi, zzlf zzlf, String str) {
        this.zza = zzpr;
        this.zzb = zzpi;
        this.zzc = zzlf;
        this.zzd = str;
    }

    public final void run() {
        this.zza.zzb(this.zzb, this.zzc, this.zzd);
    }
}
