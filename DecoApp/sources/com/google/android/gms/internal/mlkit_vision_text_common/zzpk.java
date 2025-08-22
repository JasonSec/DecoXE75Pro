package com.google.android.gms.internal.mlkit_vision_text_common;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

public final class zzpk {
    private final zzpi zza;
    private final Boolean zzb = null;
    private final String zzc = null;

    /* synthetic */ zzpk(zzph zzph, zzpj zzpj) {
        this.zza = zzph.zza;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof zzpk) && Objects.equal(this.zza, ((zzpk) obj).zza) && Objects.equal((Object) null, (Object) null) && Objects.equal((Object) null, (Object) null);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, null);
    }

    @zzda(zza = 3)
    @Nullable
    public final zzpi zza() {
        return this.zza;
    }
}
