package com.tplink.tpm5.component.network.client.notification;

import android.content.Context;
import android.content.Intent;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.notification.a;
import com.tplink.tpm5.component.network.client.repository.k0;
import java.util.Collections;
import java.util.List;

public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    public static final b f72460c = new b();

    private b() {
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY.getName(), R.string.wifi_access_requests_title, R.string.m6_advanced_notify_new_device_content);
    }

    public List<String> f() {
        return Collections.singletonList(EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY.getName());
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, c cVar, boolean z10) {
        super.j(cloudMessageBean, cVar, z10);
        if (EnumMsgSubscribeType.fromString(cloudMessageBean.getMessageType()) == EnumMsgSubscribeType.WHITE_ACCESS_CLIENT_NOTIFY && cVar.d9()) {
            ((k0) t.a(cVar, k0.class)).h0().subscribe();
        }
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        return a.l(context, cVar);
    }
}
