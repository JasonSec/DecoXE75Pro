package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.tplink.design.util.accessibility.g;
import g8.i0;
import gm.a;

public final /* synthetic */ class z implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i0 f36125a;

    public /* synthetic */ z(i0 i0Var) {
        this.f36125a = i0Var;
    }

    public final Object invoke() {
        return g.s(this.f36125a.getRoot().getTitle().getText().toString(), this.f36125a.getRoot().getContent().getText().toString());
    }
}
