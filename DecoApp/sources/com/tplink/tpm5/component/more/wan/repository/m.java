package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.tpm5.component.more.wan.repository.bo.InternetProfileInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.MultiWanProfileBean;
import ol.o;

public final /* synthetic */ class m implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f70462a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MultiWanProfileBean f70463b;

    public /* synthetic */ m(s sVar, MultiWanProfileBean multiWanProfileBean) {
        this.f70462a = sVar;
        this.f70463b = multiWanProfileBean;
    }

    public final Object apply(Object obj) {
        return this.f70462a.b0(this.f70463b, (InternetProfileInfoBean) obj);
    }
}
