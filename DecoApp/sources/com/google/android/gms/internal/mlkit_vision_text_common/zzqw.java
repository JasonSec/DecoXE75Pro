package com.google.android.gms.internal.mlkit_vision_text_common;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

public final class zzqw implements zzqt {
    @VisibleForTesting
    final List zza;

    public zzqw(Context context, zzqv zzqv) {
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        if (zzqv.zzc()) {
            arrayList.add(new zzrl(context, zzqv));
        }
    }

    public final void zza(zzqs zzqs) {
        for (zzqt zza2 : this.zza) {
            zza2.zza(zzqs);
        }
    }
}
