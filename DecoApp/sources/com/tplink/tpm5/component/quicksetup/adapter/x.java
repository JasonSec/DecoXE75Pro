package com.tplink.tpm5.component.quicksetup.adapter;

import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class x implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f76446a;

    public /* synthetic */ x(e eVar) {
        this.f76446a = eVar;
    }

    public final Object invoke() {
        return g.s((String) this.f76446a.T().getTitle().getText(), (String) this.f76446a.T().getContent().getText(), this.f76446a.T().getContext().getString(R.string.talkback_selected));
    }
}
