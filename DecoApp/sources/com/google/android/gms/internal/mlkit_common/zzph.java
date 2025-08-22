package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.ModelType;

final class zzph extends zzpt {
    private final zzle zza;
    private final String zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final ModelType zze;
    private final zzlk zzf;
    private final int zzg;

    /* synthetic */ zzph(zzle zzle, String str, boolean z10, boolean z11, ModelType modelType, zzlk zzlk, int i10, zzpg zzpg) {
        this.zza = zzle;
        this.zzb = str;
        this.zzc = z10;
        this.zzd = z11;
        this.zze = modelType;
        this.zzf = zzlk;
        this.zzg = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzpt) {
            zzpt zzpt = (zzpt) obj;
            return this.zza.equals(zzpt.zzc()) && this.zzb.equals(zzpt.zze()) && this.zzc == zzpt.zzg() && this.zzd == zzpt.zzf() && this.zze.equals(zzpt.zzb()) && this.zzf.equals(zzpt.zzd()) && this.zzg == zzpt.zza();
        }
    }

    public final int hashCode() {
        int hashCode = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        int i10 = 1237;
        int i11 = true != this.zzc ? 1237 : 1231;
        if (true == this.zzd) {
            i10 = 1231;
        }
        return (((((((((hashCode * 1000003) ^ i11) * 1000003) ^ i10) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ this.zzf.hashCode()) * 1000003) ^ this.zzg;
    }

    public final String toString() {
        String obj = this.zza.toString();
        String str = this.zzb;
        boolean z10 = this.zzc;
        boolean z11 = this.zzd;
        String obj2 = this.zze.toString();
        String obj3 = this.zzf.toString();
        int i10 = this.zzg;
        return "RemoteModelLoggingOptions{errorCode=" + obj + ", tfliteSchemaVersion=" + str + ", shouldLogRoughDownloadTime=" + z10 + ", shouldLogExactDownloadTime=" + z11 + ", modelType=" + obj2 + ", downloadStatus=" + obj3 + ", failureStatusCode=" + i10 + "}";
    }

    public final int zza() {
        return this.zzg;
    }

    public final ModelType zzb() {
        return this.zze;
    }

    public final zzle zzc() {
        return this.zza;
    }

    public final zzlk zzd() {
        return this.zzf;
    }

    public final String zze() {
        return this.zzb;
    }

    public final boolean zzf() {
        return this.zzd;
    }

    public final boolean zzg() {
        return this.zzc;
    }
}
