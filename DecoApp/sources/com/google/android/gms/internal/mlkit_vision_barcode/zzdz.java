package com.google.android.gms.internal.mlkit_vision_barcode;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

public final class zzdz {
    private final zznd zza;
    private final Boolean zzb = null;
    private final Boolean zzc;
    private final zzmq zzd;
    private final zzqv zze;
    private final zzcd zzf;
    private final zzcd zzg;

    /* synthetic */ zzdz(zzdx zzdx, zzdy zzdy) {
        this.zza = zzdx.zza;
        this.zzc = zzdx.zzb;
        this.zzd = null;
        this.zze = zzdx.zzc;
        this.zzf = zzdx.zzd;
        this.zzg = zzdx.zze;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzdz)) {
            return false;
        }
        zzdz zzdz = (zzdz) obj;
        return Objects.equal(this.zza, zzdz.zza) && Objects.equal((Object) null, (Object) null) && Objects.equal(this.zzc, zzdz.zzc) && Objects.equal((Object) null, (Object) null) && Objects.equal(this.zze, zzdz.zze) && Objects.equal(this.zzf, zzdz.zzf) && Objects.equal(this.zzg, zzdz.zzg);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, null, this.zze, this.zzf, this.zzg);
    }

    @zzdk(zza = 6)
    @Nullable
    public final zzcd zza() {
        return this.zzf;
    }

    @zzdk(zza = 7)
    @Nullable
    public final zzcd zzb() {
        return this.zzg;
    }

    @zzdk(zza = 1)
    @Nullable
    public final zznd zzc() {
        return this.zza;
    }

    @zzdk(zza = 5)
    @Nullable
    public final zzqv zzd() {
        return this.zze;
    }

    @zzdk(zza = 3)
    @Nullable
    public final Boolean zze() {
        return this.zzc;
    }
}
