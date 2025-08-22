package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.datatransport.c;
import com.google.android.datatransport.h;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class zzrr implements Provider {
    public final /* synthetic */ h zza;

    public /* synthetic */ zzrr(h hVar) {
        this.zza = hVar;
    }

    public final Object get() {
        return this.zza.b("FIREBASE_ML_SDK", byte[].class, c.b("proto"), zzrp.zza);
    }
}
