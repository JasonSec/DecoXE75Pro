package com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting;

import android.content.DialogInterface;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;

public final /* synthetic */ class q implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshReOnboardingAliasInfoFragment f78252a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DiscoveredDeviceAliasBean f78253b;

    public /* synthetic */ q(MeshReOnboardingAliasInfoFragment meshReOnboardingAliasInfoFragment, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.f78252a = meshReOnboardingAliasInfoFragment;
        this.f78253b = discoveredDeviceAliasBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f78252a.J2(this.f78253b, dialogInterface, i10);
    }
}
