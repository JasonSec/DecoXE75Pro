package com.google.android.gms.internal.mlkit_common;

import com.amazon.identity.auth.device.authorization.n;
import com.google.mlkit.common.sdkinternal.ModelType;

final class zzpf extends zzps {
    private zzle zza;
    private String zzb;
    private boolean zzc;
    private boolean zzd;
    private ModelType zze;
    private zzlk zzf;
    private int zzg;
    private byte zzh;

    zzpf() {
    }

    public final zzps zza(zzlk zzlk) {
        if (zzlk != null) {
            this.zzf = zzlk;
            return this;
        }
        throw new NullPointerException("Null downloadStatus");
    }

    public final zzps zzb(zzle zzle) {
        if (zzle != null) {
            this.zza = zzle;
            return this;
        }
        throw new NullPointerException("Null errorCode");
    }

    public final zzps zzc(int i10) {
        this.zzg = i10;
        this.zzh = (byte) (this.zzh | 4);
        return this;
    }

    public final zzps zzd(ModelType modelType) {
        if (modelType != null) {
            this.zze = modelType;
            return this;
        }
        throw new NullPointerException("Null modelType");
    }

    public final zzps zze(boolean z10) {
        this.zzd = z10;
        this.zzh = (byte) (this.zzh | 2);
        return this;
    }

    public final zzps zzf(boolean z10) {
        this.zzc = z10;
        this.zzh = (byte) (this.zzh | 1);
        return this;
    }

    public final zzps zzg(String str) {
        this.zzb = n.f17574b;
        return this;
    }

    public final zzpt zzh() {
        zzle zzle;
        String str;
        ModelType modelType;
        zzlk zzlk;
        if (this.zzh == 7 && (zzle = this.zza) != null && (str = this.zzb) != null && (modelType = this.zze) != null && (zzlk = this.zzf) != null) {
            return new zzph(zzle, str, this.zzc, this.zzd, modelType, zzlk, this.zzg, (zzpg) null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" errorCode");
        }
        if (this.zzb == null) {
            sb2.append(" tfliteSchemaVersion");
        }
        if ((this.zzh & 1) == 0) {
            sb2.append(" shouldLogRoughDownloadTime");
        }
        if ((this.zzh & 2) == 0) {
            sb2.append(" shouldLogExactDownloadTime");
        }
        if (this.zze == null) {
            sb2.append(" modelType");
        }
        if (this.zzf == null) {
            sb2.append(" downloadStatus");
        }
        if ((this.zzh & 4) == 0) {
            sb2.append(" failureStatusCode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
