package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshIPTVPortMainDeviceFragment;
import java.util.List;

public final /* synthetic */ class h2 implements MeshIPTVPortMainDeviceFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshVlanSettingFragment f77549a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f77550b;

    public /* synthetic */ h2(MeshVlanSettingFragment meshVlanSettingFragment, List list) {
        this.f77549a = meshVlanSettingFragment;
        this.f77550b = list;
    }

    public final void a(DevicePortItem devicePortItem) {
        this.f77549a.N4(this.f77550b, devicePortItem);
    }
}
