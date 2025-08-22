package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import sun.misc.Unsafe;

final class zbxi extends zbxj {
    zbxi(Unsafe unsafe) {
        super(unsafe);
    }

    public final double zba(Object obj, long j10) {
        return Double.longBitsToDouble(this.zba.getLong(obj, j10));
    }

    public final float zbb(Object obj, long j10) {
        return Float.intBitsToFloat(this.zba.getInt(obj, j10));
    }

    public final void zbc(Object obj, long j10, boolean z10) {
        if (zbxk.zbb) {
            zbxk.zbD(obj, j10, r3 ? (byte) 1 : 0);
        } else {
            zbxk.zbE(obj, j10, r3 ? (byte) 1 : 0);
        }
    }

    public final void zbd(Object obj, long j10, byte b10) {
        if (zbxk.zbb) {
            zbxk.zbD(obj, j10, b10);
        } else {
            zbxk.zbE(obj, j10, b10);
        }
    }

    public final void zbe(Object obj, long j10, double d10) {
        this.zba.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    public final void zbf(Object obj, long j10, float f10) {
        this.zba.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    public final boolean zbg(Object obj, long j10) {
        return zbxk.zbb ? zbxk.zbt(obj, j10) : zbxk.zbu(obj, j10);
    }
}
