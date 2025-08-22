package com.tplink.tpm5.component.more.wireless.viewmodel;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import ol.g;

public final /* synthetic */ class m1 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r1 f71824a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f71825b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f71826c;

    public /* synthetic */ m1(r1 r1Var, String str, String str2) {
        this.f71824a = r1Var;
        this.f71825b = str;
        this.f71826c = str2;
    }

    public final void accept(Object obj) {
        this.f71824a.t2(this.f71825b, this.f71826c, (WirelessInfoBean) obj);
    }
}
