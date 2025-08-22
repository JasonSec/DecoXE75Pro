package com.tplink.tpm5.component.quicksetup.view.common.alias;

import android.view.MenuItem;
import androidx.appcompat.widget.q0;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;

public final /* synthetic */ class k implements q0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshDeviceAliasInfoBaseFragment f77861a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DiscoveredDeviceAliasBean f77862b;

    public /* synthetic */ k(MeshDeviceAliasInfoBaseFragment meshDeviceAliasInfoBaseFragment, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.f77861a = meshDeviceAliasInfoBaseFragment;
        this.f77862b = discoveredDeviceAliasBean;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f77861a.s2(this.f77862b, menuItem);
    }
}
