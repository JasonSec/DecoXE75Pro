package com.tplink.tpm5.component.smart.tss.notification;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.notification.h;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.cloud.repository.f;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.MeshScanDeviceActivity;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import java.util.Collections;
import java.util.List;

public class a extends h {

    /* renamed from: d  reason: collision with root package name */
    private static final String f79384d = "TssV2NotificationHandler";

    /* renamed from: e  reason: collision with root package name */
    public static final a f79385e = new a();

    /* renamed from: f  reason: collision with root package name */
    private static final String f79386f = "tpSimpleSetup";

    /* renamed from: c  reason: collision with root package name */
    private final TssAccountRepository f79387c = ((TssAccountRepository) f.a(AppCloudNetworkService.o(), TssAccountRepository.class));

    /* access modifiers changed from: protected */
    public void a(CloudMessageBean cloudMessageBean, boolean z10, boolean z11) {
        if (z10 && z11) {
            Activity p10 = e.p();
            if ((p10 instanceof MeshScanDeviceActivity) || (p10 instanceof MeshOnboardingActivity)) {
                td.a.e(f79384d, "beforeNotificationSend: ForegroundActivity");
                return;
            }
            td.a.e(f79384d, "beforeNotificationSend(isAppOnline & isAppForeground): StartTssRequest");
            this.f79387c.a3();
        }
    }

    /* access modifiers changed from: protected */
    public CloudMessageBean b(@NonNull RemoteMessage remoteMessage) {
        CloudMessageBean cloudMessageBean = new CloudMessageBean();
        String str = remoteMessage.getData().get("msgType");
        if (str == null) {
            str = "";
        }
        cloudMessageBean.setMessageType(str);
        return cloudMessageBean;
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return null;
    }

    public Intent d(Context context, CloudMessageBean cloudMessageBean, boolean z10) {
        return null;
    }

    public List<String> f() {
        return Collections.singletonList(f79386f);
    }

    /* access modifiers changed from: protected */
    public void g(CloudMessageBean cloudMessageBean) {
    }
}
