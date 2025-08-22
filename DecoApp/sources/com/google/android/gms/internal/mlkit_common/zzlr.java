package com.google.android.gms.internal.mlkit_common;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

public final class zzlr {
    private final String zza;
    private final String zzb = null;
    private final zzlp zzc;
    private final String zzd;
    private final String zze;
    private final zzlo zzf;
    private final Long zzg;
    private final Boolean zzh;
    private final Boolean zzi;

    /* synthetic */ zzlr(zzln zzln, zzlq zzlq) {
        this.zza = zzln.zza;
        this.zzc = zzln.zzb;
        this.zzd = null;
        this.zze = zzln.zzc;
        this.zzf = zzln.zzd;
        this.zzg = null;
        this.zzh = null;
        this.zzi = null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzlr)) {
            return false;
        }
        zzlr zzlr = (zzlr) obj;
        return Objects.equal(this.zza, zzlr.zza) && Objects.equal((Object) null, (Object) null) && Objects.equal(this.zzc, zzlr.zzc) && Objects.equal((Object) null, (Object) null) && Objects.equal(this.zze, zzlr.zze) && Objects.equal(this.zzf, zzlr.zzf) && Objects.equal((Object) null, (Object) null) && Objects.equal((Object) null, (Object) null) && Objects.equal((Object) null, (Object) null);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, null, this.zze, this.zzf, null, null, null);
    }

    @zzbo(zza = 6)
    @Nullable
    public final zzlo zza() {
        return this.zzf;
    }

    @zzbo(zza = 3)
    @Nullable
    public final zzlp zzb() {
        return this.zzc;
    }

    @zzbo(zza = 5)
    @Nullable
    public final String zzc() {
        return this.zze;
    }

    @zzbo(zza = 1)
    @Nullable
    public final String zzd() {
        return this.zza;
    }
}
