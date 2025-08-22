package com.tplink.tpm5.component.account.security.viewmodel;

import com.tplink.cloud.bean.common.CloudResult;
import ol.g;

public final /* synthetic */ class t implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f58999a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f59000b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f59001c;

    public /* synthetic */ t(u uVar, int i10, String str) {
        this.f58999a = uVar;
        this.f59000b = i10;
        this.f59001c = str;
    }

    public final void accept(Object obj) {
        this.f58999a.k(this.f59000b, this.f59001c, (CloudResult) obj);
    }
}
