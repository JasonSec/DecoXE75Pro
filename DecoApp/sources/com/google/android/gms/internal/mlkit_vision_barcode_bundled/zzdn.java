package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

final class zzdn {
    private final Object zza;
    private final int zzb;

    zzdn(Object obj, int i10) {
        this.zza = obj;
        this.zzb = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzdn)) {
            return false;
        }
        zzdn zzdn = (zzdn) obj;
        return this.zza == zzdn.zza && this.zzb == zzdn.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
