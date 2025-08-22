package com.tplink.tpm5.component.smart.notification;

import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.smart.client.repository.r;
import java.util.Collections;
import java.util.List;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f79162c = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.IOT_CLIENT_ALERT.getName(), R.string.m6_advanced_notify_iot_device_alert_title, R.string.m6_advanced_notify_iot_device_alert_content);
    }

    public List<String> f() {
        return Collections.singletonList(EnumMsgSubscribeType.IOT_CLIENT_ALERT.getName());
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, c cVar, boolean z10) {
        super.j(cloudMessageBean, cVar, z10);
        if (cVar.m5()) {
            ((r) t.a(cVar, r.class)).a0().subscribe();
        }
    }
}
