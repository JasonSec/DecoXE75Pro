package com.tplink.tpm5.component.quicksetup.view.tss.step.location;

import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasSelectFragment;

public final /* synthetic */ class b implements MeshReOnboardingAliasSelectFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshTssLocationFragment f78484a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DiscoveredDeviceAliasBean f78485b;

    public /* synthetic */ b(MeshTssLocationFragment meshTssLocationFragment, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.f78484a = meshTssLocationFragment;
        this.f78485b = discoveredDeviceAliasBean;
    }

    public final void a(QsNickNameBean qsNickNameBean) {
        this.f78484a.c2(this.f78485b, qsNickNameBean);
    }
}
