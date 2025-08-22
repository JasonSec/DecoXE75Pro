package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineViewModel;

public final class zbacz extends zbuk implements zbvy {
    /* access modifiers changed from: private */
    public static final zbacz zbb;
    private int zbd;
    private float zbe;
    private float zbf;
    private float zbg;
    private int zbh = WirelessExamineViewModel.PING_TEST_TIMEOUT;
    private int zbi;
    private float zbj;

    static {
        zbacz zbacz = new zbacz();
        zbb = zbacz;
        zbuk.zbD(zbacz.class, zbacz);
    }

    private zbacz() {
    }

    /* access modifiers changed from: protected */
    public final Object zbb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zbuk.zbA(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ဌ\u0003\u0005ဌ\u0004\u0006ခ\u0005", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", zbacx.zba, "zbi", zbacy.zba, "zbj"});
        } else if (i11 == 3) {
            return new zbacz();
        } else {
            if (i11 == 4) {
                return new zbacw((zbacn) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zbb;
        }
    }
}
