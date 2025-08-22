package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

public final class zzep {
    private final zzmv zza;
    private final Boolean zzb = null;
    private final Boolean zzc;
    private final zzmi zzd;
    private final zzpk zze;

    /* synthetic */ zzep(zzen zzen, zzeo zzeo) {
        this.zza = zzen.zza;
        this.zzc = zzen.zzb;
        this.zzd = null;
        this.zze = zzen.zzc;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzep)) {
            return false;
        }
        zzep zzep = (zzep) obj;
        return Objects.equal(this.zza, zzep.zza) && Objects.equal((Object) null, (Object) null) && Objects.equal(this.zzc, zzep.zzc) && Objects.equal((Object) null, (Object) null) && Objects.equal(this.zze, zzep.zze);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, this.zzc, null, this.zze);
    }

    @zzda(zza = 1)
    @Nullable
    public final zzmv zza() {
        return this.zza;
    }

    @zzda(zza = 5)
    @Nullable
    public final zzpk zzb() {
        return this.zze;
    }

    @zzda(zza = 3)
    @Nullable
    public final Boolean zzc() {
        return this.zzc;
    }
}
