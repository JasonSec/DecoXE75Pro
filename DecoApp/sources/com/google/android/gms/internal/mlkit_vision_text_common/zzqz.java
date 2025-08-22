package com.google.android.gms.internal.mlkit_vision_text_common;

public final /* synthetic */ class zzqz implements Runnable {
    public final /* synthetic */ zzrd zza;
    public final /* synthetic */ zzqs zzb;
    public final /* synthetic */ zzmw zzc;
    public final /* synthetic */ String zzd;

    public /* synthetic */ zzqz(zzrd zzrd, zzqs zzqs, zzmw zzmw, String str) {
        this.zza = zzrd;
        this.zzb = zzqs;
        this.zzc = zzmw;
        this.zzd = str;
    }

    public final void run() {
        this.zza.zzc(this.zzb, this.zzc, this.zzd);
    }
}
