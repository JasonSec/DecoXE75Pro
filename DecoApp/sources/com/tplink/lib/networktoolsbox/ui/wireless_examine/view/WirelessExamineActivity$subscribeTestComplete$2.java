package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class WirelessExamineActivity$subscribeTestComplete$2 extends FunctionReferenceImpl implements l<Boolean, d1> {
    WirelessExamineActivity$subscribeTestComplete$2(Object obj) {
        super(1, obj, WirelessExamineActivity.class, "observeSafeTestComplete", "observeSafeTestComplete(Z)V", 0);
    }

    public final void i(boolean z10) {
        ((WirelessExamineActivity) this.receiver).k4(z10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i(((Boolean) obj).booleanValue());
        return d1.f92397a;
    }
}
