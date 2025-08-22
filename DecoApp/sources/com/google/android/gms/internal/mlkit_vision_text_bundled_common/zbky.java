package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.util.List;
import javax.annotation.CheckForNull;

final class zbky extends zbkz {
    final transient int zba;
    final transient int zbb;
    final /* synthetic */ zbkz zbc;

    zbky(zbkz zbkz, int i10, int i11) {
        this.zbc = zbkz;
        this.zba = i10;
        this.zbb = i11;
    }

    public final Object get(int i10) {
        zbkl.zba(i10, this.zbb, "index");
        return this.zbc.get(i10 + this.zba);
    }

    public final int size() {
        return this.zbb;
    }

    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public final int zbb() {
        return this.zbc.zbc() + this.zba + this.zbb;
    }

    /* access modifiers changed from: package-private */
    public final int zbc() {
        return this.zbc.zbc() + this.zba;
    }

    /* access modifiers changed from: package-private */
    @CheckForNull
    public final Object[] zbe() {
        return this.zbc.zbe();
    }

    public final zbkz zbf(int i10, int i11) {
        zbkl.zbd(i10, i11, this.zbb);
        zbkz zbkz = this.zbc;
        int i12 = this.zba;
        return zbkz.subList(i10 + i12, i11 + i12);
    }
}
