package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Iterator;
import javax.annotation.CheckForNull;

final class zzck extends zzbq {
    private final transient zzbp zza;
    private final transient zzbn zzb;

    zzck(zzbp zzbp, zzbn zzbn) {
        this.zza = zzbp;
        this.zzb = zzbn;
    }

    public final boolean contains(@CheckForNull Object obj) {
        return this.zza.get(obj) != null;
    }

    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    public final int size() {
        return this.zza.size();
    }

    /* access modifiers changed from: package-private */
    public final int zza(Object[] objArr, int i10) {
        return this.zzb.zza(objArr, 0);
    }

    public final zzcr zzd() {
        return this.zzb.listIterator(0);
    }
}
