package com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting;

import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasSelectFragment;

public final /* synthetic */ class e implements MeshReOnboardingAliasSelectFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshReOnboardingAliasInfoFragment f78232a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DiscoveredDeviceAliasBean f78233b;

    public /* synthetic */ e(MeshReOnboardingAliasInfoFragment meshReOnboardingAliasInfoFragment, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.f78232a = meshReOnboardingAliasInfoFragment;
        this.f78233b = discoveredDeviceAliasBean;
    }

    public final void a(QsNickNameBean qsNickNameBean) {
        this.f78232a.I2(this.f78233b, qsNickNameBean);
    }
}
