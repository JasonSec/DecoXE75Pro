package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

@Deprecated
public final class zzhd extends AbstractList implements RandomAccess, zzew {
    /* access modifiers changed from: private */
    public final zzew zza;

    public zzhd(zzew zzew) {
        this.zza = zzew;
    }

    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return ((zzev) this.zza).get(i10);
    }

    public final Iterator iterator() {
        return new zzhc(this);
    }

    public final ListIterator listIterator(int i10) {
        return new zzhb(this, i10);
    }

    public final int size() {
        return this.zza.size();
    }

    public final zzew zze() {
        return this;
    }

    public final Object zzf(int i10) {
        return this.zza.zzf(i10);
    }

    public final List zzh() {
        return this.zza.zzh();
    }
}
