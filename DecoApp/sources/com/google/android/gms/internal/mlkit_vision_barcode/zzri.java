package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.mlkit.vision.barcode.internal.h;

public final /* synthetic */ class zzri implements Runnable {
    public final /* synthetic */ zzrl zza;
    public final /* synthetic */ zzne zzb;
    public final /* synthetic */ Object zzc;
    public final /* synthetic */ long zzd;
    public final /* synthetic */ h zze;

    public /* synthetic */ zzri(zzrl zzrl, zzne zzne, Object obj, long j10, h hVar) {
        this.zza = zzrl;
        this.zzb = zzne;
        this.zzc = obj;
        this.zzd = j10;
        this.zze = hVar;
    }

    public final void run() {
        this.zza.zzh(this.zzb, this.zzc, this.zzd, this.zze);
    }
}
