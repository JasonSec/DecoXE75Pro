package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public final class zbvd extends zbso implements RandomAccess, zbve {
    @Deprecated
    public static final zbve zba;
    private static final zbvd zbb;
    private final List zbc;

    static {
        zbvd zbvd = new zbvd(false);
        zbb = zbvd;
        zba = zbvd;
    }

    public zbvd() {
        this(10);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zbvd(int i10) {
        super(true);
        ArrayList arrayList = new ArrayList(i10);
        this.zbc = arrayList;
    }

    private zbvd(ArrayList arrayList) {
        super(true);
        this.zbc = arrayList;
    }

    private zbvd(boolean z10) {
        super(false);
        this.zbc = Collections.emptyList();
    }

    private static String zbi(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof zbth ? ((zbth) obj).zbm(zbuu.zbb) : zbuu.zbd((byte[]) obj);
    }

    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        zba();
        this.zbc.add(i10, (String) obj);
        this.modCount++;
    }

    public final boolean addAll(int i10, Collection collection) {
        zba();
        if (collection instanceof zbve) {
            collection = ((zbve) collection).zbh();
        }
        boolean addAll = this.zbc.addAll(i10, collection);
        this.modCount++;
        return addAll;
    }

    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    public final void clear() {
        zba();
        this.zbc.clear();
        this.modCount++;
    }

    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        zba();
        Object remove = this.zbc.remove(i10);
        this.modCount++;
        return zbi(remove);
    }

    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        zba();
        return zbi(this.zbc.set(i10, (String) obj));
    }

    public final int size() {
        return this.zbc.size();
    }

    public final /* bridge */ /* synthetic */ zbut zbd(int i10) {
        if (i10 >= size()) {
            ArrayList arrayList = new ArrayList(i10);
            arrayList.addAll(this.zbc);
            return new zbvd(arrayList);
        }
        throw new IllegalArgumentException();
    }

    public final zbve zbe() {
        return zbc() ? new zbxf(this) : this;
    }

    public final Object zbf(int i10) {
        return this.zbc.get(i10);
    }

    /* renamed from: zbg */
    public final String get(int i10) {
        Object obj = this.zbc.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zbth) {
            zbth zbth = (zbth) obj;
            String zbm = zbth.zbm(zbuu.zbb);
            if (zbth.zbi()) {
                this.zbc.set(i10, zbm);
            }
            return zbm;
        }
        byte[] bArr = (byte[]) obj;
        String zbd = zbuu.zbd(bArr);
        if (zbxp.zbd(bArr)) {
            this.zbc.set(i10, zbd);
        }
        return zbd;
    }

    public final List zbh() {
        return Collections.unmodifiableList(this.zbc);
    }
}
