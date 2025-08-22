package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class zbtp extends zbsw {
    public static final /* synthetic */ int zbb = 0;
    private static final Logger zbc = Logger.getLogger(zbtp.class.getName());
    /* access modifiers changed from: private */
    public static final boolean zbd = zbxk.zbx();
    zbtq zba;

    private zbtp() {
    }

    /* synthetic */ zbtp(zbto zbto) {
    }

    public static int zbA(int i10) {
        if ((i10 & -128) == 0) {
            return 1;
        }
        if ((i10 & -16384) == 0) {
            return 2;
        }
        if ((-2097152 & i10) == 0) {
            return 3;
        }
        return (i10 & -268435456) == 0 ? 4 : 5;
    }

    public static int zbB(long j10) {
        int i10;
        if ((-128 & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if ((-34359738368L & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if ((-2097152 & j10) != 0) {
            j10 >>>= 14;
            i10 += 2;
        }
        return (j10 & -16384) != 0 ? i10 + 1 : i10;
    }

    public static zbtp zbC(byte[] bArr, int i10, int i11) {
        return new zbtm(bArr, 0, i11);
    }

    @Deprecated
    static int zbv(int i10, zbvx zbvx, zbwj zbwj) {
        int zbj = ((zbsm) zbvx).zbj(zbwj);
        int zbA = zbA(i10 << 3);
        return zbA + zbA + zbj;
    }

    public static int zbw(int i10) {
        if (i10 >= 0) {
            return zbA(i10);
        }
        return 10;
    }

    public static int zbx(zbvx zbvx) {
        int zbo = zbvx.zbo();
        return zbA(zbo) + zbo;
    }

    static int zby(zbvx zbvx, zbwj zbwj) {
        int zbj = ((zbsm) zbvx).zbj(zbwj);
        return zbA(zbj) + zbj;
    }

    public static int zbz(String str) {
        int i10;
        try {
            i10 = zbxp.zbc(str);
        } catch (zbxo unused) {
            i10 = str.getBytes(zbuu.zbb).length;
        }
        return zbA(i10) + i10;
    }

    public final void zbD() {
        if (zba() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* access modifiers changed from: package-private */
    public final void zbE(String str, zbxo zbxo) throws IOException {
        zbc.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", zbxo);
        byte[] bytes = str.getBytes(zbuu.zbb);
        try {
            int length = bytes.length;
            zbs(length);
            zbm(bytes, 0, length);
        } catch (IndexOutOfBoundsException e10) {
            throw new zbtn(e10);
        }
    }

    public abstract int zba();

    public abstract void zbb(byte b10) throws IOException;

    public abstract void zbd(int i10, boolean z10) throws IOException;

    public abstract void zbe(int i10, zbth zbth) throws IOException;

    public abstract void zbf(zbth zbth) throws IOException;

    public abstract void zbg(int i10, int i11) throws IOException;

    public abstract void zbh(int i10) throws IOException;

    public abstract void zbi(int i10, long j10) throws IOException;

    public abstract void zbj(long j10) throws IOException;

    public abstract void zbk(int i10, int i11) throws IOException;

    public abstract void zbl(int i10) throws IOException;

    public abstract void zbm(byte[] bArr, int i10, int i11) throws IOException;

    public abstract void zbn(zbvx zbvx) throws IOException;

    public abstract void zbo(int i10, String str) throws IOException;

    public abstract void zbp(String str) throws IOException;

    public abstract void zbq(int i10, int i11) throws IOException;

    public abstract void zbr(int i10, int i11) throws IOException;

    public abstract void zbs(int i10) throws IOException;

    public abstract void zbt(int i10, long j10) throws IOException;

    public abstract void zbu(long j10) throws IOException;
}
