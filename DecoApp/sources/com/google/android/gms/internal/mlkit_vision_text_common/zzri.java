package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.android.datatransport.c;
import com.google.android.datatransport.h;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class zzri implements Provider {
    public final /* synthetic */ h zza;

    public /* synthetic */ zzri(h hVar) {
        this.zza = hVar;
    }

    public final Object get() {
        return this.zza.b("FIREBASE_ML_SDK", byte[].class, c.b("json"), zzrk.zza);
    }
}
