package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

final class zzba extends AbstractSet {
    final /* synthetic */ zzbd zza;

    zzba(zzbd zzbd) {
        this.zza = zzbd;
    }

    public final void clear() {
        this.zza.clear();
    }

    public final boolean contains(@CheckForNull Object obj) {
        return this.zza.containsKey(obj);
    }

    public final Iterator iterator() {
        zzbd zzbd = this.zza;
        Map zzj = zzbd.zzj();
        return zzj != null ? zzj.keySet().iterator() : new zzau(zzbd);
    }

    public final boolean remove(@CheckForNull Object obj) {
        Map zzj = this.zza.zzj();
        return zzj != null ? zzj.keySet().remove(obj) : this.zza.zzs(obj) != zzbd.zzd;
    }

    public final int size() {
        return this.zza.size();
    }
}
