package com.tplink.tpm5.component.account.notify.view;

import com.tplink.tpm5.component.account.notify.bean.AdvancedNotifyInfoBean;
import com.tplink.tpm5.component.account.notify.view.NotificationSelectDeviceFragment;
import java.util.List;

public final /* synthetic */ class e implements NotificationSelectDeviceFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NotificationSettingActivity f58750a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdvancedNotifyInfoBean f58751b;

    public /* synthetic */ e(NotificationSettingActivity notificationSettingActivity, AdvancedNotifyInfoBean advancedNotifyInfoBean) {
        this.f58750a = notificationSettingActivity;
        this.f58751b = advancedNotifyInfoBean;
    }

    public final void a(List list) {
        this.f58750a.f3(this.f58751b, list);
    }
}
