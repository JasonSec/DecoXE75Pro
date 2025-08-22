package com.tplink.tpm5.component.parentalcontrol.tm.viewmodel;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import ol.g;

public final /* synthetic */ class q implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f76281a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f76282b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f76283c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Integer f76284d;

    public /* synthetic */ q(f0 f0Var, OwnerBean ownerBean, String str, Integer num) {
        this.f76281a = f0Var;
        this.f76282b = ownerBean;
        this.f76283c = str;
        this.f76284d = num;
    }

    public final void accept(Object obj) {
        this.f76281a.c0(this.f76282b, this.f76283c, this.f76284d, (Throwable) obj);
    }
}
