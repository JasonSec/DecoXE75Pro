package com.tplink.tpm5.component.network.client.viewmodel;

import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import java.util.Comparator;

public final /* synthetic */ class p3 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b4 f73107a;

    public /* synthetic */ p3(b4 b4Var) {
        this.f73107a = b4Var;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f73107a.I((NetworkDeviceBean) obj, (NetworkDeviceBean) obj2);
    }
}
