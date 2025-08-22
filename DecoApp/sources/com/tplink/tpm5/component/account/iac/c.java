package com.tplink.tpm5.component.account.iac;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.tpm5.component.parentalcontrol.avira.onthego.repository.NbuKidShieldCloudRepository;
import ol.g;

public final /* synthetic */ class c implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NbuKidShieldCloudRepository f58511a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f58512b;

    public /* synthetic */ c(NbuKidShieldCloudRepository nbuKidShieldCloudRepository, String str) {
        this.f58511a = nbuKidShieldCloudRepository;
        this.f58512b = str;
    }

    public final void accept(Object obj) {
        g.o(this.f58511a, this.f58512b, (CanaryUserStatus) obj);
    }
}
