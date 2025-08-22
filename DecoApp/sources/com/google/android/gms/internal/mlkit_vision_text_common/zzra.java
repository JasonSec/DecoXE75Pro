package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.mlkit.vision.text.internal.t;

public final /* synthetic */ class zzra implements Runnable {
    public final /* synthetic */ zzrd zza;
    public final /* synthetic */ zzmw zzb;
    public final /* synthetic */ Object zzc;
    public final /* synthetic */ long zzd;
    public final /* synthetic */ t zze;

    public /* synthetic */ zzra(zzrd zzrd, zzmw zzmw, Object obj, long j10, t tVar) {
        this.zza = zzrd;
        this.zzb = zzmw;
        this.zzc = obj;
        this.zzd = j10;
        this.zze = tVar;
    }

    public final void run() {
        this.zza.zzh(this.zzb, this.zzc, this.zzd, this.zze);
    }
}
