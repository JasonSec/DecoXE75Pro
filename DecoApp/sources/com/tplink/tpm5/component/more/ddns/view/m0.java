package com.tplink.tpm5.component.more.ddns.view;

import android.view.View;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;

public final /* synthetic */ class m0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DDNSV3Fragment f62469a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DDNSSettingBean f62470b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f62471c;

    public /* synthetic */ m0(DDNSV3Fragment dDNSV3Fragment, DDNSSettingBean dDNSSettingBean, boolean z10) {
        this.f62469a = dDNSV3Fragment;
        this.f62470b = dDNSSettingBean;
        this.f62471c = z10;
    }

    public final void onClick(View view) {
        this.f62469a.D2(this.f62470b, this.f62471c, view);
    }
}
