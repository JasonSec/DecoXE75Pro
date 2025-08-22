package com.tplink.tpm5.component.quicksetup.view.common.alias;

import android.content.DialogInterface;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;

public final /* synthetic */ class q implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshDeviceAliasInfoBaseFragment f77866a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DiscoveredDeviceAliasBean f77867b;

    public /* synthetic */ q(MeshDeviceAliasInfoBaseFragment meshDeviceAliasInfoBaseFragment, DiscoveredDeviceAliasBean discoveredDeviceAliasBean) {
        this.f77866a = meshDeviceAliasInfoBaseFragment;
        this.f77867b = discoveredDeviceAliasBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f77866a.q2(this.f77867b, dialogInterface, i10);
    }
}
