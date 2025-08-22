package com.google.android.gms.internal.mlkit_common;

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

public final class zzpz implements zzpj {
    @Nullable
    private Provider zza;
    private final Provider zzb;
    private final zzpl zzc;

    public zzpz(Context context, zzpl zzpl) {
        this.zzc = zzpl;
        a aVar = a.f20918j;
        w.f(context);
        h g10 = w.c().g(aVar);
        if (aVar.a().contains(c.b("json"))) {
            this.zza = new Lazy(new zzpw(g10));
        }
        this.zzb = new Lazy(new zzpx(g10));
    }

    @VisibleForTesting
    static d zzb(zzpl zzpl, zzpi zzpi) {
        return d.g(zzpi.zze(zzpl.zza(), false));
    }

    public final void zza(zzpi zzpi) {
        Provider provider;
        if (this.zzc.zza() == 0) {
            provider = this.zza;
            if (provider == null) {
                return;
            }
        } else {
            provider = this.zzb;
        }
        ((g) provider.get()).b(zzb(this.zzc, zzpi));
    }
}
