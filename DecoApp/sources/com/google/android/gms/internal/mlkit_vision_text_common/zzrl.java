package com.google.android.gms.internal.mlkit_vision_text_common;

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

public final class zzrl implements zzqt {
    @Nullable
    private Provider zza;
    private final Provider zzb;
    private final zzqv zzc;

    public zzrl(Context context, zzqv zzqv) {
        this.zzc = zzqv;
        a aVar = a.f20918j;
        w.f(context);
        h g10 = w.c().g(aVar);
        if (aVar.a().contains(c.b("json"))) {
            this.zza = new Lazy(new zzri(g10));
        }
        this.zzb = new Lazy(new zzrj(g10));
    }

    @VisibleForTesting
    static d zzb(zzqv zzqv, zzqs zzqs) {
        int zza2 = zzqv.zza();
        int zza3 = zzqs.zza();
        byte[] zze = zzqs.zze(zza2, false);
        return zza3 != 0 ? d.e(zze) : d.g(zze);
    }

    public final void zza(zzqs zzqs) {
        Provider provider;
        if (this.zzc.zza() == 0) {
            provider = this.zza;
            if (provider == null) {
                return;
            }
        } else {
            provider = this.zzb;
        }
        ((g) provider.get()).b(zzb(this.zzc, zzqs));
    }
}
