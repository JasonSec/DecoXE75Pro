package com.google.android.gms.internal.mlkit_vision_barcode;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

public final class zzmq {
    private final zzmo zza;
    private final Integer zzb;
    private final Integer zzc = null;
    private final Boolean zzd = null;

    /* synthetic */ zzmq(zzmn zzmn, zzmp zzmp) {
        this.zza = zzmn.zza;
        this.zzb = zzmn.zzb;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzmq)) {
            return false;
        }
        zzmq zzmq = (zzmq) obj;
        return Objects.equal(this.zza, zzmq.zza) && Objects.equal(this.zzb, zzmq.zzb) && Objects.equal((Object) null, (Object) null) && Objects.equal((Object) null, (Object) null);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, null, null);
    }

    @zzdk(zza = 1)
    @Nullable
    public final zzmo zza() {
        return this.zza;
    }

    @zzdk(zza = 2)
    @Nullable
    public final Integer zzb() {
        return this.zzb;
    }
}
