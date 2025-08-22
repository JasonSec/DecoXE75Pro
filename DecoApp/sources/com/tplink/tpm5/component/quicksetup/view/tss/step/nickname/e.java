package com.tplink.tpm5.component.quicksetup.view.tss.step.nickname;

import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting.MeshReOnboardingAliasSelectFragment;

public final /* synthetic */ class e implements MeshReOnboardingAliasSelectFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshFastSwitchTssNicknameFragment f78522a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TssDeviceBean f78523b;

    public /* synthetic */ e(MeshFastSwitchTssNicknameFragment meshFastSwitchTssNicknameFragment, TssDeviceBean tssDeviceBean) {
        this.f78522a = meshFastSwitchTssNicknameFragment;
        this.f78523b = tssDeviceBean;
    }

    public final void a(QsNickNameBean qsNickNameBean) {
        this.f78522a.P1(this.f78523b, qsNickNameBean);
    }
}
