package com.google.android.gms.internal.mlkit_vision_barcode;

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

public final class zzrt implements zzrb {
    @Nullable
    private Provider zza;
    private final Provider zzb;
    private final zzrd zzc;

    public zzrt(Context context, zzrd zzrd) {
        this.zzc = zzrd;
        a aVar = a.f20918j;
        w.f(context);
        h g10 = w.c().g(aVar);
        if (aVar.a().contains(c.b("json"))) {
            this.zza = new Lazy(new zzrq(g10));
        }
        this.zzb = new Lazy(new zzrr(g10));
    }

    @VisibleForTesting
    static d zzb(zzrd zzrd, zzra zzra) {
        int zza2 = zzrd.zza();
        int zza3 = zzra.zza();
        byte[] zze = zzra.zze(zza2, false);
        return zza3 != 0 ? d.e(zze) : d.g(zze);
    }

    public final void zza(zzra zzra) {
        Provider provider;
        if (this.zzc.zza() == 0) {
            provider = this.zza;
            if (provider == null) {
                return;
            }
        } else {
            provider = this.zzb;
        }
        ((g) provider.get()).b(zzb(this.zzc, zzra));
    }
}
