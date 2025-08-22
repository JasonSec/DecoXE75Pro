package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.isp;

import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router.MeshIPTVPortMainDeviceFragment;
import java.util.List;

public final /* synthetic */ class x implements MeshIPTVPortMainDeviceFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshWanIspVlanSettingFragment f77627a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f77628b;

    public /* synthetic */ x(MeshWanIspVlanSettingFragment meshWanIspVlanSettingFragment, List list) {
        this.f77627a = meshWanIspVlanSettingFragment;
        this.f77628b = list;
    }

    public final void a(DevicePortItem devicePortItem) {
        this.f77627a.w4(this.f77628b, devicePortItem);
    }
}
