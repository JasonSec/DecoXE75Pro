package com.google.android.gms.internal.mlkit_vision_barcode;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

public final class zzqv {
    private final zzcd zza;

    /* synthetic */ zzqv(zzqt zzqt, zzqu zzqu) {
        this.zza = zzqt.zza;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzqv)) {
            return false;
        }
        return Objects.equal(this.zza, ((zzqv) obj).zza);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza);
    }

    @zzdk(zza = 1)
    @Nullable
    public final zzcd zza() {
        return this.zza;
    }
}
