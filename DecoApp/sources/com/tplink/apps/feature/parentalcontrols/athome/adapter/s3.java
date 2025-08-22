package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.v3;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.util.accessibility.g;
import gm.a;

public final /* synthetic */ class s3 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v3.b f36028a;

    public /* synthetic */ s3(v3.b bVar) {
        this.f36028a = bVar;
    }

    public final Object invoke() {
        return g.s(this.f36028a.I.f47470c.getTitle().getText().toString(), this.f36028a.I.b().getContext().getString(c.h.mp_hs_parent_control_mac_address) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f36028a.I.f47470c.getContent().getText().toString().replace("-", ""));
    }
}
