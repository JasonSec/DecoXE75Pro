package com.tplink.tpm5.component.antivirus.tm.adapter;

import android.content.Context;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class u implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f59905a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f59906b;

    public /* synthetic */ u(Context context, String str) {
        this.f59905a = context;
        this.f59906b = str;
    }

    public final Object invoke() {
        return g.s(this.f59905a.getString(R.string.common_remove), this.f59906b);
    }
}
