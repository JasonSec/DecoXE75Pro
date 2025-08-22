package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.mlkit.vision.text.internal.t;

public final /* synthetic */ class zzrb implements Runnable {
    public final /* synthetic */ zzrd zza;
    public final /* synthetic */ zzmw zzb;
    public final /* synthetic */ t zzc;

    public /* synthetic */ zzrb(zzrd zzrd, zzmw zzmw, t tVar) {
        this.zza = zzrd;
        this.zzb = zzmw;
        this.zzc = tVar;
    }

    public final void run() {
        this.zza.zzg(this.zzb, this.zzc);
    }
}
