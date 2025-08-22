package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

public final class zbbe extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbbe zbb;
    private boolean zbA;
    private zbbd zbB;
    private int zbd;
    private String zbe = "";
    private String zbf = "";
    private boolean zbg;
    private zbpi zbh;
    private boolean zbi;
    private int zbj;
    private boolean zbk;
    private boolean zbl;
    private float zbm;
    private float zbn;
    private boolean zbo;
    private boolean zbp;
    private boolean zbq = true;
    private boolean zbr = true;
    private boolean zbs;
    private int zbt;
    private boolean zbu;
    private float zbv = 0.75f;
    private boolean zbw;
    private zbpt zbx;
    private boolean zby;
    private int zbz;

    static {
        zbbe zbbe = new zbbe();
        zbb = zbbe;
        zbuk.zbD(zbbe.class, zbbe);
    }

    private zbbe() {
    }

    public static zbbb zba() {
        return (zbbb) zbb.zbq();
    }

    static /* synthetic */ void zbd(zbbe zbbe, String str) {
        zbbe.zbd |= 1;
        zbbe.zbe = str;
    }

    static /* synthetic */ void zbe(zbbe zbbe, String str) {
        zbbe.zbd |= 2;
        zbbe.zbf = str;
    }

    static /* synthetic */ void zbf(zbbe zbbe, boolean z10) {
        zbbe.zbd |= 4;
        zbbe.zbg = true;
    }

    static /* synthetic */ void zbg(zbbe zbbe, zbpi zbpi) {
        zbpi.getClass();
        zbbe.zbh = zbpi;
        zbbe.zbd |= 8;
    }

    static /* synthetic */ void zbh(zbbe zbbe, boolean z10) {
        zbbe.zbd |= 16;
        zbbe.zbi = true;
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0018\u0000\u0001\u0001\u0019\u0018\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ခ\b\u0004ဇ\u0006\u0005ခ\t\u0006ဇ\u0007\bင\u0015\tင\u0005\nဇ\n\u000bဇ\u000b\fဇ\f\rဇ\r\u000eဇ\u000e\u000fင\u000f\u0010ဇ\u0010\u0011ခ\u0011\u0012ဇ\u0012\u0013ဉ\u0013\u0014ဇ\u0002\u0015ဉ\u0017\u0016ဇ\u0016\u0017ဉ\u0003\u0018ဇ\u0004\u0019ဇ\u0014", new Object[]{"zbd", "zbe", "zbf", "zbm", "zbk", "zbn", "zbl", "zbz", "zbj", "zbo", "zbp", "zbq", "zbr", "zbs", "zbt", "zbu", "zbv", "zbw", "zbx", "zbg", "zbB", "zbA", "zbh", "zbi", "zby"});
        } else if (i11 == 3) {
            return new zbbe();
        } else {
            if (i11 == 4) {
                return new zbbb((zbba) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
