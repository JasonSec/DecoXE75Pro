package com.tplink.tpm5.component.quicksetup.view.common.alias;

import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasSelectFragment;

public final /* synthetic */ class c implements MeshReOnboardingAliasSelectFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshDeviceAliasInfoBaseFragment f77853a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DiscoveredDeviceAliasBean f77854b;

    public /* synthetic */ c(MeshDeviceAliasInfoBaseFragment meshDeviceAliasInfoBaseFragment, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.f77853a = meshDeviceAliasInfoBaseFragment;
        this.f77854b = discoveredDeviceAliasBean;
    }

    public final void a(QsNickNameBean qsNickNameBean) {
        this.f77853a.p2(this.f77854b, qsNickNameBean);
    }
}
