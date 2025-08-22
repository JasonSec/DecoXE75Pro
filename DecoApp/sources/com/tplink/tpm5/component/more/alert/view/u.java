package com.tplink.tpm5.component.more.alert.view;

import com.tplink.nbu.bean.notification.NotificationClientBean;
import com.tplink.tpm5.component.more.alert.view.ConnectionAlertDetailFragment;

public final /* synthetic */ class u implements ConnectionAlertDetailFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ KnownDeviceAlertsActivity f61163a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f61164b;

    public /* synthetic */ u(KnownDeviceAlertsActivity knownDeviceAlertsActivity, boolean z10) {
        this.f61163a = knownDeviceAlertsActivity;
        this.f61164b = z10;
    }

    public final void a(NotificationClientBean notificationClientBean) {
        this.f61163a.J2(this.f61164b, notificationClientBean);
    }
}
