package com.tplink.tpm5.component.network.client.viewmodel;

import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import java.util.Comparator;

public final /* synthetic */ class r3 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b4 f73125a;

    public /* synthetic */ r3(b4 b4Var) {
        this.f73125a = b4Var;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f73125a.D((NetworkDeviceBean) obj, (NetworkDeviceBean) obj2);
    }
}
