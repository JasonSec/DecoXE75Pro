package com.tplink.tpm5.component.quicksetup.view.tss.step.controller.setup;

import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasSelectFragment;

public final /* synthetic */ class b implements MeshReOnboardingAliasSelectFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EasyMeshTssAliasInfoFragment f78447a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DiscoveredDeviceAliasBean f78448b;

    public /* synthetic */ b(EasyMeshTssAliasInfoFragment easyMeshTssAliasInfoFragment, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.f78447a = easyMeshTssAliasInfoFragment;
        this.f78448b = discoveredDeviceAliasBean;
    }

    public final void a(QsNickNameBean qsNickNameBean) {
        this.f78447a.K2(this.f78448b, qsNickNameBean);
    }
}
