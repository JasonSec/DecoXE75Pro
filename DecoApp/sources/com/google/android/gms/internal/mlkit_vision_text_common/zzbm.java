package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.List;
import javax.annotation.CheckForNull;

final class zzbm extends zzbn {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzbn zzc;

    zzbm(zzbn zzbn, int i10, int i11) {
        this.zzc = zzbn;
        this.zza = i10;
        this.zzb = i11;
    }

    public final Object get(int i10) {
        zzaa.zza(i10, this.zzb, "index");
        return this.zzc.get(i10 + this.zza);
    }

    public final int size() {
        return this.zzb;
    }

    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    /* access modifiers changed from: package-private */
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    /* access modifiers changed from: package-private */
    @CheckForNull
    public final Object[] zze() {
        return this.zzc.zze();
    }

    public final zzbn zzf(int i10, int i11) {
        zzaa.zzc(i10, i11, this.zzb);
        zzbn zzbn = this.zzc;
        int i12 = this.zza;
        return zzbn.subList(i10 + i12, i11 + i12);
    }
}
