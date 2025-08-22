package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Set;
import javax.annotation.CheckForNull;

public abstract class zzbq extends zzbi implements Set {
    @CheckForNull
    private transient zzbn zza;

    zzbq() {
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        return zzco.zza(this);
    }

    /* renamed from: zzd */
    public abstract zzcr iterator();

    public final zzbn zzf() {
        zzbn zzbn = this.zza;
        if (zzbn != null) {
            return zzbn;
        }
        zzbn zzg = zzg();
        this.zza = zzg;
        return zzg;
    }

    /* access modifiers changed from: package-private */
    public zzbn zzg() {
        Object[] array = toArray();
        int i10 = zzbn.zzd;
        return zzbn.zzg(array, array.length);
    }
}
