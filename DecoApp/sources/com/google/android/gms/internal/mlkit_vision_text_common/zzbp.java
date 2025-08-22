package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.mlkit.common.sdkinternal.n;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

public abstract class zzbp implements Map, Serializable {
    @CheckForNull
    private transient zzbq zza;
    @CheckForNull
    private transient zzbq zzb;
    @CheckForNull
    private transient zzbi zzc;

    zzbp() {
    }

    public static zzbp zzc(Object obj, Object obj2) {
        zzat.zzb("optional-module-barcode", n.f26464c);
        return zzcm.zzg(1, new Object[]{"optional-module-barcode", n.f26464c}, (zzbo) null);
    }

    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public final boolean containsKey(@CheckForNull Object obj) {
        return get(obj) != null;
    }

    public final boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return entrySet().equals(((Map) obj).entrySet());
    }

    @CheckForNull
    public abstract Object get(@CheckForNull Object obj);

    @CheckForNull
    public final Object getOrDefault(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    public final int hashCode() {
        return zzco.zza(entrySet());
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final /* bridge */ /* synthetic */ Set keySet() {
        zzbq zzbq = this.zzb;
        if (zzbq != null) {
            return zzbq;
        }
        zzbq zze = zze();
        this.zzb = zze;
        return zze;
    }

    @CheckForNull
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @CheckForNull
    @Deprecated
    public final Object remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        zzat.zza(size, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    public abstract zzbi zza();

    /* renamed from: zzb */
    public final zzbi values() {
        zzbi zzbi = this.zzc;
        if (zzbi != null) {
            return zzbi;
        }
        zzbi zza2 = zza();
        this.zzc = zza2;
        return zza2;
    }

    /* access modifiers changed from: package-private */
    public abstract zzbq zzd();

    /* access modifiers changed from: package-private */
    public abstract zzbq zze();

    /* renamed from: zzf */
    public final zzbq entrySet() {
        zzbq zzbq = this.zza;
        if (zzbq != null) {
            return zzbq;
        }
        zzbq zzd = zzd();
        this.zza = zzd;
        return zzd;
    }
}
