package com.google.android.gms.internal.mlkit_vision_text_common;

final class zzqr extends zzqv {
    private final String zza;
    private final boolean zzb;
    private final int zzc;

    /* synthetic */ zzqr(String str, boolean z10, int i10, zzqq zzqq) {
        this.zza = str;
        this.zzb = z10;
        this.zzc = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzqv) {
            zzqv zzqv = (zzqv) obj;
            return this.zza.equals(zzqv.zzb()) && this.zzb == zzqv.zzc() && this.zzc == zzqv.zza();
        }
    }

    public final int hashCode() {
        return ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : 1231)) * 1000003) ^ this.zzc;
    }

    public final String toString() {
        String str = this.zza;
        boolean z10 = this.zzb;
        int i10 = this.zzc;
        return "MLKitLoggingOptions{libraryName=" + str + ", enableFirelog=" + z10 + ", firelogEventType=" + i10 + "}";
    }

    public final int zza() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zza;
    }

    public final boolean zzc() {
        return this.zzb;
    }
}
