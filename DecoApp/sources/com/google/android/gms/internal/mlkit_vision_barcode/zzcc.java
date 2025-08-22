package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.List;
import javax.annotation.CheckForNull;

final class zzcc extends zzcd {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzcd zzc;

    zzcc(zzcd zzcd, int i10, int i11) {
        this.zzc = zzcd;
        this.zza = i10;
        this.zzb = i11;
    }

    public final Object get(int i10) {
        zzaq.zza(i10, this.zzb, "index");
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

    public final zzcd zzf(int i10, int i11) {
        zzaq.zzc(i10, i11, this.zzb);
        zzcd zzcd = this.zzc;
        int i12 = this.zza;
        return zzcd.subList(i10 + i12, i11 + i12);
    }
}
