package com.tplink.tpm5.component.network.qos.adpater;

import com.tplink.tpm5.component.network.qos.bean.QoSModeBean;
import gm.a;

public final /* synthetic */ class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QoSModeBean f74284a;

    public /* synthetic */ d(QoSModeBean qoSModeBean) {
        this.f74284a = qoSModeBean;
    }

    public final Object invoke() {
        return Boolean.valueOf(this.f74284a.isSelect());
    }
}
