package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.android.gms.tasks.OnFailureListener;

public final /* synthetic */ class zzre implements OnFailureListener {
    public final /* synthetic */ zzrf zza;
    public final /* synthetic */ long zzb;

    public /* synthetic */ zzre(zzrf zzrf, long j10) {
        this.zza = zzrf;
        this.zzb = j10;
    }

    public final void onFailure(Exception exc) {
        this.zza.zzb(this.zzb, exc);
    }
}
