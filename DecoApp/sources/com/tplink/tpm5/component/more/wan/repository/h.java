package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.tpm5.component.more.wan.repository.bo.WanIspResult;
import ol.o;

public final /* synthetic */ class h implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f70449a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WanIspResult f70450b;

    public /* synthetic */ h(s sVar, WanIspResult wanIspResult) {
        this.f70449a = sVar;
        this.f70450b = wanIspResult;
    }

    public final Object apply(Object obj) {
        return this.f70449a.s0(this.f70450b, (Boolean) obj);
    }
}
