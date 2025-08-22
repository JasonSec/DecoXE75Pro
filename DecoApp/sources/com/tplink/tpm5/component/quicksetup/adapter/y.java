package com.tplink.tpm5.component.quicksetup.adapter;

import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class y implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f76449a;

    public /* synthetic */ y(e eVar) {
        this.f76449a = eVar;
    }

    public final Object invoke() {
        return g.s((String) this.f76449a.T().getTitle().getText(), this.f76449a.T().getContext().getString(R.string.talkback_unselected));
    }
}
