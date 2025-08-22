package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.datatransport.c;
import com.google.android.datatransport.h;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class zzrq implements Provider {
    public final /* synthetic */ h zza;

    public /* synthetic */ zzrq(h hVar) {
        this.zza = hVar;
    }

    public final Object get() {
        return this.zza.b("FIREBASE_ML_SDK", byte[].class, c.b("json"), zzrs.zza);
    }
}
