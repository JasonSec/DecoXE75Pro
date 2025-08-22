package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

public final class zzpm implements zzpj {
    @VisibleForTesting
    final List zza;

    public zzpm(Context context, zzpl zzpl) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        if (zzpl.zzc()) {
            arrayList.add(new zzpz(context, zzpl));
        }
    }

    public final void zza(zzpi zzpi) {
        for (zzpj zza2 : this.zza) {
            zza2.zza(zzpi);
        }
    }
}
