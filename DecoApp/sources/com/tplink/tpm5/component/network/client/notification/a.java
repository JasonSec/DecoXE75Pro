package com.tplink.tpm5.component.network.client.notification;

import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.repository.k0;
import java.util.Arrays;
import java.util.List;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f72459c = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.NEW_CLIENT_NOTIFY.getName(), R.string.m6_advanced_notify_new_device_title, R.string.m6_advanced_notify_new_device_content);
    }

    public List<String> f() {
        return Arrays.asList(new String[]{EnumMsgSubscribeType.NEW_CLIENT_NOTIFY.getName(), EnumMsgSubscribeType.NEW_DEVICE_ALERT.getName(), EnumMsgSubscribeType.KNOWN_DEVICE_ALERT.getName()});
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, c cVar, boolean z10) {
        super.j(cloudMessageBean, cVar, z10);
        if (EnumMsgSubscribeType.fromString(cloudMessageBean.getMessageType()) == EnumMsgSubscribeType.NEW_CLIENT_NOTIFY && cVar.l2()) {
            ((k0) t.a(cVar, k0.class)).l0().subscribe();
        }
    }
}
