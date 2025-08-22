package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

abstract class zzaq implements zzcf {
    @CheckForNull
    private transient Set zza;
    @CheckForNull
    private transient Map zzb;

    zzaq() {
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzcf)) {
            return false;
        }
        return zzn().equals(((zzcf) obj).zzn());
    }

    public final int hashCode() {
        return zzn().hashCode();
    }

    public final String toString() {
        return zzn().toString();
    }

    /* access modifiers changed from: package-private */
    public abstract Map zzh();

    /* access modifiers changed from: package-private */
    public abstract Set zzi();

    public boolean zzm(Object obj, Object obj2) {
        throw null;
    }

    public final Map zzn() {
        Map map = this.zzb;
        if (map != null) {
            return map;
        }
        Map zzh = zzh();
        this.zzb = zzh;
        return zzh;
    }

    public final Set zzo() {
        Set set = this.zza;
        if (set != null) {
            return set;
        }
        Set zzi = zzi();
        this.zza = zzi;
        return zzi;
    }
}
