package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.n;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

public abstract class zzau implements Map, Serializable {
    @CheckForNull
    private transient zzav zza;
    @CheckForNull
    private transient zzav zzb;
    @CheckForNull
    private transient zzan zzc;

    zzau() {
    }

    public static zzau zzc(Object obj, Object obj2) {
        zzai.zza("optional-module-barcode", n.f26464c);
        return zzbc.zzg(1, new Object[]{"optional-module-barcode", n.f26464c}, (zzat) null);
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
        return zzbd.zza(entrySet());
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final /* bridge */ /* synthetic */ Set keySet() {
        zzav zzav = this.zzb;
        if (zzav != null) {
            return zzav;
        }
        zzav zze = zze();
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
        if (size >= 0) {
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
        throw new IllegalArgumentException("size cannot be negative but was: " + size);
    }

    /* access modifiers changed from: package-private */
    public abstract zzan zza();

    /* renamed from: zzb */
    public final zzan values() {
        zzan zzan = this.zzc;
        if (zzan != null) {
            return zzan;
        }
        zzan zza2 = zza();
        this.zzc = zza2;
        return zza2;
    }

    /* access modifiers changed from: package-private */
    public abstract zzav zzd();

    /* access modifiers changed from: package-private */
    public abstract zzav zze();

    /* renamed from: zzf */
    public final zzav entrySet() {
        zzav zzav = this.zza;
        if (zzav != null) {
            return zzav;
        }
        zzav zzd = zzd();
        this.zza = zzd;
        return zzd;
    }
}
