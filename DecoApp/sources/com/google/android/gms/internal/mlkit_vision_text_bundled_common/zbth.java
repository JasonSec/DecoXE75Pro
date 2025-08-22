package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

public abstract class zbth implements Iterable, Serializable {
    private static final Comparator zba = new zbsy();
    public static final zbth zbb = new zbte(zbuu.zbd);
    private static final zbtg zbd = new zbtg((zbtf) null);
    private int zbc = 0;

    static {
        int i10 = zbsp.zba;
    }

    zbth() {
    }

    static int zbj(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        } else if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        } else {
            throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
        }
    }

    public static zbth zbl(byte[] bArr, int i10, int i11) {
        zbj(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new zbte(bArr2);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i10 = this.zbc;
        if (i10 == 0) {
            int zbd2 = zbd();
            i10 = zbe(zbd2, 0, zbd2);
            if (i10 == 0) {
                i10 = 1;
            }
            this.zbc = i10;
        }
        return i10;
    }

    public final /* synthetic */ Iterator iterator() {
        return new zbsx(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(zbd());
        objArr[2] = zbd() <= 50 ? zbwy.zba(this) : zbwy.zba(zbf(0, 47)).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract byte zba(int i10);

    /* access modifiers changed from: package-private */
    public abstract byte zbb(int i10);

    public abstract int zbd();

    /* access modifiers changed from: protected */
    public abstract int zbe(int i10, int i11, int i12);

    public abstract zbth zbf(int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract String zbg(Charset charset);

    /* access modifiers changed from: package-private */
    public abstract void zbh(zbsw zbsw) throws IOException;

    public abstract boolean zbi();

    /* access modifiers changed from: protected */
    public final int zbk() {
        return this.zbc;
    }

    public final String zbm(Charset charset) {
        return zbd() == 0 ? "" : zbg(charset);
    }
}
