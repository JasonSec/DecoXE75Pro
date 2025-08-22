package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

final class zzcs extends zzcu {
    final /* synthetic */ zzdb zza;
    private int zzb = 0;
    private final int zzc;

    zzcs(zzdb zzdb) {
        this.zza = zzdb;
        this.zzc = zzdb.zzd();
    }

    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    public final byte zza() {
        int i10 = this.zzb;
        if (i10 < this.zzc) {
            this.zzb = i10 + 1;
            return this.zza.zzb(i10);
        }
        throw new NoSuchElementException();
    }
}
