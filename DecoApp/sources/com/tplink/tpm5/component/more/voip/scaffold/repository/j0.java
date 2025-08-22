package com.tplink.tpm5.component.more.voip.scaffold.repository;

import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPMultiWanProfileBean;
import com.tplink.tpm5.component.more.wan.repository.bo.InternetProfileInfoBean;
import ol.o;

public final /* synthetic */ class j0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v0 f68825a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VoIPMultiWanProfileBean f68826b;

    public /* synthetic */ j0(v0 v0Var, VoIPMultiWanProfileBean voIPMultiWanProfileBean) {
        this.f68825a = v0Var;
        this.f68826b = voIPMultiWanProfileBean;
    }

    public final Object apply(Object obj) {
        return this.f68825a.v0(this.f68826b, (InternetProfileInfoBean) obj);
    }
}
