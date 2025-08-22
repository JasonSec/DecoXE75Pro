package com.tplink.libtpinappmessaging.utils;

import android.webkit.ValueCallback;
import gm.l;

public final /* synthetic */ class r implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f55697a;

    public /* synthetic */ r(l lVar) {
        this.f55697a = lVar;
    }

    public final void onReceiveValue(Object obj) {
        s.t(this.f55697a, (String) obj);
    }
}
