package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.c;
import com.google.android.datatransport.cct.a;
import com.google.android.datatransport.d;
import com.google.android.datatransport.g;
import com.google.android.datatransport.h;
import com.google.android.datatransport.runtime.w;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;

public final class zzmp implements zzmc {
    @Nullable
    private Provider zza;
    private final Provider zzb;
    private final zzme zzc;

    public zzmp(Context context, zzme zzme) {
        this.zzc = zzme;
        a aVar = a.f20918j;
        w.f(context);
        h g10 = w.c().g(aVar);
        if (aVar.a().contains(c.b("json"))) {
            this.zza = new Lazy(new zzmm(g10));
        }
        this.zzb = new Lazy(new zzmn(g10));
    }

    @VisibleForTesting
    static d zzb(zzme zzme, zzmb zzmb) {
        return d.g(zzmb.zzd(zzme.zza(), false));
    }

    public final void zza(zzmb zzmb) {
        Provider provider;
        if (this.zzc.zza() == 0) {
            provider = this.zza;
            if (provider == null) {
                return;
            }
        } else {
            provider = this.zzb;
        }
        ((g) provider.get()).b(zzb(this.zzc, zzmb));
    }
}
