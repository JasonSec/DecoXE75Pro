package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import java.util.Comparator;

public final /* synthetic */ class y0 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b1 f76450a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f76451b;

    public /* synthetic */ y0(b1 b1Var, Context context) {
        this.f76450a = b1Var;
        this.f76451b = context;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f76450a.m(this.f76451b, (TssDeviceBean) obj, (TssDeviceBean) obj2);
    }
}
