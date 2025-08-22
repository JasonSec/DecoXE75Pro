package com.tplink.tpm5.component.more.ddns.view;

import android.view.View;
import android.view.ViewStub;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;

public final /* synthetic */ class e0 implements ViewStub.OnInflateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DDNSV3Fragment f62451a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DDNSSettingBean f62452b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f62453c;

    public /* synthetic */ e0(DDNSV3Fragment dDNSV3Fragment, DDNSSettingBean dDNSSettingBean, boolean z10) {
        this.f62451a = dDNSV3Fragment;
        this.f62452b = dDNSSettingBean;
        this.f62453c = z10;
    }

    public final void onInflate(ViewStub viewStub, View view) {
        this.f62451a.E2(this.f62452b, this.f62453c, viewStub, view);
    }
}
