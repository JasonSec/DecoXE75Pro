package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Map;

final class zzbb extends zzap {
    final /* synthetic */ zzbd zza;
    private final Object zzb;
    private int zzc;

    zzbb(zzbd zzbd, int i10) {
        this.zza = zzbd;
        Object[] objArr = zzbd.zzb;
        objArr.getClass();
        this.zzb = objArr[i10];
        this.zzc = i10;
    }

    private final void zza() {
        int i10 = this.zzc;
        if (i10 != -1 && i10 < this.zza.size()) {
            Object obj = this.zzb;
            zzbd zzbd = this.zza;
            int i11 = this.zzc;
            Object[] objArr = zzbd.zzb;
            objArr.getClass();
            if (zzw.zza(obj, objArr[i11])) {
                return;
            }
        }
        this.zzc = this.zza.zzq(this.zzb);
    }

    public final Object getKey() {
        return this.zzb;
    }

    public final Object getValue() {
        Map zzj = this.zza.zzj();
        if (zzj != null) {
            return zzj.get(this.zzb);
        }
        zza();
        int i10 = this.zzc;
        if (i10 == -1) {
            return null;
        }
        Object[] objArr = this.zza.zzc;
        objArr.getClass();
        return objArr[i10];
    }

    public final Object setValue(Object obj) {
        Map zzj = this.zza.zzj();
        if (zzj != null) {
            return zzj.put(this.zzb, obj);
        }
        zza();
        int i10 = this.zzc;
        if (i10 == -1) {
            this.zza.put(this.zzb, obj);
            return null;
        }
        Object[] objArr = this.zza.zzc;
        objArr.getClass();
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }
}
