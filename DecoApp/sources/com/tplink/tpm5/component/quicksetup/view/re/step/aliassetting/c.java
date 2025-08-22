package com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;

public final /* synthetic */ class c implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshReOnboardingAliasInfoFragment f78228a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DiscoveredDeviceAliasBean f78229b;

    public /* synthetic */ c(MeshReOnboardingAliasInfoFragment meshReOnboardingAliasInfoFragment, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.f78228a = meshReOnboardingAliasInfoFragment;
        this.f78229b = discoveredDeviceAliasBean;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f78228a.L2(this.f78229b, menuItem);
    }
}
