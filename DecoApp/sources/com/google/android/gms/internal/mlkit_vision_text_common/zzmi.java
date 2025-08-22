package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

public final class zzmi {
    private final zzmg zza;
    private final Integer zzb;
    private final Integer zzc = null;
    private final Boolean zzd = null;

    /* synthetic */ zzmi(zzmf zzmf, zzmh zzmh) {
        this.zza = zzmf.zza;
        this.zzb = zzmf.zzb;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzmi)) {
            return false;
        }
        zzmi zzmi = (zzmi) obj;
        return Objects.equal(this.zza, zzmi.zza) && Objects.equal(this.zzb, zzmi.zzb) && Objects.equal((Object) null, (Object) null) && Objects.equal((Object) null, (Object) null);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, null, null);
    }

    @zzda(zza = 1)
    @Nullable
    public final zzmg zza() {
        return this.zza;
    }

    @zzda(zza = 2)
    @Nullable
    public final Integer zzb() {
        return this.zzb;
    }
}
