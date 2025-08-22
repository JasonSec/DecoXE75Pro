package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import javax.annotation.CheckForNull;

abstract class zzao extends zzaq implements Serializable {
    /* access modifiers changed from: private */
    public transient Map zza;
    /* access modifiers changed from: private */
    public transient int zzb;

    protected zzao(Map map) {
        if (map.isEmpty()) {
            this.zza = map;
            return;
        }
        throw new IllegalArgumentException();
    }

    static /* bridge */ /* synthetic */ void zzk(zzao zzao, Object obj) {
        Object obj2;
        Map map = zzao.zza;
        map.getClass();
        try {
            obj2 = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            zzao.zzb -= size;
        }
    }

    /* access modifiers changed from: package-private */
    public abstract Collection zza();

    /* access modifiers changed from: package-private */
    public Collection zzb(Object obj, Collection collection) {
        throw null;
    }

    public final Collection zze(Object obj) {
        Collection collection = (Collection) this.zza.get(obj);
        if (collection == null) {
            collection = zza();
        }
        return zzb(obj, collection);
    }

    /* access modifiers changed from: package-private */
    public final List zzf(Object obj, List list, @CheckForNull zzal zzal) {
        return list instanceof RandomAccess ? new zzaj(this, obj, list, zzal) : new zzan(this, obj, list, zzal);
    }

    /* access modifiers changed from: package-private */
    public final Map zzh() {
        return new zzag(this, this.zza);
    }

    /* access modifiers changed from: package-private */
    public final Set zzi() {
        return new zzai(this, this.zza);
    }

    public final void zzl() {
        for (Collection clear : this.zza.values()) {
            clear.clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    public final boolean zzm(Object obj, Object obj2) {
        Collection collection = (Collection) this.zza.get(obj);
        if (collection == null) {
            Collection zza2 = zza();
            if (zza2.add(obj2)) {
                this.zzb++;
                this.zza.put(obj, zza2);
                return true;
            }
            throw new AssertionError("New Collection violated the Collection spec");
        } else if (!collection.add(obj2)) {
            return false;
        } else {
            this.zzb++;
            return true;
        }
    }
}
