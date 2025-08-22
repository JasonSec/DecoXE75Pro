package com.tplink.tpm5.component.parentalcontrol.tm.viewmodel;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import ol.g;

public final /* synthetic */ class d0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f76214a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OwnerBean f76215b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f76216c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Integer f76217d;

    public /* synthetic */ d0(f0 f0Var, OwnerBean ownerBean, String str, Integer num) {
        this.f76214a = f0Var;
        this.f76215b = ownerBean;
        this.f76216c = str;
        this.f76217d = num;
    }

    public final void accept(Object obj) {
        this.f76214a.a0(this.f76215b, this.f76216c, this.f76217d, (OwnerBean) obj);
    }
}
