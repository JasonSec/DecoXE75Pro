package com.tplink.tpm5.component.quicksetup.adapter;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import java.util.Comparator;

public final /* synthetic */ class a1 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b1 f76317a;

    public /* synthetic */ a1(b1 b1Var) {
        this.f76317a = b1Var;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f76317a.k((TssDeviceBean) obj, (TssDeviceBean) obj2);
    }
}
