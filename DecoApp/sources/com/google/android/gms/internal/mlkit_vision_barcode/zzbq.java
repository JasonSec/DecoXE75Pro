package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

final class zzbq extends AbstractSet {
    final /* synthetic */ zzbt zza;

    zzbq(zzbt zzbt) {
        this.zza = zzbt;
    }

    public final void clear() {
        this.zza.clear();
    }

    public final boolean contains(@CheckForNull Object obj) {
        return this.zza.containsKey(obj);
    }

    public final Iterator iterator() {
        zzbt zzbt = this.zza;
        Map zzj = zzbt.zzj();
        return zzj != null ? zzj.keySet().iterator() : new zzbk(zzbt);
    }

    public final boolean remove(@CheckForNull Object obj) {
        Map zzj = this.zza.zzj();
        return zzj != null ? zzj.keySet().remove(obj) : this.zza.zzs(obj) != zzbt.zzd;
    }

    public final int size() {
        return this.zza.size();
    }
}
