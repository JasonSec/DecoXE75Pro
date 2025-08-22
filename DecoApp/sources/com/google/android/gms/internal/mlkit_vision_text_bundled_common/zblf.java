package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

final class zblf extends zbkz {
    static final zbkz zba = new zblf(new Object[0], 0);
    final transient Object[] zbb;
    private final transient int zbc;

    zblf(Object[] objArr, int i10) {
        this.zbb = objArr;
        this.zbc = i10;
    }

    public final Object get(int i10) {
        zbkl.zba(i10, this.zbc, "index");
        Object obj = this.zbb[i10];
        obj.getClass();
        return obj;
    }

    public final int size() {
        return this.zbc;
    }

    /* access modifiers changed from: package-private */
    public final int zba(Object[] objArr, int i10) {
        System.arraycopy(this.zbb, 0, objArr, 0, this.zbc);
        return this.zbc;
    }

    /* access modifiers changed from: package-private */
    public final int zbb() {
        return this.zbc;
    }

    /* access modifiers changed from: package-private */
    public final int zbc() {
        return 0;
    }

    /* access modifiers changed from: package-private */
    public final Object[] zbe() {
        return this.zbb;
    }
}
