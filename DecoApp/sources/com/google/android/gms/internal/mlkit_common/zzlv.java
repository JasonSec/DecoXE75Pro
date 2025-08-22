package com.google.android.gms.internal.mlkit_common;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

public final class zzlv {
    private final zzlr zza;
    private final zzlt zzb = null;
    private final zzlt zzc = null;
    private final Boolean zzd = null;

    /* synthetic */ zzlv(zzls zzls, zzlu zzlu) {
        this.zza = zzls.zza;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof zzlv) && Objects.equal(this.zza, ((zzlv) obj).zza) && Objects.equal((Object) null, (Object) null) && Objects.equal((Object) null, (Object) null) && Objects.equal((Object) null, (Object) null);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, null, null, null);
    }

    @zzbo(zza = 1)
    @Nullable
    public final zzlr zza() {
        return this.zza;
    }
}
