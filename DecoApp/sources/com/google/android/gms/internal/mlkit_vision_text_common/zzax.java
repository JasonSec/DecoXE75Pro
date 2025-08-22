package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

final class zzax extends AbstractSet {
    final /* synthetic */ zzbd zza;

    zzax(zzbd zzbd) {
        this.zza = zzbd;
    }

    public final void clear() {
        this.zza.clear();
    }

    public final boolean contains(@CheckForNull Object obj) {
        Map zzj = this.zza.zzj();
        if (zzj != null) {
            return zzj.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int zzd = this.zza.zzq(entry.getKey());
            if (zzd != -1) {
                Object[] objArr = this.zza.zzc;
                objArr.getClass();
                if (zzw.zza(objArr[zzd], entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Iterator iterator() {
        zzbd zzbd = this.zza;
        Map zzj = zzbd.zzj();
        return zzj != null ? zzj.entrySet().iterator() : new zzav(zzbd);
    }

    public final boolean remove(@CheckForNull Object obj) {
        Map zzj = this.zza.zzj();
        if (zzj != null) {
            return zzj.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        zzbd zzbd = this.zza;
        if (zzbd.zzo()) {
            return false;
        }
        int zzc = zzbd.zzp();
        Object key = entry.getKey();
        Object value = entry.getValue();
        Object zzh = zzbd.zzh(this.zza);
        zzbd zzbd2 = this.zza;
        int[] iArr = zzbd2.zza;
        iArr.getClass();
        Object[] objArr = zzbd2.zzb;
        objArr.getClass();
        Object[] objArr2 = zzbd2.zzc;
        objArr2.getClass();
        int zzb = zzbe.zzb(key, value, zzc, zzh, iArr, objArr, objArr2);
        if (zzb == -1) {
            return false;
        }
        this.zza.zzn(zzb, zzc);
        zzbd zzbd3 = this.zza;
        zzbd3.zzg = zzbd3.zzg - 1;
        this.zza.zzl();
        return true;
    }

    public final int size() {
        return this.zza.size();
    }
}
